/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.dms.order.entity.Order;

/**
 * 用于统计查询订单明细Service接口
 *
 * @author infi.wang
 */
public interface IOrderStatisticService {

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
	public List<HashMap<String, Object>> findOrderDetail(Integer tenantId, List<String> orderNos, Date startOrderTime, Date endOrderTime,
			Integer senderCustomerId, List<String> branchCodes);

	/**
	 * 查询网点货量订单明细接口
	 * 
	 * @param tenantId 租户编号
	 * @param orderStartTime 订单开始时间（查询条件）
	 * @param orderEndTime 订单结束时间（查询条件）
	 * @param receiverBranch 账单表的派件网点
	 * @param payMethod 支付方式
	 * @author infi.wang 2015-08-26
	 * @return 订单数据列表
	 */
	public List<Order> findBranchOrderDetailInfo(Integer tenantId, Date orderStartTime, Date orderEndTime, String receiverBranch, Integer payMethod);

	/**
	 * 
	 * 网点货款统计
	 *
	 * @param tenantId 租户ID
	 * @param orderStartTime 订单开始时间
	 * @param orderEndTime 订单结束时间
	 * @param dispatchBranch 派件网点集合
	 * @param payMethod 支付方式
	 * @author lance.lin 2015-10-14
	 * @return
	 */
	public List<Map<String, Object>> findOrderDetailByDispatchBranch(Integer tenantId, Date orderStartTime, Date orderEndTime,
			List<String> dispatchBranchs, Integer payMethod);
}
