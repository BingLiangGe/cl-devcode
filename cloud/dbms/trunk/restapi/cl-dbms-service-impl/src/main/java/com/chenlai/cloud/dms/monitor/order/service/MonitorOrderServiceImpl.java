/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.order.service;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.monitor.order.dao.IMonitorOrderDao;
import com.chenlai.cloud.dms.monitor.order.entity.MonitorOrder;

/**
 * 
 * 订单监控实现类
 * 
 * @author hardy.cui
 */
@Service("monitorOrderService")
public class MonitorOrderServiceImpl implements IMonitorOrderService {
	@Autowired
	private IMonitorOrderDao MonitorOrderDao;

	@Override
	public List<MonitorOrder> findOrderCount(Integer tenantId, Integer senderCustomerId, Date orderStartTime, Date orderEndTime) throws SQLException {
		return MonitorOrderDao.findOrderCount(tenantId, senderCustomerId, orderStartTime, orderEndTime);
	}
}
