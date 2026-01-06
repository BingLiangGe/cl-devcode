/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.warehouse;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.stock.stock.entity.Stock;
import com.chenlai.cloud.wms.stock.stock.service.IStockService;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseInfo;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseType;
import com.chenlai.cloud.wms.warehouse.service.IWarehouseService;

/**
 * 库位管理控制器
 *
 * @author gavinzhou
 */
@RestController
public class WarehouseManageController {
	private Logger log = LoggerFactory.getLogger(WarehouseManageController.class);

	@Autowired
	@Qualifier("warehouseManageService")
	public IWarehouseService warehouseManageService;

	@Autowired
	@Qualifier("stStockService")
	public IStockService stockService;

	@RequestMapping(value = "/warehouse/query", method = RequestMethod.POST)
	public StaticExchangeEntity<WarehouseInfo> getWarehouseInfoTree() {
		StaticExchangeEntity<WarehouseInfo> resp = new StaticExchangeEntity<WarehouseInfo>();
		if (!log.isDebugEnabled()) {
			log.info("查询库位树");
		}
		// 获取当前登录用户的租户id
		UserSession userSession = UserSessionContext.getSessionContext();
		List<WarehouseInfo> warehouseInfos = new ArrayList<WarehouseInfo>();
		try {
			warehouseInfos = warehouseManageService.findWarehouseTree(userSession);
		} catch (SQLException e) {
			resp.setErrorCode("q0001");
			resp.setErrorMessage(MessageHelper.getMessage("q0001"));
			log.error("查询库位异常", e);
		}
		resp.setMain(warehouseInfos);
		return resp;
	}

