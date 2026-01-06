/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.finance;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.entity.OrderCondition;
import com.chenlai.cloud.dms.order.service.IOrderService;
import com.chenlai.cloud.dms.util.OrderConditionUtils;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 客户运费结算
 * 
 * @author swing.luo
 */
@RequestMapping("/finance")
@RestController
public class FinanceController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IOrderService orderService;

	/**
	 * 查询订单拣订单
	 *
	 * @param condition jslet传递的查询条件
	 * @return entity静态实体类
	 */
	@RequestMapping(value = "/queryorder", method = RequestMethod.POST)
	public StaticExchangeEntity<Order> queryorder(@RequestBody StaticExchangeEntity<Order> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		StaticExchangeEntity<Order> entity = new StaticExchangeEntity<Order>();
		Map<String, Object> criteriaMap = condition.getSimpleCriteria();
		OrderCondition orderParam = null;
		Integer tenantId = null;
		String branchCode = null;
		List<Order> orderList = null;
		try {
			if (criteriaMap == null) {
				entity.setErrorCode("d2000");
				entity.setErrorMessage(MessageHelper.getMessage("d2000"));
				return entity;
			}
			// 处理查询条件
			tenantId = userSession.getTenantId();
			branchCode = userSession.getBranchCode();
			orderParam = OrderConditionUtils.converToCondition(criteriaMap);
			orderParam.setTenantId(tenantId);
			orderParam.setBranchCode(branchCode);
			orderList = orderService.findOrderList(orderParam);
			entity.setMain(orderList);
			return entity;
		} catch (Exception e) {
			log.error("预分拣查询失败", e);
			throw e;
		} finally {
			orderParam = null;
			userSession = null;
			entity = null;
			criteriaMap = null;
			orderParam = null;
			tenantId = null;
			orderList = null;
			branchCode = null;
		}
	}

	/**
	 *
	 * 保存客户运费结算信息
	 *
	 * @param orderNos
	 * @param branchCode
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/savesettlement", method = RequestMethod.POST)
	public StaticExchangeEntity<Order> savesettlement(@RequestBody StaticExchangeEntity<Order> entities, HttpServletRequest request) throws Exception {
		UserSession userSession = null;
		Integer settlementOperator = null;
		Integer settlementState = null;
		Date settlementTime = null;
		List<Order> orderList = null;
		List<Order> updateList = null;
		Order updateOrder = null;
		Double totalFreight = null;
		try {
			orderList = entities.getMain();
			if (orderList == null || orderList.isEmpty()) {
				return entities;
			}
			updateList = new ArrayList<Order>(orderList.size());
			// 得到登录用户的信息
			userSession = UserSessionContext.getSessionContext();
			settlementOperator = userSession.getUserId();
			settlementTime = DateUtil.getNow();

			for (Order order : orderList) {
				settlementState = order.getSettlementState();
				totalFreight = order.getTotalFreight();
				updateOrder = new Order();
				updateOrder.setOrderNo(order.getOrderNo());
				updateOrder.setTenantId(order.getTenantId());
				updateOrder.setSettlementState(settlementState);
				updateOrder.setDispatchBranch(order.getDispatchBranch());
				updateOrder.setReceiverDestination(order.getReceiverDestination());
				if (settlementState != null && settlementState.equals(Order.SettlementState.YES_SET.getValue())) {
					if (totalFreight == null) {
						throw new CLException("d8003", new String[] { order.getOrderNo() });
					}
					updateOrder.setTotalFreight(totalFreight);
					// 结算时间，结算人
					order.setSettlementTime(settlementTime);
					order.setSettlementOperator(settlementOperator);
					// 结算时间，结算人
					updateOrder.setSettlementTime(settlementTime);
					updateOrder.setSettlementOperator(settlementOperator);
				}
				updateList.add(updateOrder);
			}
			orderService.updateOrderSettlementList(updateList);
			return entities;
		} catch (CLException e) {
			throw e;
		} catch (Exception e) {
			log.error("重新分拣网点出现异常", e);
			throw new CLException("d2003");
		} finally {
			userSession = null;
		}
	}

	/**
	 *
	 * 保存客户货款结算
	 *
	 * @param entities
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/savegoodspayment", method = RequestMethod.POST)
	public StaticExchangeEntity<Order> saveGoodsPayment(@RequestBody StaticExchangeEntity<Order> entities, HttpServletRequest request)
			throws Exception {
		UserSession userSession = null;
		Integer paymentGoodsOperator = null;
		Integer paymentGoodsState = null;
		Date paymentGoodsTime = null;
		List<Order> orderList = null;
		List<Order> updateList = null;
		Order updateOrder = null;
		try {
			orderList = entities.getMain();
			if (orderList == null || orderList.isEmpty()) {
				return entities;
			}
			updateList = new ArrayList<Order>(orderList.size());
			// 得到登录用户的信息
			userSession = UserSessionContext.getSessionContext();
			paymentGoodsOperator = userSession.getUserId();
			paymentGoodsTime = DateUtil.getNow();
			for (Order order : orderList) {
				updateOrder = new Order();
				// 订单状态是否为已结算
				paymentGoodsState = order.getPaymentGoodsState();
				updateOrder.setOrderNo(order.getOrderNo());
				updateOrder.setTenantId(order.getTenantId());
				updateOrder.setPaymentGoods(order.getPaymentGoods());
				updateOrder.setPaymentGoodsState(paymentGoodsState);
				updateOrder.setPaymentCurrencyId(order.getPaymentCurrencyId());
				updateOrder.setPayMethod(order.getPayMethod());
				updateOrder.setOldPaymentGoods(order.getOldPaymentGoods());
				updateOrder.setCancelPayment(order.getCancelPayment());
				if (paymentGoodsState != null && paymentGoodsState.equals(Order.SettlementState.YES_SET.getValue())) {
					updateOrder.setPaymentGoodsTime(paymentGoodsTime);
					updateOrder.setPaymentGoodsOperator(paymentGoodsOperator);
					order.setPaymentGoodsTime(paymentGoodsTime);
					order.setPaymentGoodsOperator(paymentGoodsOperator);
				}
				updateList.add(updateOrder);
			}
			orderService.updatePaymentGoodsList(updateList);
			// 保存成功后将老货款跟货款数据保持一致
			for (Order order : orderList) {
				order.setOldPaymentGoods(order.getPaymentGoods());
			}
			return entities;
		} catch (CLException e) {
			throw e;
		} catch (Exception e) {
			log.error("重新分拣网点出现异常", e);
			throw e;
		} finally {
			userSession = null;
			paymentGoodsOperator = null;
			paymentGoodsState = null;
			paymentGoodsTime = null;
			orderList = null;
			updateList = null;
		}
	}
}
