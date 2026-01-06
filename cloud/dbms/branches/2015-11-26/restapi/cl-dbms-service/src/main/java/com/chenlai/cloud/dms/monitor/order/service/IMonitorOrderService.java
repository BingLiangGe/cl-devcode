/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.order.service;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.dms.monitor.order.entity.MonitorOrder;

/**
 * 订单监控Service接口
 * 
 * @author hardy.cui
 */
public interface IMonitorOrderService {
	/**
	 * 根据条件查询订单状态
	 *
	 * @param tenantId 租户id
	 * @param senderCustomerId 寄件客户id
	 * @param orderStartTime 订单下单起始时间
	 * @param orderEndTime 订单下单结束时间
	 * @return 订单统计数据列表
	 */
	public List<MonitorOrder> findOrderCount(Integer tenantId, Integer senderCustomerId, Date orderStartTime, Date orderEndTime) throws SQLException;;
}
