/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.dms.monitor;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.monitor.order.entity.MonitorOrder;
import com.chenlai.cloud.dms.monitor.order.service.IMonitorOrderService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 订单货物控制层
 *
 * @author Infi.wang
 */
@RestController
@RequestMapping("monitor/order")
public class MonitorOrderController {
	private static Logger logger = LoggerFactory.getLogger(MonitorOrderController.class);

	@Autowired
	private IMonitorOrderService monitorOrderService;

	/**
	 * 
	 * 查询订单编号列表
	 *
	 * @param condition 查询条件
	 * @return 订单编号列表
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity findOrderCount(@RequestBody StaticExchangeEntity condition) {
		// 查询条件不能为空
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 1. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();

		// 2. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer senderCustomerId = null;
		Date orderStartTime = null;
		Date orderEndTime = null;
		Object senderCustomerIdObj = simpleCriteMap.get("senderCustomerId");
		if (senderCustomerIdObj != null) {
			senderCustomerId = NumberUtils.toInt(senderCustomerIdObj.toString());
		}
		Object orderTimeObj = simpleCriteMap.get("createDate");
		if (orderTimeObj != null) {
			List<String> orderTimes = (List<String>) orderTimeObj;
			if (orderTimes != null && orderTimes.size() > 0) {
				orderStartTime = DateUtil.parseISODate(orderTimes.get(0));
				if (orderTimes.size() > 1) {
					orderEndTime = DateUtil.parseISODate(orderTimes.get(1));
				}
			}
		}
		// 3. 查询订单监控
		List<MonitorOrder> monitorOrders;
		try {
			monitorOrders = monitorOrderService.findOrderCount(tenantId, senderCustomerId, orderStartTime, orderEndTime);
			condition.setMain(monitorOrders);
			return condition;
		} catch (SQLException e) {
			condition.setErrorCode("d4001");
			condition.setErrorMessage(MessageHelper.getMessage("d4001"));
			logger.error(MessageHelper.getMessage("d4001"), e);
		}
		return condition;
	}
}
