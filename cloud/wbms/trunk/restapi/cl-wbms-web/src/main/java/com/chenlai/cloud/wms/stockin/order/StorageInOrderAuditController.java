/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;
import com.chenlai.cloud.wms.stockin.order.service.IStorageInOrderAuditService;

/**
 * 入库订单审核控制层
 *
 * @author abin.ge
 */
@RestController
@RequestMapping("/storageinorderaudit")
public class StorageInOrderAuditController {

	@Autowired
	private IStorageInOrderAuditService storageInOrderAuditService;

	/**
	 *
	 * 入库订单审核查询
	 *
	 * @param entity
	 * @param request
	 * @return
	 */

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity findStorageInOrderAudit(@RequestBody StaticExchangeEntity entity, HttpServletRequest request) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Map<String, Object> simpleCriteriaMap = entity == null ? null : entity.getSimpleCriteria();
		List<StockInOrder> stockInOrders = storageInOrderAuditService.findStorageInOrderAudit(userSession.getTenantId(), userSession.getBranchCode(),
				simpleCriteriaMap);
		entity.setMain(stockInOrders);
		return entity;
	}

	/**
	 *
	 * 入库订单审核,将"制单"状态更新为"确认"状态
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/confirm/update", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInOrder> updateConfirmState(@RequestBody StaticExchangeEntity<StockInOrder> condition) {
		// 1. 如果提交的对象为空就提示错误
		if (condition == null || condition.getMain() == null) {
			condition.setErrorCode("w1102");
			condition.setErrorMessage(MessageHelper.getMessage("w1102"));
			return condition;
		}
		// 2. 获得订单编号列表
		List<StockInOrder> stockInOrders = condition.getMain();
		List<Integer> orderIds = new ArrayList<Integer>();
		StockInOrder stockInOrder = null;
		Integer orderSize = stockInOrders.size();
		for (int i = 0; i < orderSize; i++) {
			stockInOrder = stockInOrders.get(i);
			orderIds.add(stockInOrder.getOrderId());
		}
		// 3. 获得用户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		// 4. 通过审核
		storageInOrderAuditService.updateConfirmState(userSession.getTenantId(), userSession.getBranchCode(), orderIds);
		return condition;
	}

	/**
	 *
	 * 入库订单审核,将"确认"状态修改成"制单"状态
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/modified/update", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInOrder> updateModifiedState(@RequestBody StaticExchangeEntity<StockInOrder> condition) {
		// 1. 如果提交的对象为空就提示错误
		if (condition == null || condition.getMain() == null) {
			condition.setErrorCode("w1103");
			condition.setErrorMessage(MessageHelper.getMessage("w1103"));
			return condition;
		}
		// 2. 获得订单编号列表
		List<StockInOrder> stockInOrders = condition.getMain();
		List<Integer> orderIds = new ArrayList<Integer>();
		StockInOrder stockInOrder = null;
		Integer orderSize = stockInOrders.size();
		for (int i = 0; i < orderSize; i++) {
			stockInOrder = stockInOrders.get(i);
			orderIds.add(stockInOrder.getOrderId());
		}
		// 3. 获得用户信息
		UserSession userSession = UserSessionContext.getSessionContext();

		// 4.审核取消
		storageInOrderAuditService.updateModifiedState(userSession.getTenantId(), userSession.getBranchCode(), orderIds);
		return condition;
	}
}
