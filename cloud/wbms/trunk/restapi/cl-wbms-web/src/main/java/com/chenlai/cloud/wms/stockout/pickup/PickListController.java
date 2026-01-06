/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.pickup;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.paas.tenant.service.ITenantService;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderService;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickList;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickListDetail;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickUpScan;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickUpSum;
import com.chenlai.cloud.wms.stockout.pickup.service.IPickListDetailService;
import com.chenlai.cloud.wms.stockout.pickup.service.IPickListService;
import com.chenlai.cloud.wms.stockout.pickup.service.IPickUpScanService;
import com.chenlai.cloud.wms.util.WHCodeParse;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseInfo;
import com.chenlai.cloud.wms.warehouse.service.IWarehouseService;

/**
 * 拣货清单Controller
 *
 * @author swing.luo
 */
@RestController
@RequestMapping("/picklist")
public class PickListController {

	private static Logger log = LoggerFactory.getLogger(PickListController.class);

	@Autowired
	private IStockOutOrderService stockOutOrderService;

	@Autowired
	private IPickListService pickListService;

	@Autowired
	private IPickUpScanService stockPickUpService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IPickListDetailService pickListDetailService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	private IWarehouseService warehouseService;

	@Autowired
	private ITenantService tenantService;

	/**
	 *
	 * 生成出库拣货清单
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/builder", method = RequestMethod.POST)
	public StaticExchangeEntity<StockOutOrder> builder(@RequestBody StaticExchangeEntity<StockOutOrder> entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		PickList pickListEntity = null;
		Integer orderId = null;
		List<PickList> pickList = null;
		Map<String, Object> criteria = null;
		String pickListCodes = null;
		try {
			criteria = entity.getSimpleCriteria();
			if (criteria != null) {
				orderId = (Integer) criteria.get("orderId");
			}
			if (orderId == null) {
				throw new CLException("w3001");
			}
			// 订单无拣货清单，则生成拣货清单
			pickList = pickListService.getPickListByOrderId(tenantId, orderId);
			if (pickList == null || pickList.isEmpty()) {
				pickListCodes = generatePickListCode(tenantId);
				pickListEntity = new PickList();
				pickListEntity.setTenantId(tenantId);
				pickListEntity.setBranchCode(branchCode);
				pickListEntity.setOperator(userId);
				pickListEntity.setPickListCode(pickListCodes);
				pickListEntity.setOperateTime(new Date());
				pickListEntity.setPickUpDate(new Date());
				pickListService.save(orderId, pickListEntity);
			} else {
				StringBuffer pickcodeBuilder = new StringBuffer();
				// 拼接拣货单编号
				int i = 1;
				for (PickList pick : pickList) {
					pickcodeBuilder.append(pick.getPickListCode());
					i++;
					if (i < pickList.size()) {
						pickcodeBuilder.append(",");
					}
				}
				pickListCodes = pickcodeBuilder.toString();
				pickcodeBuilder.delete(0, pickcodeBuilder.length() - 1);
				pickcodeBuilder = null;
			}
			return getPickList(tenantId, orderId, pickListCodes);
		} finally {
			pickList = null;
			tenantId = null;
			pickListEntity = null;
			orderId = null;
			criteria = null;
			pickListCodes = null;
		}
	}

	/**
	 *
	 * 取消出库订单
	 *
	 * @param orderId
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/cancel", method = RequestMethod.POST)
	public DynamicExchangeEntity cancel(Integer orderId) {
		// 出库订单id不能为空
		if (orderId == null) {
			throw new CLException("w3001");
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		pickListService.deleteByOrderId(tenantId, orderId);
		DynamicExchangeEntity dynamicResult = new DynamicExchangeEntity();
		return dynamicResult;
	}

	/**
	 *
	 * 生成拣货清单数据
	 *
	 * @param tenantId
	 * @param orderId
	 * @return
	 */
	public StaticExchangeEntity<StockOutOrder> getPickList(Integer tenantId, Integer orderId, String pickListCodes) {
		StaticExchangeEntity<StockOutOrder> entity = new StaticExchangeEntity<StockOutOrder>();
		StockOutOrder order = stockOutOrderService.findById(tenantId, orderId);
		if (order == null) {
			throw new CLException("w3002");
		}
		order.setPickListCodes(pickListCodes);
		entity.setMain(new ArrayList<StockOutOrder>());
		List<OrderGoods> goods = pickListService.getPickListGoods(tenantId, orderId);
		order.setGoods(goods);
		entity.getMain().add(order);
		return entity;
	}

