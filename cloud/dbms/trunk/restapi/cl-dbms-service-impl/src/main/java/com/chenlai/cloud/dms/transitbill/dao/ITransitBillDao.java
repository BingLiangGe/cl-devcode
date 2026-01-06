/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.transitbill.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.expresstrack.entity.OrderState;
import com.chenlai.cloud.dms.transitbill.entity.TransitBill;

/**
 * 扫描件Dao
 *
 * @author lance.lin
 */
public interface ITransitBillDao extends IDbmsMarker {

	/**
	 * 查找扫描记录
	 *
	 * @param bill 实体类
	 * @return List<TransitBill>
	 */
	public List<TransitBill> findBillScan(TransitBill bill);

	/**
	 *
	 * 保存扫描数据
	 *
	 * @param transitBills
	 */
	public void insertTransitBills(TransitBill transitBills);

	/**
	 * 
	 * 批量插入扫描数据
	 *
	 * @param map
	 */
	public void insertTransitBillForList(Map<String, List<TransitBill>> map);

	/**
	 * 
	 * 收件监控，查看扫描件明细infi.wang2015-08-25
	 * 
	 * @param tenantId 租户ID
	 * @param customerCode 客户编号
	 * @param scanStartDate 扫描开始时间（查询条件）
	 * @param scanEndDate 扫描结束时间（查询条件 ）
	 * @author infi.wang
	 *
	 * @return 扫描数据
	 */
	public List<TransitBill> findTransitBillDetail(@Param("tenantId") Integer tenantId, @Param("customerCode") String customerCode,
			@Param("scanStartDate") Date scanStartDate, @Param("scanEndDate") Date scanEndDate);

	/**
	 * 
	 * 收件监控，查看扫描件明细，只存在于扫描表，没有订单与其对应infi.wang2015-08-25
	 * 
	 * @param tenantId 租户ID
	 * @param senderCustomerId 寄件客户id
	 * @param customerCode 客户编号
	 * @param scanStartDate 扫描开始时间（查询条件）
	 * @param scanEndDate 扫描结束时间（查询条件 ）
	 * @param orderStartTime 订单开始时间（查询条件）
	 * @param orderEndTime 订单结束时间（查询条件）
	 * @author infi.wang 2015-09-28
	 * @return 扫描数据
	 */
	public List<TransitBill> findOnlyTransitBillDetail(@Param("tenantId") Integer tenantId, @Param("senderCustomerId") Integer senderCustomerId,
			@Param("customerCode") String customerCode, @Param("scanStartDate") Date scanStartDate, @Param("scanEndDate") Date scanEndDate,
			@Param("orderStartTime") Date orderStartTime, @Param("orderEndTime") Date orderEndTime);

	/**
	 * 根据订单号查询订单状态信息 nice 2015-11-16
	 * 
	 * @param tenantId 租户id
	 * @param orderNos 订单编号集合
	 */
	public List<OrderState> findStateScanTrBillByOrderNos(@Param("tenantId") Integer tenantId, @Param("orderNos") List<String> orderNos);
}
