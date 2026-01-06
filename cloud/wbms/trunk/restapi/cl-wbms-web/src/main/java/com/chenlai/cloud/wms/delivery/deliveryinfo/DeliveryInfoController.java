/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.delivery.deliveryinfo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.wms.delivery.entity.DeliveryInfo;
import com.chenlai.cloud.wms.delivery.service.IDeliveryInfoService;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder.OutOrderState;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderGoodsService;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderService;

/**
 * 送货信息控制器
 *
 * @author Fly.Wen
 */
@RestController
@RequestMapping(value = "/deliveryinfo")
public class DeliveryInfoController {

	@Autowired
	private IDeliveryInfoService deliveryInfoService;

	@Autowired
	private IStockOutOrderGoodsService stockOutOrderGoodsService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private IStockOutOrderService stockOutOrderService;

	private static final String BO_CODE = "out_delivery";

	private static final String FIELD_CODE = "sendordercode";

	/**
	 *
	 * 送货信息查询
	 *
	 * @param condition jslet传递的查询条件
	 * @return 返回送货信息数据
	 */
	@RequestMapping(value = "find", method = RequestMethod.POST)
	public StaticExchangeEntity<DeliveryInfo> finddeliveryinfo(@RequestBody StaticExchangeEntity<DeliveryInfo> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		// 查询条件实体类
		DeliveryInfo deliveryInfo = new DeliveryInfo();
		deliveryInfo.setTenantId(tenantId);
		deliveryInfo.setBranchCode(branchCode);
		if (condition != null) {
			Map<String, Object> simpleCriteriaMap = condition.getSimpleCriteria();
			// 填充送货订单查询条件
			String sendOrderCodeParam = (String) simpleCriteriaMap.get("sendOrderCode");
			String sendordercode = null;
			Object customerId = simpleCriteriaMap.get("customerId");
			if (StringUtils.isNotBlank(sendOrderCodeParam)) {
				String[] tempCodesArr = null;
				tempCodesArr = sendOrderCodeParam.split("\n");
				List<String> conditionSendOrderCodes = new ArrayList<String>();
				for (String sendOrderCode : tempCodesArr) {
					sendordercode = sendOrderCode.trim();
					// 判断List集合中是否存再重复
					if (conditionSendOrderCodes.contains(sendordercode)) {
						continue;
					}
					conditionSendOrderCodes.add(sendordercode);
				}
				deliveryInfo.setSendOrderCodes(conditionSendOrderCodes);
			}

			// 填充订单编号查询条件
			deliveryInfo.setOrderCode((String) simpleCriteriaMap.get("orderCode"));
			if (customerId != null) {
				// 填充委托客户查询条件
				deliveryInfo.setCustomerId((Integer) customerId);
			}
			// 填充联系人查询条件
			deliveryInfo.setContactor((String) simpleCriteriaMap.get("contactor"));
			// 填充联系电话查询条件
			deliveryInfo.setContactorPhone((String) simpleCriteriaMap.get("contactorPhone"));
			@SuppressWarnings("unchecked")
			List<String> deliveryTime = (List<String>) condition.getSimpleCriteria().get("operateTime");
			// 填充收货公司查询条件
			deliveryInfo.setReceiverCompany((String) simpleCriteriaMap.get("receiverCompany"));

			if (deliveryTime != null) {
				Date queryTimeStart = null;
				Date queryTimeEnd = null;
				String deliveryStart = deliveryTime.get(0);
				if (StringUtils.isNotBlank(deliveryStart)) {
					queryTimeStart = DateUtil.parseISODate(deliveryStart);
					deliveryInfo.setQueryTimeStart(queryTimeStart);
				}
				if (deliveryTime.size() > 1) {
					String deliveryEnd = deliveryTime.get(1);
					queryTimeEnd = DateUtil.parseISODate(deliveryEnd);
					deliveryInfo.setQueryTimeEnd(queryTimeEnd);
				}
			}
		}
		List<DeliveryInfo> rows = deliveryInfoService.findDeliveryInfoList(deliveryInfo);
		StaticExchangeEntity<DeliveryInfo> deliverys = new StaticExchangeEntity<DeliveryInfo>();
		deliverys.setMain(rows);
		return deliverys;
	}

	/**
	 *
	 * 根据送货单号ID查询对应送货详细信息
	 *
	 * @param condition jslet传递的查询条件
	 * @return 返回送货信息数据
	 */
	@RequestMapping(value = "finddetail", method = RequestMethod.POST)
	public StaticExchangeEntity<DeliveryInfo> findDeliveryBySendOrderId(@RequestBody StaticExchangeEntity<DeliveryInfo> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> map = condition.getSimpleCriteria();
		Integer sendOrderId = (Integer) map.get("sendOrderId");
		List<DeliveryInfo> deliveryList = deliveryInfoService.findDeliveryBySendOrderId(tenantId, sendOrderId);

		StaticExchangeEntity<DeliveryInfo> deliveryBean = new StaticExchangeEntity<DeliveryInfo>();
		deliveryBean.setMain(deliveryList);
		return deliveryBean;
	}

	/**
	 *
	 * 修改送货信息
	 *
	 * @param entity jslet传递的实体参数
	 * @return 返回送货信息数据
	 */
	@RequestMapping(value = "update", method = RequestMethod.POST)
	public StaticExchangeEntity<DeliveryInfo> updateDeliveryInfo(@RequestBody StaticExchangeEntity<DeliveryInfo> entity) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<DeliveryInfo> deliveryList = entity.getMain();
		DeliveryInfo bean = deliveryList.get(0);
		bean.setTenantId(tenantId);