	@RequestMapping(value = "/warehouse/save", method = RequestMethod.POST)
	public StaticExchangeEntity<WarehouseInfo> saveWarehouse(@RequestBody StaticExchangeEntity<WarehouseInfo> entity) {
		List<WarehouseInfo> warehouseList = entity.getMain();
		if (!log.isDebugEnabled()) {
			log.info("保存");
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		// 入库的数据
		if (warehouseList == null || warehouseList.size() == 0) {
			entity.setErrorCode("b0001");
			entity.setErrorMessage(MessageHelper.getMessage("b0001"));
			return entity;
		}
		// 拆分需要新增、更新及删除的数据
		entity = saveOrUpdate(entity, warehouseList, tenantId, branchCode);
		return entity;
	}

	private StaticExchangeEntity<WarehouseInfo> saveOrUpdate(StaticExchangeEntity<WarehouseInfo> entity, List<WarehouseInfo> warehouseList,
			Integer tenantId, String branchCode) {
		List<WarehouseInfo> insertList = new ArrayList<WarehouseInfo>();
		List<WarehouseInfo> updateList = new ArrayList<WarehouseInfo>();
		List<String> deleteCodes = new ArrayList<String>();
		for (WarehouseInfo warehouseInfo : warehouseList) {
			warehouseInfo.setTenantId(tenantId);
			if (warehouseInfo.inserted()) {
				insertList.add(warehouseInfo);
			} else if (warehouseInfo.updated()) {
				updateList.add(warehouseInfo);
			} else if (warehouseInfo.deleted()) {
				deleteCodes.add(warehouseInfo.getWholeCode());
			}
		}
		if (insertList.size() > 0) {
			for (int i = 0; i < insertList.size(); i++) {
				// 新增的节点
				WarehouseInfo insertWarehouse = insertList.get(i);
				insertWarehouse.setBranchCode(branchCode);
				checkData(entity, insertWarehouse, tenantId, false);
				if (entity.getErrorCode() != null) {
					return entity;
				}
				boolean in_result = warehouseManageService.saveWarehouse(insertWarehouse);
				if (!in_result) {
					entity.setErrorCode("i0001");
					entity.setErrorMessage(MessageHelper.getMessage("i0001"));
				}
			}
		}
		if (updateList.size() > 0) {
			for (int i = 0; i < updateList.size(); i++) {
				WarehouseInfo upWarehouseInfo = updateList.get(i);
				WarehouseInfo dbWarehouseInfo = warehouseManageService.findWarehouseByWarehouseId(upWarehouseInfo.getWarehouseId(), tenantId);
				boolean checkFlag = checkStock(dbWarehouseInfo.getWholeCode(), tenantId);
				if (checkFlag) {
					// 存在库存
					entity.setErrorCode("u0002");
					entity.setErrorMessage(MessageHelper.getMessage("u0002", new Object[] { dbWarehouseInfo.getWholeCode() }));
					return entity;
				}
				checkData(entity, upWarehouseInfo, tenantId, true);
				if (entity.getErrorCode() != null) {
					return entity;
				}
				upWarehouseInfo.setTenantId(tenantId);
			}
			boolean up_result = warehouseManageService.updateWarehouse(updateList);
			if (!up_result) {
				entity.setErrorCode("u0001");
				entity.setErrorMessage(MessageHelper.getMessage("u0001"));
			}
		}
		if (deleteCodes.size() > 0) {
			boolean del_result = true;
			for (int i = 0; i < deleteCodes.size(); i++) {
				boolean checkFlag = checkStock(deleteCodes.get(i), tenantId);
				if (checkFlag) {
					// 被删除库位存在库存
					entity.setErrorCode("d0001");
					entity.setErrorMessage(MessageHelper.getMessage("d0001", new Object[] { deleteCodes.get(i) }));
					return entity;
				}
				del_result = warehouseManageService.deleteWarehouseByWholeCode(tenantId, deleteCodes);
				if (!del_result) {
					entity.setErrorCode("d0002");
					entity.setErrorMessage(MessageHelper.getMessage("d0002"));
				}
			}
		}
		return entity;
	}

	@RequestMapping(value = "/warehousetype/query", method = RequestMethod.POST)
	public StaticExchangeEntity<WarehouseType> getWarehouseTypes() {
		StaticExchangeEntity<WarehouseType> resp = new StaticExchangeEntity<WarehouseType>();
		if (log.isDebugEnabled()) {
			log.info("查询库位类型");
		}
		// 获取当前登录用户的租户id
		Integer tenantId = getTenantIdForRedis();
		List<WarehouseType> warehouseTypes = new ArrayList<WarehouseType>();
		try {
			warehouseTypes = warehouseManageService.findWareHouseTypeList(tenantId);
		} catch (SQLException e) {
			log.error("查询库位类型异常", e);
		}
		resp.setMain(warehouseTypes);
		return resp;
	}

	/**
	 * 从redis中获取租户id
	 *
	 * @param request
	 * @return
	 */
	private Integer getTenantIdForRedis() {
		UserSession userSession = UserSessionContext.getSessionContext();
		return userSession.getTenantId();
	}

	// @@check 去除无用代码：@RequestMapping - Tony
	/**
	 *
	 * 查询精确到排、列、层的完整库位树
	 *
	 * @param entity
	 * @param request
	 * @return
	 * @RequestMapping(value = "prestockinorder/warehousetree/all/find", method = RequestMethod.POST)//以前的，暂时不删除
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = "warehouse/tree/all/find", method = RequestMethod.POST)
	public StaticExchangeEntity findWareHouseTree(@RequestBody StaticExchangeEntity entity) {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		List<WarehouseInfo> warehouseInfos = new ArrayList<WarehouseInfo>();
		try {
			warehouseInfos = warehouseManageService.findWarehouseOrderByCodeAll(userSession);
		} catch (SQLException e) {
			entity.setErrorCode("q0001");
			entity.setErrorMessage(MessageHelper.getMessage("q0001"));
			log.error("查询库位树异常", e);
		}
		entity.setMain(warehouseInfos);
		return entity;
	}

	// @@check 去除无用代码：@RequestMapping - Tony
	/**
	 *
	 * 查询货物所在的库位树
	 *
	 * @param entity
	 * @param request
	 * @return
	 * @RequestMapping(value = "stockinorder/warehousetree/bygoods/find", method = RequestMethod.POST)//以前的，暂时不删除
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = "warehouse/tree/bygoods/find", method = RequestMethod.POST)
	public StaticExchangeEntity findWareHouseTreeByGoods(@RequestBody StaticExchangeEntity entity) {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		List<WarehouseInfo> warehouseInfos = new ArrayList<WarehouseInfo>();
		try {
			warehouseInfos = warehouseManageService.findWareHouseTreeByGoods(userSession, entity.getSimpleCriteria());
		} catch (SQLException e) {
			entity.setErrorCode("q0001");
			entity.setErrorMessage(MessageHelper.getMessage("q0001"));
			log.error("查询库位树异常", e);
		}
		entity.setMain(warehouseInfos);
		return entity;
	}

	/**
	 *
	 * 校验数据
	 *
	 * @param warehouseInfo 被校验数据
	 * @param tenantId 租户id
	 * @param isExcludeSelf 是否排除校验本身,true:排除，false：不排除
	 * @return
	 */
	private StaticExchangeEntity<WarehouseInfo> checkData(StaticExchangeEntity<WarehouseInfo> entity, WarehouseInfo warehouseInfo, Integer tenantId,
			boolean isExcludeSelf) {
		if (warehouseInfo != null && null != warehouseInfo.getParentId()) {
			// 通过父节点找到当前新增的节点的所有平级节点
			List<WarehouseInfo> equalNodes = null;
			if (isExcludeSelf) {
				equalNodes = warehouseManageService.findWarehouseByParentId(warehouseInfo.getParentId(), tenantId, warehouseInfo.getWarehouseId());
			} else {
				equalNodes = warehouseManageService.findWarehouseByParentId(warehouseInfo.getParentId(), tenantId, null);
			}
			int count = equalNodes.size();
			if (null != equalNodes && count > 0) {
				for (int j = 0; j < count; j++) {
					WarehouseInfo tempInfo = equalNodes.get(j);
					// 库位编码是否重复
					if (warehouseInfo.getWarehouseCode().equals(tempInfo.getWarehouseCode())) {
						entity.setErrorCode("i0002");
						entity.setErrorMessage(MessageHelper.getMessage("i0002", new Object[] { warehouseInfo.getWarehouseCode() }));
						return entity;
					}
					// 仓库名是否相同
					if (warehouseInfo.getWarehouseName().equals(tempInfo.getWarehouseName())) {
						entity.setErrorCode("i0004");
						entity.setErrorMessage(MessageHelper.getMessage("i0004", new Object[] { warehouseInfo.getWarehouseName() }));
						return entity;
					}
					// 排序号是否相同
					if (warehouseInfo.getSortOrder() == tempInfo.getSortOrder()) {
						entity.setErrorCode("i0003");
						entity.setErrorMessage(MessageHelper.getMessage("i0003"));
						return entity;
					}
				}
			}
		}
		return entity;
	}

	/**
	 * 
	 * 校验节点是否已有库存,只校验末级节点，只有末级节点才有库存
	 *
	 * @param wholeCode 库位编码
	 * @return true:存在，false：不存在
	 */
	private boolean checkStock(String wholeCode, Integer tenantId) {
		// 4为节点的级数，当前系统规定为4级,所以末级节点的WholeCode>=4，
		if (wholeCode.length() >= 4) {
			List<Stock> stocks = stockService.findStockByWholeCode(tenantId, wholeCode);
			if (stocks.size() > 0) {
				return true;
			}
		}
		return false;
	}
}
