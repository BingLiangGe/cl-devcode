/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.order.dao.IOrderFeeDao;
import com.chenlai.cloud.dms.order.entity.OrderFee;
import com.chenlai.cloud.dms.order.entity.OrderFeeExtended;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 订单费用
 * 
 * @author swing.luo
 */
@Service("orderFeeService")
public class OrderFeeServiceImpl implements IOrderFeeService {

	@Autowired
	private IOrderFeeDao orderFeeDao;

	@Override
	public List<OrderFee> getOrderFeeByOrderNo(Integer tenantId, String orderNo) {
		return orderFeeDao.getOrderFeeByOrderNo(tenantId, orderNo);
	}

	@Override
	public List<OrderFeeExtended> findOrderFee(Integer tenantId, Integer senderCustomerId, Date startOrderTime, Date endOrderTime) {
		return orderFeeDao.findOrderFee(tenantId, senderCustomerId, startOrderTime, endOrderTime);
	}

	@Override
	public List<IDynamicEntity> findOrderFeeByNo(Map<String, Object> param) {

		return orderFeeDao.findOrderFeeByNo(param);
	}

}
