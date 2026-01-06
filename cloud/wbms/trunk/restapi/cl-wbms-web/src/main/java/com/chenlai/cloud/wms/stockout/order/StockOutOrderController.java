/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.GoodsTypeExtend;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder.OutOrderState;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrderGoods;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutScan;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderGoodsService;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderService;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutScanService;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickUpScan;
import com.chenlai.cloud.wms.stockout.pickup.service.IPickUpScanService;

/**
 * 出库订单Controller
 *
 * @author swing.luo
 */
@SuppressWarnings("unchecked")
@RestController
@RequestMapping("/stockoutorder")
public class StockOutOrderController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IStockOutOrderService stockOutOrderService;

	@Autowired
	private IStockOutOrderGoodsService stockOutOrderGoodsService;

	@Autowired
	private IStockOutScanService stockOutScanService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	private IPickUpScanService stockPickUpService;

	/**
	 *
	 * 新增出库订单
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<StockOutOrder> save(@RequestBody StaticExchangeEntity<StockOutOrder> entity) {
		List<StockOutOrder> orderList = entity.getMain();
		Map<String, Object> extraInfo = new HashMap<String, Object>();
		if (orderList.size() <= 0) {
			entity.setExtraInfo(extraInfo);
			extraInfo.put("status", 0);
			extraInfo.put("message", MessageHelper.getMessage("w3005"));
			return entity;
		}
		StockOutOrder stockOutOrder = orderList.get(0);
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();
		Integer customerId = userSession.getCustomerId();
		stockOutOrder.setBranchCode(branchCode);
		stockOutOrder.setTenantId(tenantId);
		stockOutOrder.setOperatorId(userId);
		stockOutOrder.setOperateTime(new Date());
		stockOutOrder.setState(StockOutOrder.OutOrderState.DOWN_BILL.getValue());
		if (stockOutOrder.getCustomerId() == null) {
			stockOutOrder.setCustomerId(customerId);
		}
		// 接收客户名称
		String receiverText = stockOutOrder.getReceiverText();
		if (StringUtils.isNotBlank(receiverText) && !StringUtils.equals(receiverText, stockOutOrder.getReceiverName())) {
			stockOutOrder.setReceiverId(null);
			stockOutOrder.setReceiverName(receiverText);
		}
		try {
			// 设置订单号
			stockOutOrder.setOrderCode(generateOrderNo(tenantId));
			saveOrder(stockOutOrder);
			extraInfo.put("status", 1);
			extraInfo.put("message", MessageHelper.getMessage("w3006"));
		} catch (Exception e) {
			log.info("创建出库订单异常", e);
			extraInfo.put("status", 0);
			extraInfo.put("message", MessageHelper.getMessage("w3005"));
		}
		entity.setExtraInfo(extraInfo);
		return entity;
	}

	/**
	 *
	 * 新增出库订单（导入文件所用）
	 *
	 * @param entity
	 * @return
	 */

	@RequestMapping(value = "/import", method = RequestMethod.POST)
	public DynamicExchangeEntity imports(@RequestBody DynamicExchangeEntity condition, HttpServletRequest request) {
		List<IDynamicEntity> data = null;
		StockOutOrder stockOutOrder = null;
		OrderGoods goods = null;
		List<StockOutOrder> orders = null;
		Map<String, StockOutOrder> orderMap = null;
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();
		try {
			data = (List<IDynamicEntity>) condition.getMain();
			orderMap = new HashMap<String, StockOutOrder>();
			orders = new ArrayList<StockOutOrder>();
			Date currTime = new Date();
			for (int i = 0, len = data.size(); i < len; i++) {
				IDynamicEntity entity = data.get(i);
				// 判断订单是否存在Map中
				stockOutOrder = orderMap.get(generateOrderNo(tenantId));
				if (stockOutOrder == null) {
					Map<String, Object> idMap = (Map<String, Object>) entity.get("idMap");
					stockOutOrder = new StockOutOrder();
					stockOutOrder.setOrderCode(generateOrderNo(tenantId));
					stockOutOrder.setBranchCode(branchCode);
					stockOutOrder.setTenantId(tenantId);
					stockOutOrder.setCustomerId((Integer) idMap.get("customerId"));
					stockOutOrder.setOperatorId(userId);
					stockOutOrder.setOperateTime(currTime);
					stockOutOrder.setState(StockOutOrder.OutOrderState.DOWN_BILL.getValue());
					stockOutOrder.setReceiverId(NumberUtils.toInt((String) entity.getValue("receiverId")));
					stockOutOrder.setReceiverName((String) entity.getValue("receiverName"));
					stockOutOrder.setOrderDate(DateUtil.parseISODate(((String) entity.get("orderDate"))));
					stockOutOrder.setSendAddress((String) entity.get("sendAddress"));
					stockOutOrder.setContactor((String) entity.get("contactor"));
					stockOutOrder.setContactorPhone((String) entity.get("contactorPhone"));
					stockOutOrder.setReceiveTime((String) entity.get("receiveTime"));
					stockOutOrder.setGoods(new ArrayList<OrderGoods>());
					orderMap.put(generateOrderNo(tenantId), stockOutOrder);
					// 添加到订单List
					orders.add(stockOutOrder);
				}

				goods = new OrderGoods();
				String goodsCode = (String) entity.get("goodsCode");
				if (goodsCode != null && !"".equals(goodsCode)) {
					Goods goodss = goodsService.findByCode(tenantId, goodsCode);
					// wg1003=请输入正确的货物编号
					if (goodss == null) {
						throw new CLException("wg1003");
					}
					goods.setGoodsId(goodss.getGoodsId());
				}
				goods.setQuantity(NumberUtils.toInt((String) entity.getValue("quantity")));
				goods.setTenantId(tenantId);
				Integer totalQuantity = 0;
				Double totalVolume = 0.0;

				Double volume = goods.getUnitVolume();
				Integer quantity = goods.getQuantity();
				if (volume != null) {
					totalVolume += volume;
				}
				if (quantity != null) {
					totalQuantity += quantity;
				}
				stockOutOrder.setTotalQuantity(totalQuantity);
				stockOutOrder.setTotalVolume(totalVolume);
				stockOutOrder.getGoods().add(goods);
			}
			// 保存出库订单数据
			stockOutOrderService.saveOrders(orders);
		} finally {
			tenantId = null;
			data = null;
			stockOutOrder = null;
			goods = null;
			orders = null;
			orderMap = null;
		}
		return condition;
	}

	/**
	 *
	 * 保存出库单
	 *
	 * @param stockOutOrder
	 */
	private void saveOrder(StockOutOrder stockOutOrder) {
		List<StockOutOrderGoods> orderGoodsList = new ArrayList<StockOutOrderGoods>();
		List<OrderGoods> goodsList = stockOutOrder.getGoods();
		if (goodsList == null || goodsList.isEmpty()) {
			throw new CLException("w3003");
		}
		OrderGoods goods = null;
		int size = goodsList.size();
		Integer tenantId = stockOutOrder.getTenantId();
		for (int i = 0; i < size; i++) {
			goods = goodsList.get(i);
			// 设置批次号
			goods.setLotNo(generateLotNo(tenantId));
			goods.setTenantId(tenantId);
			orderGoodsList.add(conversionOrderGoods(goods));
		}
		stockOutOrderService.saveOrder(stockOutOrder, orderGoodsList);
	}

	/**
	 * 查询出库概要信息
	 *
	 * @param request
	 * @param branchCode
	 * @param customerId
	 * @param orderCode
	 * @param orderDate
	 * @return
	 * @author Bill XU
	 */
	@RequestMapping(value = "/querysummary", method = RequestMethod.POST)
	public StaticExchangeEntity<StockOutOrder> querySummary(String branchCode, String customerId, String orderCode, String orderDate) {
		if (log.isInfoEnabled()) {
			log.info("branchCode: " + branchCode + "customerId: " + customerId + ";orderCode:" + orderCode + ";orderDate:" + orderDate);
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		StaticExchangeEntity<StockOutOrder> result = new StaticExchangeEntity<StockOutOrder>();
		List<StockOutOrder> orderList = stockOutOrderService.findByIdCustomerIdDate(tenantId, branchCode, customerId, orderCode, orderDate,
				OutOrderState.PICK_FINISH.getValue());
		result.setMain(orderList);
		return result;

	}

	/**
	 * 出库订单详细信息
	 *
	 * @param request
	 * @param orderId
	 * @return
	 * @author Bill XU
	 */
	@RequestMapping(value = "/querydetail", method = RequestMethod.POST)
	public StaticExchangeEntity<PickUpScan> queryDetail(String orderId, String token) {
		StaticExchangeEntity<PickUpScan> result = new StaticExchangeEntity<PickUpScan>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		List<PickUpScan> pickUpScans = stockPickUpService.findPickUpByOrderId(tenantId, branchCode, Integer.parseInt(orderId));
		if (pickUpScans.isEmpty()) {
			result.setErrorCode("w20005");
			result.setErrorMessage(MessageHelper.getMessage("w20005"));
			return result;
		}
		result.setMain(pickUpScans);
		return result;

	}

	/**
	 *
	 * 查询出库订单详情
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@SuppressWarnings("rawtypes")
	@RequestMapping(value = "/querydetail/find", method = RequestMethod.POST)
	public StaticExchangeEntity queryDetail(@RequestBody StaticExchangeEntity condition, HttpServletRequest request) {
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("w1102");
			condition.setErrorMessage(MessageHelper.getMessage("w1102"));
			return condition;
		}
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		Object orderIdParam = simpleCriteMap.get("orderId");
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer orderId = null;
		if (orderIdParam != null) {
			orderId = NumberUtils.toInt(orderIdParam.toString());
		}
		List<GoodsTypeExtend> goodsTypes = stockOutOrderGoodsService.findGoodsTypeExtprop(tenantId, null, orderId);
		List<OrderGoods> orderGoods = stockOutOrderGoodsService.findGoodsFromStockOutOrder(tenantId, null, orderId);
		Map<String, Object> dataMap = new HashMap<String, Object>();
		dataMap.put("goodsTypes", goodsTypes);
		dataMap.put("orderGoods", orderGoods);
		condition.setExtraInfo(dataMap);
		return condition;
	}

	/**
	 * 出库扫描上传
	 *
	 * @param request
	 * @param condition
	 * @return
	 * @author Bill XU
	 */
	@RequestMapping(value = "/commit", method = RequestMethod.POST)
	public Map<String, Object> submitData(HttpServletRequest request, @RequestBody StaticExchangeEntity<StockOutScan> condition) {

		Map<String, Object> resultMap = new HashMap<String, Object>();
		List<StockOutScan> stockOutScanDatas = condition.getMain();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		if (stockOutScanDatas != null && stockOutScanDatas.size() > 0) {
			for (StockOutScan outScan : stockOutScanDatas) {
				outScan.setTenantId(tenantId);
			}
		}
		stockOutScanService.stockOutDataCommit(stockOutScanDatas);
		resultMap.put("status", 0);
		resultMap.put("message", MessageHelper.getMessage("p3006"));
		return resultMap;

	}

	/**
	 *
	 *
	 * 出库订单查询
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<StockOutOrder> query(@RequestBody StaticExchangeEntity<StockOutOrder> condition) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 用于填充出库订单的查询参数
		StockOutOrder queryStockOutOrder = new StockOutOrder();
		queryStockOutOrder.setTenantId(tenantId);
		queryStockOutOrder.setBranchCode(branchCode);

		// 验证数据
		Map<String, Object> map = condition.getSimpleCriteria();
		if (map != null) {
			if (map.get("orderCode") != null) {
				// 出库订单编号
				String orderCodes = (String) map.get("orderCode");
				String ordercode = null;
				String arrays[] = orderCodes.split("\n");
				List<String> conditionOrderCodes = new ArrayList<String>();
				for (String orderCode : arrays) {
					ordercode = orderCode.trim();
					// 判断List集合中是否存再重复
					if (conditionOrderCodes.contains(ordercode)) {
						continue;
					}
					conditionOrderCodes.add(ordercode);
				}
				queryStockOutOrder.setOrderCodes(conditionOrderCodes);
			} else {
				if (map.get("orderDate") != null) {
					List<String> orderDate = (List<String>) map.get("orderDate");
					String startTime = orderDate.get(0);
					queryStockOutOrder.setStartTime(DateUtil.parseISODate(startTime));
					if (orderDate.size() > 1) {
						String endTime = orderDate.get(1);
						queryStockOutOrder.setEndTime(DateUtil.parseISODate(endTime));
					}
				}
				if (map.get("customerId") != null) {
					queryStockOutOrder.setCustomerId((Integer) map.get("customerId"));
				}
				queryStockOutOrder.setReceiverName((String) map.get("receiverName"));
				if (map.get("state") != null) {

					queryStockOutOrder.setState(Integer.parseInt(map.get("state").toString()));
				}
				queryStockOutOrder.setSendAddress((String) map.get("sendAddress"));
			}

			// 多个状态查询处理 swing.luo
			String multiStates = (String) map.get("multiStates");
			if (StringUtils.isNotBlank(multiStates)) {
				String[] stateStrArr = null;
				Integer[] statesIntArr = null;
				stateStrArr = StringUtils.split(multiStates, ",");
				statesIntArr = new Integer[stateStrArr.length];
				for (int i = 0; i < stateStrArr.length; i++) {
					statesIntArr[i] = Integer.valueOf(stateStrArr[i]);
				}
				queryStockOutOrder.setMultiStates(statesIntArr);
			}
		}
		StaticExchangeEntity<StockOutOrder> datas = new StaticExchangeEntity<StockOutOrder>();
		datas.setMain(stockOutOrderService.findStockOutOrder(queryStockOutOrder));
		return datas;
	}

	/**
	 *
	 * 生成出货订单号
	 *
	 * @param tenantId
	 * @return
	 */
	private String generateOrderNo(Integer tenantId) {
		DynamicEntity entity = new DynamicEntity();
		entity.setValue("systemDate", new Date());
		String boCode = "out_stockoutorder", fieldCode = "ordercode";
		return sequenceRuleService.generateSeqRuleNumber(tenantId, boCode, fieldCode, entity);
	}

	/**
	 * 生成批次号
	 *
	 * @param tenantId
	 * @return
	 */
	private String generateLotNo(Integer tenantId) {
		DynamicEntity entity = new DynamicEntity();
		entity.setValue("systemDate", new Date());
		String boCode = "out_stockoutordergoods", fieldCode = "lotno";
		return sequenceRuleService.generateSeqRuleNumber(tenantId, boCode, fieldCode, entity);
	}

	/**
	 *
	 * 动态对象转换为出库订单货物
	 *
	 * @param dynamicGoods
	 * @return
	 */
	private static StockOutOrderGoods conversionOrderGoods(OrderGoods orderGoods) {
		StockOutOrderGoods goods = new StockOutOrderGoods();
		goods.setGoodsId(orderGoods.getGoodsId());
		goods.setLotNo(orderGoods.getLotNo());
		goods.setQuantity(orderGoods.getQuantity());
		goods.setTenantId(orderGoods.getTenantId());
		goods.setPackageTypeId(orderGoods.getPackageTypeId());
		return goods;
	}

	/**
	 *
	 * 根据订单ID查询商品
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/queryordergoods", method = RequestMethod.POST)
	public StaticExchangeEntity<OrderGoods> queryByOrderId(@RequestBody StaticExchangeEntity<OrderGoods> condition) {
		// 验证数据
		Map<String, Object> map = condition.getSimpleCriteria();
		Integer orderId = null;
		if (map.get("orderId") != null) {
			orderId = Integer.parseInt(map.get("orderId").toString());
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<OrderGoods> goods = stockOutOrderGoodsService.findByOrderId(tenantId, orderId);

		StaticExchangeEntity<OrderGoods> datas = new StaticExchangeEntity<OrderGoods>();
		datas.setMain(goods);

		return datas;
	}

	/**
	 *
	 * 修改出库订单
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public StaticExchangeEntity<StockOutOrder> update(@RequestBody StaticExchangeEntity<StockOutOrder> entity, HttpServletRequest request) {
		List<StockOutOrder> orderList = entity.getMain();
		Map<String, Object> extraInfo = new HashMap<String, Object>();
		if (orderList.size() <= 0) {
			entity.setExtraInfo(extraInfo);
			extraInfo.put("status", 0);
			extraInfo.put("message", MessageHelper.getMessage("w3005"));
			return entity;
		}
		StockOutOrder stockOutOrder = orderList.get(0);
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();
		// 设置订单号
		stockOutOrder.setBranchCode(branchCode);
		stockOutOrder.setTenantId(tenantId);
		stockOutOrder.setOperatorId(userId);
		stockOutOrder.setOperateTime(new Date());
		// 接收客户名称
		String receiverText = stockOutOrder.getReceiverText();
		if (StringUtils.isNotBlank(receiverText) && !StringUtils.equals(receiverText, stockOutOrder.getReceiverName())) {
			stockOutOrder.setReceiverId(null);
			stockOutOrder.setReceiverName(receiverText);
		}
		List<StockOutOrderGoods> orderGoodsList = new ArrayList<StockOutOrderGoods>();
		List<OrderGoods> goodsList = stockOutOrder.getGoods();
		if (goodsList == null || goodsList.isEmpty()) {
			throw new CLException("w3003");
		}

		OrderGoods goods = null;
		for (int i = 0; i < goodsList.size(); i++) {
			goods = goodsList.get(i);
			// 设置批次号
			goods.setLotNo(generateLotNo(tenantId));
			goods.setTenantId(tenantId);
			orderGoodsList.add(conversionOrderGoods(goods));
		}
		stockOutOrder.setState(1);
		try {
			stockOutOrderService.updateStockOutOrder(stockOutOrder, orderGoodsList);
			extraInfo.put("status", 1);
			extraInfo.put("message", MessageHelper.getMessage("w3006"));
		} catch (Exception e) {
			log.info(e.getMessage());
			extraInfo.put("status", 0);
			extraInfo.put("message", MessageHelper.getMessage("w3005"));
		}
		entity.setExtraInfo(extraInfo);
		return entity;
	}

	/**
	 *
	 * 根据订单ID查询商品
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/queryorderdetail", method = RequestMethod.POST)
	public DynamicExchangeEntity queryOrderDetail(@RequestBody DynamicExchangeEntity condition, HttpServletRequest request) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		List<DynamicEntity> result = new ArrayList<DynamicEntity>();
		if (simpleCriteria != null) {
			Integer customerId = (Integer) simpleCriteria.get("customerId");
			Integer orderId = (Integer) simpleCriteria.get("orderId");
			result = stockOutOrderGoodsService.queryOrderDetail(orderId, tenantId, customerId, branchCode);
		}
		condition.setMain(result);
		return condition;
	}

	/**
	 * 打印功能，从视图中查询订单数据
	 *
	 * @param request
	 * @param customerId
	 * @param orderId
	 * @return
	 */
	@RequestMapping(value = "/print/data/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findPrintStockOutOrderData(HttpServletRequest request, String orderIds) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("branchCode", branchCode);
		// 2. 获得订单id列表
		List<Integer> orderIdList = new ArrayList<Integer>();
		if (StringUtils.isNotBlank(orderIds)) {
			String[] orderIdStr = orderIds.split(",");
			if (orderIdStr != null && orderIdStr.length > 0) {
				Integer count = orderIdStr.length;
				for (int i = 0; i < count; i++) {
					if (StringUtils.isNotBlank(orderIdStr[i])) {
						Integer orderId = NumberUtils.toInt(orderIdStr[i]);
						orderIdList.add(orderId);
					}
				}
			}
		}
		params.put("orderIds", orderIdList);
		DynamicExchangeEntity entity = new DynamicExchangeEntity();

		entity.setMain(stockOutOrderService.findPrintStockOutOrderData(params));
		return entity;
	}
}
