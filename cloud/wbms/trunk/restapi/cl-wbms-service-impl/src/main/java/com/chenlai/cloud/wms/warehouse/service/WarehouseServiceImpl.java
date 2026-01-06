/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.warehouse.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.warehouse.dao.IWarehouseInfoDao;
import com.chenlai.cloud.wms.warehouse.dao.IWarehouseTypeDao;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseInfo;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseType;

/**
 * 库位管理服务实现类
 *
 * @author gavinzhou
 */
@Service("warehouseManageService")
public class WarehouseServiceImpl implements IWarehouseService {
	private Logger log = LoggerFactory.getLogger(WarehouseServiceImpl.class);

	@Autowired
	public IWarehouseInfoDao warehouseInfoDao;

	@Autowired
	public IWarehouseTypeDao warehouseTypeDao;

	@Autowired
	public IStockDetailService stockDetailService;

	@Override
	public List<WarehouseInfo> findWarehouseTree(UserSession user) throws SQLException {
		WarehouseInfo warehouseInfo = new WarehouseInfo();
		StringBuffer sbStr = new StringBuffer();
		sbStr.append("201505");// 这个HardCode是为了防止出现死循环而加上的固定值，没有其它的业务意义
		sbStr.append(user.getTenantId());
		warehouseInfo.setWarehouseId(Integer.parseInt(sbStr.toString()));
		warehouseInfo.setWarehouseName(user.getTenantName());
		warehouseInfo.setParentName(user.getTenantName());
		warehouseInfo.setWarehouseCode(user.getUserCode());
		warehouseInfo.setRoot(true);// 根节点
		List<WarehouseInfo> warehouseInfos = new ArrayList<WarehouseInfo>();
		recursiveGetChildNode(warehouseInfo.getWarehouseName(), warehouseInfo, user.getTenantId());
		warehouseInfos.add(warehouseInfo);
		return warehouseInfos;
	}

	@Override
	public List<WarehouseType> findWareHouseTypeList(Integer tenantId) throws SQLException {
		List<WarehouseType> resultList = new ArrayList<WarehouseType>();
		if (tenantId != null) {
			resultList = warehouseTypeDao.findWarehouseTypeByTenantId(tenantId);
		}
		return resultList;
	}

	/**
	 *
	 * 根据父级仓库编号查找子仓库
	 *
	 * @param parentCode 父级仓库编号
	 * @return
	 */
	@Override
	public List<WarehouseInfo> findWarehouseByParentId(Integer parentId, Integer tenantId, Integer warehouseId) {
		List<WarehouseInfo> resultList = null;
		try {
			resultList = warehouseInfoDao.getWarehouseByParentId(parentId, tenantId, warehouseId);
		} catch (Exception e) {
			log.error("查询子节点异常", e);
		}
		return resultList;
	}

	/**
	 *
	 * 递归查找子节点，封装父节点
	 *
	 * @param warehouseInfo
	 * @return
	 */
	private void recursiveGetChildNode(String parentName, WarehouseInfo warehouseInfo, Integer tenantId) {
		if (warehouseInfo != null) {
			if (!warehouseInfo.isRoot()) {
				warehouseInfo.setParentName(parentName);
			}
			// 所有子节点
			List<WarehouseInfo> resultList = findWarehouseByParentId(warehouseInfo.getWarehouseId(), tenantId, null);
			if (resultList != null && resultList.size() > 0) {
				warehouseInfo.setChildNodes(resultList);
				String warehouseName = warehouseInfo.getWarehouseName();
				for (int i = 0; i < resultList.size(); i++) {
					recursiveGetChildNode(warehouseName, resultList.get(i), tenantId);
				}
			}
		}
	}

	/**
	 *
	 * 是用递归方法，获取库位树list
	 *
	 * @param warehouseInfo 当前节点
	 * @param warehouseTree 构件的库位树list
	 * @param tenantId 租户id
	 */
	private void recursiveGetAllNodeList(WarehouseInfo warehouseInfo, List<WarehouseInfo> warehouseTree, Integer tenantId) {
		if (warehouseInfo != null) {
			// 所有子节点
			List<WarehouseInfo> resultList = findWarehouseByParentId(warehouseInfo.getWarehouseId(), tenantId, null);
			if (resultList != null && resultList.size() > 0) {
				Integer count = resultList.size();
				for (int i = 0; i < count; i++) {
					WarehouseInfo warehouse = resultList.get(i);
					warehouseTree.add(warehouse);
					recursiveGetAllNodeList(warehouse, warehouseTree, tenantId);
				}
			}
		}
	}

