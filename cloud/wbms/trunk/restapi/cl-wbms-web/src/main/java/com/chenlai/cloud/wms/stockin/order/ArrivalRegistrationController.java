/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order;

import java.util.ArrayList;
import java.util.Date;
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
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.wms.stockin.order.entity.ArrivalRegistration;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder.InOrderState;
import com.chenlai.cloud.wms.stockin.order.service.IArrivalRegisterAndStockService;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderService;

/**
 *
 * 到货登记控制层
 *
 * @author abin.ge
 */
@RestController
@RequestMapping("/arrivalregistration")
public class ArrivalRegistrationController {

	@Autowired
	private IArrivalRegisterAndStockService arrivalRegisterAndStockService;

	@Autowired
	private IStockInOrderService stockInOrderService;

	/**
	 * 到货登记查询
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity findArrivalRegistration(@RequestBody StaticExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Map<String, Object> simpleCriteriaMap = entity == null ? null : entity.getSimpleCriteria();
		List<ArrivalRegistration> arrivalRegistrations = arrivalRegisterAndStockService.findArrivalRegistration(tenantId, branchCode,
				simpleCriteriaMap);
		entity.setMain(arrivalRegistrations);
		return entity;
	}

	/**
	 *
	 * 到货登记 ,将"确认" 状态 更新成 "到货" 状态 并级联更新货物状态
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/confirm/update", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInOrder> updateArrivalAndStockState(@RequestBody StaticExchangeEntity<StockInOrder> condition) {
		// 1. 如果提交的对象为空就提示错误
		if (condition == null || condition.getMain() == null || condition.getExtraInfo() == null
				|| condition.getExtraInfo().get("arrivedTime") == null) {
			condition.setErrorCode("w1102");
			condition.setErrorMessage(MessageHelper.getMessage("w1102"));
			return condition;
		}
		Date arrivedTime = DateUtil.parseISODate(condition.getExtraInfo().get("arrivedTime").toString());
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

		Integer operatorId = userSession.getStaffId();
		if (operatorId == null) {
			operatorId = userSession.getUserId();
		}
		arrivalRegisterAndStockService.updateArrivalAndStockState(userSession.getTenantId(), operatorId, userSession.getBranchCode(), arrivedTime,
				orderIds);
		return condition;
	}

	/**
	 *
	 * 取消登记 ,将"到货" 状态 更新成"确认"状态,并将时间置为空
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/arrive/update", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInOrder> updateForConfirmState(@RequestBody StaticExchangeEntity<StockInOrder> condition) {
		// 1. 如果提交的对象为空就提示错误
		if (condition == null || condition.getMain() == null) {
			condition.setErrorCode("w1103");
			condition.setErrorMessage(MessageHelper.getMessage("w1103"));
			return condition;
		}
		// 2. 获得订单编号列表
		List<StockInOrder> stockInOrders = condition.getMain();
		List<Integer> orderIds = new ArrayList<Integer>();
		Integer orderSize = stockInOrders.size();
		StockInOrder stockInOrder = null;
		for (int i = 0; i < orderSize; i++) {
			stockInOrder = stockInOrders.get(i);
			orderIds.add(stockInOrder.getOrderId());
		}
		// 3. 获得用户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer operatorId = userSession.getStaffId();
		if (operatorId == null) {
			operatorId = userSession.getUserId();
		}
		arrivalRegisterAndStockService.updateStockInOrderState(InOrderState.CONFIRM.getValue(), null, userSession.getTenantId(),
				userSession.getBranchCode(), orderIds, operatorId, null);
		return condition;
	}

}
