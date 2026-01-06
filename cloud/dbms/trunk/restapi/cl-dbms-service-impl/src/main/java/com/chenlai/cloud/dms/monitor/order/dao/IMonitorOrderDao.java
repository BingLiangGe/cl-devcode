/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.order.dao;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.monitor.order.entity.MonitorOrder;

/**
 * 订单监控Dao
 * 
 * @author hardy.cui
 */
public interface IMonitorOrderDao extends IDbmsMarker {
	/**
	 * 
	 * 根据条件订单监控查询
	 *
	 * @param tenantId 租户id
	 * @param senderCustomerId 寄件客户id
	 * @param orderStartTime 订单下单起始时间
	 * @param orderEndTime 订单下单结束时间
	 * @return
	 */
	public List<MonitorOrder> findOrderCount(@Param("tenantId") Integer tenantId, @Param("senderCustomerId") Integer senderCustomerId,
			@Param("orderStartTime") Date orderStartTime, @Param("orderEndTime") Date orderEndTime) throws SQLException;;
}