	@Override
	public List<WarehouseInfo> findWarehouseOrderByCodeAll(UserSession user) throws SQLException {
		return findWarehouseTreeAllMethod(user);
	}

	/**
	 *
	 * 获得所有的库位数节点（到排节点）
	 *
	 * @param user 用户对象
	 * @return 库位树list
	 * @throws SQLException sql异常抛出
	 */
	private List<WarehouseInfo> findWarehouseTreeAllMethod(UserSession user) throws SQLException {
		// 1. 构件库位树根节点
		WarehouseInfo warehouseInfo = new WarehouseInfo();
		StringBuffer sbStr = new StringBuffer();
		// @@check 无意义的数据，"201505"是什么？ - Tony
		sbStr.append("201505");
		sbStr.append(user.getTenantId());
		warehouseInfo.setWarehouseId(Integer.parseInt(sbStr.toString()));
		warehouseInfo.setWarehouseName(user.getTenantName());
		warehouseInfo.setWarehouseCode(user.getUserCode());
		warehouseInfo.setRoot(true);// 根节点
		// 2. 定义一个库位树对象
		List<WarehouseInfo> trunkWarehouseTree = new ArrayList<WarehouseInfo>();
		trunkWarehouseTree.add(warehouseInfo);
		// 3. 调用递归获取树节点的子节点
		recursiveGetAllNodeList(warehouseInfo, trunkWarehouseTree, user.getTenantId());
		// 4. 获得库位最大ID
		Integer maxId = 0;
		Integer warehouseNodeCount = trunkWarehouseTree.size();
		for (int i = 0; i < warehouseNodeCount; i++) {
			WarehouseInfo maxWarehouseInfo = trunkWarehouseTree.get(i);
			maxId = maxWarehouseInfo.getWarehouseId() > maxId ? maxWarehouseInfo.getWarehouseId() : 0;
		}
		// 5.新增巷道的排、列、层节点
		List<WarehouseInfo> warehouseTree = new ArrayList<WarehouseInfo>();
		for (int i = 0; i < warehouseNodeCount; i++) {
			WarehouseInfo warehouse = trunkWarehouseTree.get(i);
			warehouseTree.add(warehouse);
			Integer rows = warehouse.getRows();
			if (rows != null && rows > 0) {
				for (int j = 0; j < rows; j++) {
					maxId += 1;
					WarehouseInfo warehouseRow = new WarehouseInfo();
					warehouseRow.setWarehouseId(maxId);
					warehouseRow.setTenantId(user.getTenantId());
					warehouseRow.setWarehouseCode(warehouse.getWholeCode() + String.format("%02d", j + 1));
					warehouseRow.setWholeCode(warehouse.getWholeCode());
					warehouseRow.setWarehouseName(String.format("%s排", j + 1));
					warehouseRow.setParentId(warehouse.getWarehouseId());
					warehouseRow.setColumns(warehouse.getColumns());
					warehouseRow.setLayers(warehouse.getLayers());
					warehouseRow.setSortOrder(j + 1);// 排列顺序，表示第几排
					warehouseRow.setLength(warehouse.getLength());
					warehouseRow.setWidth(warehouse.getWidth());
					warehouseRow.setHeight(warehouse.getHeight());
					warehouseRow.setRemark("排数据");
					warehouseRow.setIsRow(1);
					warehouseTree.add(warehouseRow);
				}
			}
		}
		return warehouseTree;
	}