	/**
	 *
	 * 获取打印的数据
	 *
	 * @param orderId 订单号
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/getprintdata", method = RequestMethod.POST)
	public StaticExchangeEntity<OrderGoods> getPrintData(@RequestBody StaticExchangeEntity<StockOutOrder> query) {
		Integer orderId = null;
		StaticExchangeEntity<OrderGoods> entity = null;
		List<OrderGoods> goodsList = null;
		Map<String, String> warehouseMap = null;
		StockOutOrder order = null;
		String orderCode = null;
		Integer customerId = null;
		try {
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer tenantId = userSession.getTenantId();
			entity = new StaticExchangeEntity<OrderGoods>();
			warehouseMap = new HashMap<String, String>();
			// 获取orderId查询条件
			Map<String, Object> criteria = query.getSimpleCriteria();
			orderId = (Integer) criteria.get("orderId");
			// 订单id为空抛出异常
			if (orderId == null) {
				throw new CLException("w3002");
			}
			order = stockOutOrderService.findById(tenantId, orderId);
			// 找不到订单
			if (order == null) {
				throw new CLException("w3002");
			}
			orderCode = order.getOrderCode();
			customerId = order.getCustomerId();
			goodsList = pickListService.getPickListGoods(tenantId, orderId);
			int i = 1;
			for (OrderGoods goods : goodsList) {
				goods.setSeqNo(i++);
				goods.setOrderCode(orderCode);
				goods.setCustomerId(customerId);
				addWarehouseInfo(warehouseMap, goods);
			}
			entity.setMain(goodsList);
			return entity;
		} finally {
			entity = null;
			goodsList = null;
			warehouseMap = null;
		}
	}

	/**
	 *
	 * 添加货物信息
	 *
	 * @param warehouseMap
	 * @param goods
	 */
	private void addWarehouseInfo(Map<String, String> warehouseMap, OrderGoods goods) {
		WarehouseInfo warehouseInfo = null;
		String changkuCode = null; // 仓库编号
		String changkuName = null; // 仓库名称
		String quyuCode = null;// 区域名称
		String quyuName = null;// 区域名称
		try {
			changkuCode = WHCodeParse.parse(goods.getWarehouseCode()).getChangKu();
			quyuCode = WHCodeParse.parse(goods.getWarehouseCode()).getQuYu();
			// 处理仓库信息
			if (StringUtils.isNotBlank(changkuCode)) {
				if (warehouseMap.containsKey(changkuCode)) {
					changkuName = warehouseMap.get(changkuCode);
				} else {
					warehouseInfo = warehouseService.findWarehouseByWholeCode(changkuCode, goods.getTenantId());
					if (warehouseInfo != null) {
						changkuName = warehouseInfo.getWarehouseName();
					} else {
						throw new CLException("w4005", new String[] { changkuCode });
					}
					warehouseMap.put(changkuCode, changkuName);
				}
				goods.setChangkuCode(changkuCode);
				goods.setChangkuName(changkuName);
			} else {
				throw new CLException("w4006", new String[] { goods.getWarehouseCode() });
			}
			// 处理区域信息
			if (StringUtils.isNotBlank(quyuCode)) {
				if (warehouseMap.containsKey(quyuCode)) {
					quyuName = warehouseMap.get(quyuCode);
				} else {
					warehouseInfo = warehouseService.findWarehouseByWholeCode(quyuCode, goods.getTenantId());
					if (warehouseInfo != null) {
						quyuName = warehouseInfo.getWarehouseName();
					} else {
						throw new CLException("w4005", new String[] { quyuCode });
					}
					warehouseMap.put(quyuCode, quyuName);
				}
				goods.setQuyuCode(quyuCode);
				goods.setQuyuName(quyuName);
			} else {
				throw new CLException("w4006", new String[] { goods.getWarehouseCode() });
			}
		} finally {
			warehouseInfo = null;
			changkuCode = null;
			changkuName = null;
			quyuCode = null;
			quyuName = null;
		}
	}

	/**
	 * 生成拣货单单号
	 *
	 * @param tenantId
	 * @return
	 */
	private String generatePickListCode(Integer tenantId) {
		DynamicEntity entity = new DynamicEntity();
		entity.setValue("systemDate", new Date());
		String boCode = "out_stockoutorder", fieldCode = "picklistcode";
		return sequenceRuleService.generateSeqRuleNumber(tenantId, boCode, fieldCode, entity);
	}

