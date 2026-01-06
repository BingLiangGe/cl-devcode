/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.contrast.service;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;
import com.chenlai.cloud.dms.monitor.contrast.entity.ArriveOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.ArriveOrderDetail;
import com.chenlai.cloud.dms.monitor.contrast.entity.DispatchOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.DispatchOrderDetail;
import com.chenlai.cloud.dms.monitor.contrast.entity.ReceiverOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.SenderOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.SenderOrderDetail;
import com.chenlai.cloud.dms.monitor.contrast.entity.SignOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.SignOrderDetail;

/**
 * 监控管理服务接口（包括收件、发件、到件、派件、签收监控）
 * 
 * @author infi.wang
 */
public interface IMonitorContrastService {
	/**
	 * 
	 * 收件监控统计数据
	 *
	 * @param tenantId 租户ID
	 * @param senderCustomerId 寄件客户
	 * @param customerCode 客户编号（扫描表中的客户）
	 * @param orderStartTime 订单开始时间（查询条件）
	 * @param orderEndTime 订单结束时间（查询条件）
	 * @param scanStartDate 扫描开始时间（查询条件）
	 * @param scanEndDate 扫描结束时间（查询条件）
	 * @return 收件监控统计数据
	 * @throws SQLException
	 */
	public List<ReceiverOrder> findReceiverCount(Integer tenantId, Integer senderCustomerId, String customerCode, Date orderStartTime, Date orderEndTime,
			Date scanStartDate, Date scanEndDate) throws SQLException;

	/**
	 * 
	 * 收件监控，查询没有在扫描表中存在的订单编号列表
	 *
	 * @param tenantId 租户ID
	 * @param senderCustomerId 寄件客户ID
	 * @param customerCode 寄件客户编号
	 * @param orderStartTime 订单开始时间（查询条件）
	 * @param orderEndTime 订单结束时间（查询条件）
	 * @param scanStartDate 扫描开始时间（查询条件）
	 * @param scanEndDate 扫描结束时间（查询条件）
	 * @author infi.wang 2015-08-26
	 * @return 订单编号列表
	 */
	public List<String> findOrderNosNotTransitBill(Integer tenantId, Integer senderCustomerId,String customerCode, Date orderStartTime, 
			Date orderEndTime,Date scanStartDate, Date scanEndDate);

	/**
	 * 
	 * 到件监控统计数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 登录网点
	 * @param receiverStartDate 收件扫描开始时间（查询条件）
	 * @param receiverEndDate 收件扫描结束时间（查询条件）
	 * @param arriveStartDate 到件扫描开始时间（查询条件）
	 * @param arriveEndDate 到件扫描结束时间（查询条件）
	 * @return 到件监控统计数据
	 * @throws SQLException
	 */
	public List<ArriveOrder> findArriveCount(Integer tenantId, String branchCode, Date receiverStartDate, Date receiverEndDate, Date arriveStartDate,
			Date arriveEndDate) throws SQLException;

	/**
	 * 
	 * 到件监控订单详情
	 *
	 * @param tenantId 租户ID
	 * @param simpleCriteria 查询条件数据
	 * @throws SQLException
	 */
	public List<ArriveOrderDetail> findArriveDetail(Integer tenantId, Map<String, Object> simpleCriteria) throws SQLException;

	/**
	 * 
	 * 派件监控统计数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 登录网点
	 * @param arriveStartDate 到件扫描开始时间（查询条件）
	 * @param arriveEndDate 到件扫描结束时间（查询条件）
	 * @param dispatchStartDate 派件扫描开始时间（查询条件）
	 * @param dispatchEndDate 派件扫描结束时间（查询条件）
	 * @return 派件监控统计数据
	 * @throws SQLException
	 */
	public List<DispatchOrder> findDispatchCount(Integer tenantId, String branchCode, Date arriveStartDate, Date arriveEndDate,
			Date dispatchStartDate, Date dispatchEndDate) throws SQLException;

	/**
	 * 
	 * 派件监控统计订单详情
	 *
	 * @param tenantId 租户ID
	 * @param simpleCriteria 查询条件数据
	 * @return 派件监控统计订单详情
	 * @throws SQLException
	 */
	public List<DispatchOrderDetail> findDispatchDetail(Integer tenantId, Map<String, Object> simpleCriteria) throws SQLException;

	/**
	 * 
	 * 发件监控统计数据
	 *
	 * @param tenantId 租户ID
	 * @param centerBranch 发件中心网点编号（查询条件）
	 * @param senderStartDate 发件扫描开始时间（查询条件）
	 * @param senderEndDate 发件扫描结束时间（查询条件）
	 * @param arriveBranch 到件网点网点编号（查询条件）
	 * @param arriveStartDate 到件扫描开始时间（查询条件）
	 * @param arriveEndDate 到件扫描结束时间（查询条件）
	 * @return 发件监控统计数据
	 * @throws SQLException
	 */
	public List<SenderOrder> findSenderCount(Integer tenantId, String centerBranch, Date senderStartDate, Date senderEndDate, String arriveBranch,
			Date arriveStartDate, Date arriveEndDate) throws SQLException;

	/**
	 * 
	 * 发件监控统计订单详情
	 *
	 * @param tenantId 租户ID
	 * @param simpleCriteria 查询条件数据
	 * @return 发件监控统计订单详情
	 * @throws SQLException
	 */
	public List<SenderOrderDetail> findSenderDetail(Integer tenantId, Map<String, Object> simpleCriteria) throws SQLException;

	/**
	 * 
	 * 签收监控-按扫描监控签收统计数据
	 *
	 * @param tenantId 租户id
	 * @param siteCode 扫描网点
	 * @param scanStartDate 扫描开始时间（查询条件）
	 * @param scanEndDate 扫描结束时间（查询条件）
	 * @author infi.wang 2015-08-27
	 * @return 返回签收监控的统计数据
	 */
	public List<SignOrder> findSignAndTransitCount(Integer tenantId, String siteCode, Date scanStartDate, Date scanEndDate);

	/**
	 * 
	 * 签收监控-按扫描监控签收明细数据
	 *
	 * @param tenantId 租户id
	 * @param siteCode 网点编号
	 * @param signStatus 签收状态
	 * @param scanStartDate 扫描开始时间（查询条件）
	 * @param scanEndDate 扫描结束时间（查询条件）
	 * @author infi.wang
	 * @return 返回签收监控明细数据
	 */
	public List<SignOrderDetail> findSignAndTransitDetail(Integer tenantId, String siteCode, String signStatus, Date scanStartDate, Date scanEndDate);

	/**
	 * 
	 * 签收监控--账单监控签收统计数据
	 *
	 * @param tenantId 租户id
	 * @param nextSiteCode 下一站网点编号
	 * @param createStartTime 账单开始时间（查询条件）
	 * @param createEndTime 账单结束时间（查询条件）
	 * @author infi.wang 2015-08-27
	 * @return 返回签收数据
	 */
	public List<SignOrder> findSignAndAccountCount(Integer tenantId, String nextSiteCode, Date createStartTime, Date createEndTime);
}
