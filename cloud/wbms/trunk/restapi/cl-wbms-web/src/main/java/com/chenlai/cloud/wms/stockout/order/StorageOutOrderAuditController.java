/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;
import com.chenlai.cloud.wms.stockout.order.service.IStorageOutOrderAuditService;

/**
 * 出库订单审核控制层
 *
 * @author abin.ge
 */
@RestController
@RequestMapping("/storageoutorderaudit")
public class StorageOutOrderAuditController {

	@Autowired
	private IStorageOutOrderAuditService storageOutOrderAuditService;

	/**
	 *
	 * 出库订单审核查询
	 *
	 * @param entity
	 * @param request
	 * @return
	 */

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity findStorageOutOrderAudit(@RequestBody StaticExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Map<String, Object> simpleCriteriaMap = entity == null ? null : entity.getSimpleCriteria();
		List<StockOutOrder> arrivalRegistrations = storageOutOrderAuditService.findStorageOutOrderAudit(tenantId, branchCode, simpleCriteriaMap);
		entity.setMain(arrivalRegistrations);
		return entity;
	}

	/**
	 *
	 * 出库订单审核,将"制单"状态更新为"确认"状态
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/confirm/update", method = RequestMethod.POST)
	public StaticExchangeEntity<StockOutOrder> updateConfirmState(@RequestBody StaticExchangeEntity<StockOutOrder> condition) {
		// 1. 如果提交的对象为空就提示错误
		if (condition == null || condition.getMain() == null) {
			condition.setErrorCode("w1102");
			condition.setErrorMessage(MessageHelper.getMessage("w1102"));
			return condition;
		}
		// 2. 获得订单编号列表
		List<StockOutOrder> stockOutOrders = condition.getMain();
		List<Integer> orderIds = new ArrayList<Integer>();
		StockOutOrder stockOutOrder = null;
		for (int i = 0; i < stockOutOrders.size(); i++) {
			stockOutOrder = stockOutOrders.get(i);
			orderIds.add(stockOutOrder.getOrderId());
		}
		// 3. 获得用户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		storageOutOrderAuditService.updateConfirmState(tenantId, branchCode, orderIds);
		return condition;
	}

	/**
	 *
	 * 出库订单审核,将"确认"状态修改成"制单"状态
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/modified/update", method = RequestMethod.POST)
	public StaticExchangeEntity<StockOutOrder> updateModifiedState(@RequestBody StaticExchangeEntity<StockOutOrder> condition) {
		// 1. 如果提交的对象为空就提示错误
		if (condition == null || condition.getMain() == null) {
			condition.setErrorCode("w1103");
			return condition;
		}
		// 2. 获得订单编号列表
		List<StockOutOrder> stockOutOrders = condition.getMain();
		List<Integer> orderIds = new ArrayList<Integer>();
		StockOutOrder stockOutOrder = null;
		Integer orderSize = stockOutOrders.size();
		for (int i = 0; i < orderSize; i++) {
			stockOutOrder = stockOutOrders.get(i);
			orderIds.add(stockOutOrder.getOrderId());
		}
		// 3. 获得用户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 4, 审核取消
		storageOutOrderAuditService.updateModifiedState(tenantId, branchCode, orderIds);
		return condition;
	}

	/**
	 *
	 * 出库订单取消
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/stockoutorder/cancel", method = RequestMethod.POST)
	public StaticExchangeEntity<StockOutOrder> stockOutOrderCancellation(@RequestBody StaticExchangeEntity<StockOutOrder> condition) {
		// 1. 如果提交的对象为空就提示错误
		if (condition == null || condition.getMain() == null) {
			condition.setErrorCode("w1103");
			return condition;
		}
		// 2. 获得订单编号列表
		List<StockOutOrder> stockOutOrders = condition.getMain();
		List<Integer> orderIds = new ArrayList<Integer>();
		StockOutOrder stockOutOrder = null;
		for (int i = 0; i < stockOutOrders.size(); i++) {
			stockOutOrder = stockOutOrders.get(i);
			orderIds.add(stockOutOrder.getOrderId());
		}
		// 3. 获得用户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 4,订单取消
		storageOutOrderAuditService.stockOutOrderCancellation(tenantId, branchCode, orderIds);
		return condition;
	}
}
