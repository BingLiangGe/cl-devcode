/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.order.entity.OrderFee;
import com.chenlai.cloud.dms.order.service.IOrderFeeService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 订单费用
 * 
 * @author swing.luo
 */
@RestController
@RequestMapping("/orderfee")
public class OrderFeeController {

	@Autowired
	private IOrderFeeService orderFeeService;

	/**
	 * 
	 * 根据订单状态查询费用明细
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/orderfeedetail", method = RequestMethod.POST)
	public StaticExchangeEntity<OrderFee> orderFeeDetail(@RequestBody StaticExchangeEntity<OrderFee> condition) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> criteria = condition.getSimpleCriteria();
		String orderNo = (String) criteria.get("orderNo");
		List<OrderFee> orderFeeList = orderFeeService.getOrderFeeByOrderNo(tenantId, orderNo);
		StaticExchangeEntity<OrderFee> orderFee = new StaticExchangeEntity<OrderFee>();
		orderFee.setMain(orderFeeList);
		return orderFee;
	}
}