		deliveryInfoService.updateDeliveryBysendOrderId(bean);
		return entity;
	}

	/**
	 *
	 * 查询出库订单信息
	 *
	 * @param entity jslet传递的实体参数
	 * @return 返回出库订单信息数据
	 */
	@RequestMapping(value = "findstockorder", method = RequestMethod.POST)
	public StaticExchangeEntity<StockOutOrder> findstockorder(@RequestBody StaticExchangeEntity<StockOutOrder> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		// 存放查询条件参数
		StockOutOrder stockOutOrder = new StockOutOrder();
		// 填充出库订单类型为出库的条件
		stockOutOrder.setState(OutOrderState.PICK_FINISH.getValue());
		// 填充租户ID数据筛选条件
		stockOutOrder.setTenantId(tenantId);
		stockOutOrder.setBranchCode(branchCode);
		if (condition != null) {
			Map<String, Object> simpleCriteriaMap = condition.getSimpleCriteria();
			// 填充订单编号查询条件
			String[] orderCodeArr = null;
			String ordercode = null;
			String orderCodeParam = (String) simpleCriteriaMap.get("orderCode");
			Object customerId = simpleCriteriaMap.get("customerId");
			String receiverName = (String) simpleCriteriaMap.get("receiverName");
			if (StringUtils.isNotBlank(orderCodeParam)) {
				orderCodeArr = orderCodeParam.split("\n");
				List<String> conditionOrderCodes = new ArrayList<String>();
				for (String orderCode : orderCodeArr) {
					ordercode = orderCode.trim();
					// 判断List集合中是否存再重复
					if (conditionOrderCodes.contains(ordercode)) {
						continue;
					}
					conditionOrderCodes.add(ordercode);
				}
				stockOutOrder.setOrderCodes(conditionOrderCodes);
			}
			if (customerId != null) {
				// 填充委托客户查询条件
				stockOutOrder.setCustomerId((Integer) customerId);
			}
			// 填充送货地址查询条件
			stockOutOrder.setSendAddress((String) simpleCriteriaMap.get("sendAddress"));
			// 填充收货客户查询条件
			stockOutOrder.setReceiverName(receiverName);
			// 填充订单时间范围查询条件
			@SuppressWarnings("unchecked")
			List<String> orderTime = (List<String>) condition.getSimpleCriteria().get("orderDate");
			if (orderTime != null) {
				Date queryTimeStart = null;
				Date queryTimeEnd = null;
				String deliveryStart = orderTime.get(0);
				if (StringUtils.isNotBlank(deliveryStart)) {
					queryTimeStart = DateUtil.parseISODate(deliveryStart);
					stockOutOrder.setStartTime(queryTimeStart);
				}
				if (orderTime.size() > 1) {
					String deliveryEnd = orderTime.get(1);
					queryTimeEnd = DateUtil.parseISODate(deliveryEnd);
					stockOutOrder.setEndTime(queryTimeEnd);
				}
			}
		}
		List<StockOutOrder> rows = deliveryInfoService.findStockOutOrderList(stockOutOrder);
		StaticExchangeEntity<StockOutOrder> entity = new StaticExchangeEntity<StockOutOrder>();
		entity.setMain(rows);
		return entity;
	}

	/**
	 *
	 * 根据送货单号查询对应送货详细信息
	 *
	 * @param condition jslet传递的查询条件
	 * @return 返回送货信息数据
	 */
	@RequestMapping(value = "findoutorder", method = RequestMethod.POST)
	public StaticExchangeEntity<DeliveryInfo> findStockGoods(@RequestBody StaticExchangeEntity<StockOutOrder> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> map = condition.getSimpleCriteria();
		// 根据出库订单ID查询对应商品信息接口调用
		Integer orderId = (Integer) map.get("orderId");
		// 查询出库订单
		StockOutOrder outOrder = stockOutOrderService.findById(tenantId, orderId);
		List<DeliveryInfo> resultList = new ArrayList<DeliveryInfo>();
		DeliveryInfo delivery = new DeliveryInfo();
		// 从PAAS接口获取送货单号
		DynamicEntity dynamicEntity = new DynamicEntity();
		dynamicEntity.setValue("systemDate", new Date());
		delivery.setSendOrderCode(sequenceRuleService.generateSeqRuleNumber(tenantId, BO_CODE, FIELD_CODE, dynamicEntity));
		delivery.setSendAddress(outOrder.getSendAddress());// 从出库订单中拿出送货地址

		resultList.add(delivery);
		StaticExchangeEntity<DeliveryInfo> deliveryBean = new StaticExchangeEntity<DeliveryInfo>();
		deliveryBean.setMain(resultList);
		return deliveryBean;
	}

	/**
	 *
	 * 保存发货信息
	 *
	 * @param entity jslet传递的实体参数
	 * @return 返回送货信息数据
	 */
	@RequestMapping(value = "save", method = RequestMethod.POST)
	public StaticExchangeEntity<StockOutOrder> saveDeliveryInfo(@RequestBody StaticExchangeEntity<DeliveryInfo> entity) throws Exception {
		List<DeliveryInfo> deliveryList = entity.getMain();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();
		DeliveryInfo deliveryBean = deliveryList.get(0);
		deliveryBean.setOperatorId(userId);
		deliveryBean.setBranchCode(branchCode);
		deliveryBean.setOperateTime(new Date());
		// 填充租户ID
		deliveryBean.setTenantId(tenantId);
		// 保存送货信息
		deliveryInfoService.saveDeliveryInfo(deliveryBean);

		StaticExchangeEntity<StockOutOrder> orderEntity = new StaticExchangeEntity<StockOutOrder>();
		return orderEntity;
	}
}