	@Override
	public List<WarehouseInfo> findWarehouseTreeByThisWarehouseCode(UserSession user, List<IDynamicEntity> warehouseCodesByGoods) throws SQLException {
		List<WarehouseInfo> warehouseAll = findWarehouseTreeAllMethod(user);
		// 1. 根据商品所在的库位，返回该库位号，及其父级的库位节点
		List<WarehouseInfo> resultWarehouses = new ArrayList<WarehouseInfo>();

		for (Map<String, Object> itemCode : warehouseCodesByGoods) {
			String warehouseCode = (String) itemCode.get("warehouseCode");
			for (WarehouseInfo warehouseInfo : warehouseAll) {
				if (!StringUtils.isEmpty(warehouseCode) && warehouseInfo.getWarehouseCode() != null
						&& (warehouseCode).startsWith(warehouseInfo.getWarehouseCode()) && !resultWarehouses.contains(warehouseInfo)) {
					resultWarehouses.add(warehouseInfo);
				}
			}
		}
		return resultWarehouses;
	}

	@Override
	public boolean saveWarehouse(WarehouseInfo warehouseInfo) {
		boolean b_result = true;
		if (warehouseInfo != null) {
			try {
				warehouseInfoDao.insert(warehouseInfo);
			} catch (Exception e) {
				b_result = false;
				log.error("插入数据异常", e);
			}
		} else {
			b_result = false;
		}
		return b_result;
	}

	@Override
	public boolean updateWarehouse(List<WarehouseInfo> warehouseInfos) {
		boolean b_result = true;
		if (warehouseInfos != null && warehouseInfos.size() > 0) {
			try {
				for (int i = 0; i < warehouseInfos.size(); i++) {
					// 更新数据
					warehouseInfoDao.updateByPrimaryKey(warehouseInfos.get(i));
				}

			} catch (Exception e) {
				b_result = false;
				log.error("修改数据异常", e);
			}
		} else {
			b_result = false;
		}
		return b_result;
	}

	@Override
	public boolean deleteWarehouseByWholeCode(Integer tenantId, List<String> wholeCodes) {
		boolean b_result = true;
		if (wholeCodes != null && !wholeCodes.isEmpty()) {
			try {
				warehouseInfoDao.deleteByWholeCodes(wholeCodes, tenantId);
			} catch (Exception e) {
				b_result = false;
				log.error("删除数据异常", e);
			}
		} else {
			b_result = false;
		}
		return b_result;
	}

	@Override
	public WarehouseInfo findWarehouseByWholeCode(String wholeCode, Integer tenantId) {
		WarehouseInfo warehouseInfo = null;
		if (!StringUtils.isEmpty(wholeCode)) {
			warehouseInfo = warehouseInfoDao.findByWholeCode(wholeCode, tenantId);
		}
		return warehouseInfo;
	}

	@Override
	public WarehouseInfo findWarehouseByWarehouseId(Integer warehouseId, Integer tenantId) {
		WarehouseInfo warehouseInfo = null;
		if (null != warehouseId && null != tenantId) {
			warehouseInfo = warehouseInfoDao.findById(warehouseId, tenantId);
		}
		return warehouseInfo;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<WarehouseInfo> findWareHouseTreeByGoods(UserSession user, Map<String, Object> simpleCriteria) throws SQLException {
		// 1. 获得查询条件
		String warehouseCode = (String) simpleCriteria.get("warehouseCode");
		Integer goodsId = (Integer) simpleCriteria.get("goodsId");
		Integer orderId = (Integer) simpleCriteria.get("orderId");
		String lotNo = (String) simpleCriteria.get("lotNo");
		Integer customerId = (Integer) simpleCriteria.get("customerId");
		Date startOperateTime = null;
		Date endOperateTime = null;
		if (simpleCriteria.get("operateTime") != null) {
			List<String> times = (List<String>) simpleCriteria.get("operateTime");
			if (times.size() > 0) {
				startOperateTime = DateUtil.parseISODate(times.get(0));
				if (times.size() > 1) {
					endOperateTime = DateUtil.parseISODate(times.get(1));
				}
			}
		}

		// 3. 获得指定商品所在的库位号
		List<IDynamicEntity> warehouseCodesByGoods = stockDetailService.findPrefixCodeByGoodsCriteria(user.getTenantId(), user.getTenantName(),
				user.getUserCode(), warehouseCode, orderId, goodsId, customerId, lotNo, startOperateTime, endOperateTime);

		// 4. 返回商品所在的库位树
		return findWarehouseTreeByThisWarehouseCode(user, warehouseCodesByGoods);
	}

}