	/**
	 * 拣货概要信息查询
	 *
	 * @param request
	 * @param branchCode
	 * @param pickListCode
	 * @param orderDate
	 * @return
	 * @author Bill XU
	 */
	@RequestMapping(value = "/querysummary", method = RequestMethod.POST)
	public StaticExchangeEntity<PickUpSum> getOrderSummary(String branchCode, String pickListCode, String orderDate) {

		// 保存返回的结果
		StaticExchangeEntity<PickUpSum> pickUpSummary = new StaticExchangeEntity<PickUpSum>();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		if (log.isInfoEnabled()) {
			log.info("tenantId: " + tenantId + ";branchCode: " + branchCode + ";pickListCode: " + pickListCode + ";orderDate:" + orderDate);
		}

		List<PickUpSum> pickUpSums = stockPickUpService.getPickUpSumByPickIdDate(tenantId, branchCode, pickListCode, orderDate);
		for (PickUpSum pickUpSum : pickUpSums) {
			try {
				if (pickUpSum.getCustomerId() != null) {
					IDynamicEntity dynamicEntity = dynamicEntityService.findById(tenantId, "pub_customer", pickUpSum.getCustomerId());
					pickUpSum.setCustomerCode((String) dynamicEntity.getValue("customerCode"));
					pickUpSum.setCustomerName((String) dynamicEntity.getValue("customerShortName"));
				}
			} catch (SQLException e) {
				log.error("查询客户出错:", e);
				pickUpSummary.setErrorCode("p1006");
				pickUpSummary.setErrorMessage(MessageHelper.getMessage("p1006"));
			}
		}
		pickUpSummary.setMain(pickUpSums);
		return pickUpSummary;

	}

	/**
	 * 拣货详细信息查询
	 *
	 * @param request
	 * @param orderId
	 * @return
	 * @author Bill XU
	 */
	@RequestMapping(value = "/querydetail", method = RequestMethod.POST)
	public StaticExchangeEntity<PickListDetail> getOrderDetail(String pickUpId) {

		// 保存返回的结果
		StaticExchangeEntity<PickListDetail> pickUpDetails = new StaticExchangeEntity<PickListDetail>();

		if (log.isInfoEnabled()) {
			log.info("orderId:" + pickUpId);
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<PickListDetail> resultDetails = pickListDetailService.getDetailsById(tenantId, pickUpId);

		for (PickListDetail pickDetail : resultDetails) {
			Goods goods = goodsService.findById(tenantId, pickDetail.getGoodsId());
			pickDetail.setGoodsCode(goods.getGoodsCode());
			pickDetail.setGoodsName(goods.getGoodsName());
		}

		pickUpDetails.setMain(resultDetails);

		return pickUpDetails;

	}

	/**
	 * 拣货详细信息上传
	 *
	 * @param request
	 * @param orderId
	 * @return
	 * @author Bill XU
	 */
	@RequestMapping(value = "/commit", method = RequestMethod.POST)
	public StaticExchangeEntity<PickUpScan> commitPickUpScan(@RequestBody StaticExchangeEntity<PickUpScan> entity) {
		List<PickUpScan> pickUpScans = entity.getMain();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<Integer, List<String>> goodNoMap = new HashMap<Integer, List<String>>();
		String branchCode = "";
		if (pickUpScans != null && pickUpScans.size() > 0) {
			branchCode = pickUpScans.get(0).getBranchCode();
			for (PickUpScan pickUpScan : pickUpScans) {
				pickUpScan.setTenantId(tenantId);
				Integer goodsId = pickUpScan.getGoodsId();
				if (goodNoMap.containsKey(goodsId)) {
					goodNoMap.get(pickUpScan.getGoodsId()).add(pickUpScan.getGoodsNo());
				} else {
					List<String> goodsNoList = new ArrayList<String>();
					goodsNoList.add(pickUpScan.getGoodsNo());
					goodNoMap.put(pickUpScan.getGoodsId(), goodsNoList);
				}
			}
		} else {
			entity.setErrorCode("w20001");
			entity.setErrorMessage(MessageHelper.getMessage("w20001"));
			return entity;
		}
		try {
			stockPickUpService.commitPickDataAndClearStock(tenantId, branchCode, pickUpScans, goodNoMap);
		} catch (Exception e) {
			log.error("数据保存异常", e);
			entity.setErrorCode("w20002");
			entity.setErrorMessage(MessageHelper.getMessage("w20002"));
		}
		entity.getMain().clear();
		return entity;

	}
}
