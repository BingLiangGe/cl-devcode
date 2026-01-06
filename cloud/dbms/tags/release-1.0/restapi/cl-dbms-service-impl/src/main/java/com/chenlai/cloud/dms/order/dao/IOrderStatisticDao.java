/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.dao;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.order.entity.Order;

/**
 * 用于统计查询的订单明细Dao层
 *
 * @auther infi.wang
 */
public interface IOrderStatisticDao extends IDbmsMarker {

	/**
	 * 
	 * 查询订单明细公共接口
	 *
	 * @param tenantId 租户编号
	 * @param orderNos 指定的订单编号列表
	 * @param startOrderTime 订单开始时间（查询条件）
	 * @param endOrderTime 订单结束时间（查询条件）
	 * @param senderCustomerId 寄件客户
	 * @param branchCodes 本网点及其子网点
	 * @author infi.wang 2015-09-08
	 * @return 订单数据列表
	 */
	public List<HashMap<String, Object>> findOrderDetail(@Param("tenantId") Integer tenantId, @Param("orderNos") List<String> orderNos,
			@Param("startOrderTime") Date startOrderTime, @Param("endOrderTime") Date endOrderTime,
			@Param("senderCustomerId") Integer senderCustomerId, @Param("branchCodes") List<String> branchCodes);

	/**
	 * 
	 * 查询网点货量统计订单明细公共接口
	 *
	 * @param tenantId 租户编号
	 * @param orderStartTime 订单开始时间（查询条件）
	 * @param orderEndTime 订单结束时间（查询条件）
	 * @param receiverBranch 账单表的派件网点
	 * @author abin.ge 2015-08-26
	 * @return 订单数据列表
	 */
	public List<Order> findBranchOrderDetailInfo(@Param("tenantId") Integer tenantId, @Param("orderStartTime") Date orderStartTime,
			@Param("orderEndTime") Date orderEndTime, @Param("receiverBranch") String receiverBranch, @Param("payMethod") Integer payMethod);

	/**
	 * 
	 * 网点货款统计
	 *
	 * @param tenantId 租户ID
	 * @param orderStartTime 订单开始时间
	 * @param orderEndTime 订单结束时间
	 * @param dispatchBranch 派件网点
	 * @param payMethod 支付方式
	 * @author lance.lin 2015-10-14
	 * @return
	 */
	public List<Map<String, Object>> findOrderDetailByDispatchBranch(@Param("tenantId") Integer tenantId,
			@Param("orderStartTime") Date orderStartTime, @Param("orderEndTime") Date orderEndTime,
			@Param("dispatchBranchs") List<String> dispatchBranchs, @Param("payMethod") Integer payMethod);
}
