/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.contrast.dao;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.chenlai.cloud.dms.IDbmsMarker;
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
 * 监控管理Dao层（包括收件、发件、到件、派件、签收监控）
 * 
 * @author infi.wang
 */
public interface IMonitorContrastDao extends IDbmsMarker {

	/**
	 * 收件监控订单明细
	 * @param tenantId 租户ID
	 * @param senderCustomerId 收件客户
	 * @param orderStartTime 订单开始时间（查询条件）
	 * @param orderEndTime 订单结束时间（查询条件）
	 * @return
	 */
	public List<ReceiverOrder> findReceiverOrder(@Param("tenantId") Integer tenantId, @Param("senderCustomerId") Integer senderCustomerId,
			@Param("orderStartTime") Date orderStartTime, @Param("orderEndTime") Date orderEndTime);
	
	/**
	 * 收件监控扫描明细
	 * @param tenantId 租户ID
	 * @param customerCode 客户编号
	 * @param scanStartDate 扫描开始时间
	 * @param scanEndDate 扫描结束时间
	 * @return
	 */
	public List<ReceiverOrder> findReceiverScan(@Param("tenantId") Integer tenantId, @Param("customerCode") String customerCode,
			@Param("scanStartDate") Date scanStartDate,@Param("scanEndDate") Date scanEndDate);

	/**
	 * 
	 * 收件监控，查询没有在扫描表中存在的订单编号列表
	 *
	 * @param tenantId 租户ID
	 * @param senderCustomerId 寄件客户ID
	 * @param customerCode 寄件客户编号
	 * @param orderStartTime 订单开始时间（查询条件）
	 * @param orderEndTime 订单结束时间（查询条件）
	 * @param scanStartDate 签收开始时间（查询条件）
	 * @param scanEndDate 签收结束时间（查询条件）
	 * @author infi.wang 2015-08-26
	 * @return 订单编号列表
	 */
	public List<String> findOrderNosNotTransitBill(@Param("tenantId") Integer tenantId, @Param("senderCustomerId") Integer senderCustomerId,
			@Param("customerCode") String customerCode, @Param("orderStartTime") Date orderStartTime, @Param("orderEndTime") Date orderEndTime,
			@Param("scanStartDate") Date scanStartDate,@Param("scanEndDate") Date scanEndDate);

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
	public List<ArriveOrder> findArriveCount(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("receiverStartDate") Date receiverStartDate, @Param("receiverEndDate") Date receiverEndDate,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate) throws SQLException;

	/**
	 * 
	 * 到件监控统计收件订单详情
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 登录网点
	 * @param receiverStartDate 收件扫描开始时间（查询条件）
	 * @param receiverEndDate 收件扫描结束时间（查询条件）
	 * @param arriveStartDate 到件扫描开始时间（查询条件）
	 * @param arriveEndDate 到件扫描结束时间（查询条件）
	 * @return 到件监控统计收件扫描明细
	 * @throws SQLException
	 */
	public List<ArriveOrderDetail> findArriveDetailOfReceiver(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("receiverStartDate") Date receiverStartDate, @Param("receiverEndDate") Date receiverEndDate,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate) throws SQLException;

	/**
	 * 
	 * 到件监控统计到件订单详情
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 登录网点
	 * @param receiverStartDate 收件扫描开始时间（查询条件）
	 * @param receiverEndDate 收件扫描结束时间（查询条件）
	 * @param arriveStartDate 到件扫描开始时间（查询条件）
	 * @param arriveEndDate 到件扫描结束时间（查询条件）
	 * @return 到件监控统计到件扫描明细
	 * @throws SQLException
	 */
	public List<ArriveOrderDetail> findArriveDetailOfArrive(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("receiverStartDate") Date receiverStartDate, @Param("receiverEndDate") Date receiverEndDate,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate) throws SQLException;

	/**
	 * 
	 * 到件监控统计有收未到订单详情
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 登录网点
	 * @param receiverStartDate 收件扫描开始时间（查询条件）
	 * @param receiverEndDate 收件扫描结束时间（查询条件）
	 * @param arriveStartDate 到件扫描开始时间（查询条件）
	 * @param arriveEndDate 到件扫描结束时间（查询条件）
	 * @return 到件监控统计有收未到扫描明细
	 * @throws SQLException
	 */
	public List<ArriveOrderDetail> findArriveDetailOfOnlyReceiver(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("receiverStartDate") Date receiverStartDate, @Param("receiverEndDate") Date receiverEndDate,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate) throws SQLException;

	/**
	 * 
	 * 到件监控统计有到未收订单详情
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 登录网点
	 * @param receiverStartDate 收件扫描开始时间（查询条件）
	 * @param receiverEndDate 收件扫描结束时间（查询条件）
	 * @param arriveStartDate 到件扫描开始时间（查询条件）
	 * @param arriveEndDate 到件扫描结束时间（查询条件）
	 * @return 到件监控统计有到未收扫描明细
	 * @throws SQLException
	 */
	public List<ArriveOrderDetail> findArriveDetailOfOnlyArrive(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("receiverStartDate") Date receiverStartDate, @Param("receiverEndDate") Date receiverEndDate,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate) throws SQLException;

	/**
	 * 
	 * 派件监控统计数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 登录网点
	 * @param receiverStartDate 到件扫描开始时间（查询条件）
	 * @param receiverEndDate 到件扫描结束时间（查询条件）
	 * @param arriveStartDate 派件扫描开始时间（查询条件）
	 * @param arriveEndDate 派件扫描结束时间（查询条件）
	 * @return 派件监控统计数据
	 * @throws SQLException
	 */
	public List<DispatchOrder> findDispatchCount(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate,
			@Param("dispatchStartDate") Date dispatchStartDate, @Param("dispatchEndDate") Date dispatchEndDate) throws SQLException;

	/**
	 * 
	 * 派件监控统计到件订单详情
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 登录网点
	 * @param receiverStartDate 到件扫描开始时间（查询条件）
	 * @param receiverEndDate 到件扫描结束时间（查询条件）
	 * @param arriveStartDate 派件扫描开始时间（查询条件）
	 * @param arriveEndDate 派件扫描结束时间（查询条件）
	 * @return 派件监控统计到件订单详情
	 * @throws SQLException
	 */
	public List<DispatchOrderDetail> findDispatchDetailOfArrive(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate,
			@Param("dispatchStartDate") Date dispatchStartDate, @Param("dispatchEndDate") Date dispatchEndDate) throws SQLException;

	/**
	 * 
	 * 派件监控统计派件订单详情
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 登录网点
	 * @param receiverStartDate 到件扫描开始时间（查询条件）
	 * @param receiverEndDate 到件扫描结束时间（查询条件）
	 * @param arriveStartDate 派件扫描开始时间（查询条件）
	 * @param arriveEndDate 派件扫描结束时间（查询条件）
	 * @return 派件监控统计派件订单详情
	 * @throws SQLException
	 */
	public List<DispatchOrderDetail> findDispatchDetailOfDispatch(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate,
			@Param("dispatchStartDate") Date dispatchStartDate, @Param("dispatchEndDate") Date dispatchEndDate) throws SQLException;

	/**
	 * 
	 * 派件监控统计有到未派订单详情
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 登录网点
	 * @param receiverStartDate 到件扫描开始时间（查询条件）
	 * @param receiverEndDate 到件扫描结束时间（查询条件）
	 * @param arriveStartDate 派件扫描开始时间（查询条件）
	 * @param arriveEndDate 派件扫描结束时间（查询条件）
	 * @return 派件监控统计有到未派订单详情
	 * @throws SQLException
	 */
	public List<DispatchOrderDetail> findDispatchDetailOfOnlyArrive(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate,
			@Param("dispatchStartDate") Date dispatchStartDate, @Param("dispatchEndDate") Date dispatchEndDate) throws SQLException;

	/**
	 * 
	 * 派件监控统计有派未到订单详情
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 登录网点
	 * @param receiverStartDate 到件扫描开始时间（查询条件）
	 * @param receiverEndDate 到件扫描结束时间（查询条件）
	 * @param arriveStartDate 派件扫描开始时间（查询条件）
	 * @param arriveEndDate 派件扫描结束时间（查询条件）
	 * @return 派件监控统计有派未到订单详情
	 * @throws SQLException
	 */
	public List<DispatchOrderDetail> findDispatchDetailOfOnlyDispatch(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate,
			@Param("dispatchStartDate") Date dispatchStartDate, @Param("dispatchEndDate") Date dispatchEndDate) throws SQLException;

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
	public List<SenderOrder> findSenderCount(@Param("tenantId") Integer tenantId, @Param("centerBranch") String centerBranch,
			@Param("senderStartDate") Date senderStartDate, @Param("senderEndDate") Date senderEndDate, @Param("arriveBranch") String arriveBranch,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate) throws SQLException;

	/**
	 * 
	 * 发件监控中心发件数订单详情
	 *
	 * @param tenantId 租户ID
	 * @param centerBranch 发件中心网点编号（查询条件）
	 * @param senderStartDate 发件扫描开始时间（查询条件）
	 * @param senderEndDate 发件扫描结束时间（查询条件）
	 * @param arriveBranch 到件网点网点编号（查询条件）
	 * @param arriveStartDate 到件扫描开始时间（查询条件）
	 * @param arriveEndDate 到件扫描结束时间（查询条件）
	 * @return 发件监控中心发件数订单详情
	 * @throws SQLException
	 */
	public List<SenderOrderDetail> findSenderDetailOfSender(@Param("tenantId") Integer tenantId, @Param("centerBranch") String centerBranch,
			@Param("senderStartDate") Date senderStartDate, @Param("senderEndDate") Date senderEndDate, @Param("arriveBranch") String arriveBranch,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate) throws SQLException;

	/**
	 * 
	 * 发件监控网点到件数订单详情
	 *
	 * @param tenantId 租户ID
	 * @param centerBranch 发件中心网点编号（查询条件）
	 * @param senderStartDate 发件扫描开始时间（查询条件）
	 * @param senderEndDate 发件扫描结束时间（查询条件）
	 * @param arriveBranch 到件网点网点编号（查询条件）
	 * @param arriveStartDate 到件扫描开始时间（查询条件）
	 * @param arriveEndDate 到件扫描结束时间（查询条件）
	 * @return 发件监控网点到件数订单详情
	 * @throws SQLException
	 */
	public List<SenderOrderDetail> findSenderDetailOfArrive(@Param("tenantId") Integer tenantId, @Param("centerBranch") String centerBranch,
			@Param("senderStartDate") Date senderStartDate, @Param("senderEndDate") Date senderEndDate, @Param("arriveBranch") String arriveBranch,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate) throws SQLException;

	/**
	 * 
	 * 发件监控有发未到数订单详情
	 *
	 * @param tenantId 租户ID
	 * @param centerBranch 发件中心网点编号（查询条件）
	 * @param senderStartDate 发件扫描开始时间（查询条件）
	 * @param senderEndDate 发件扫描结束时间（查询条件）
	 * @param arriveBranch 到件网点网点编号（查询条件）
	 * @param arriveStartDate 到件扫描开始时间（查询条件）
	 * @param arriveEndDate 到件扫描结束时间（查询条件）
	 * @return 发件监控有发未到数订单详情
	 * @throws SQLException
	 */
	public List<SenderOrderDetail> findSenderDetailOfOnlySender(@Param("tenantId") Integer tenantId, @Param("centerBranch") String centerBranch,
			@Param("senderStartDate") Date senderStartDate, @Param("senderEndDate") Date senderEndDate, @Param("arriveBranch") String arriveBranch,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate) throws SQLException;

	/**
	 * 
	 * 发件监控有到未发数订单详情
	 *
	 * @param tenantId 租户ID
	 * @param centerBranch 发件中心网点编号（查询条件）
	 * @param senderStartDate 发件扫描开始时间（查询条件）
	 * @param senderEndDate 发件扫描结束时间（查询条件）
	 * @param arriveBranch 到件网点网点编号（查询条件）
	 * @param arriveStartDate 到件扫描开始时间（查询条件）
	 * @param arriveEndDate 到件扫描结束时间（查询条件）
	 * @return 发件监控有到未发数订单详情
	 * @throws SQLException
	 */
	public List<SenderOrderDetail> findSenderDetailOfOnlyArrive(@Param("tenantId") Integer tenantId, @Param("centerBranch") String centerBranch,
			@Param("senderStartDate") Date senderStartDate, @Param("senderEndDate") Date senderEndDate, @Param("arriveBranch") String arriveBranch,
			@Param("arriveStartDate") Date arriveStartDate, @Param("arriveEndDate") Date arriveEndDate) throws SQLException;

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
	public List<SignOrder> findSignAndTransitCount(@Param("tenantId") Integer tenantId, @Param("siteCode") String siteCode,
			@Param("scanStartDate") Date scanStartDate, @Param("scanEndDate") Date scanEndDate);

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
	public List<SignOrderDetail> findSignAndTransitDetail(@Param("tenantId") Integer tenantId, @Param("siteCode") String siteCode,
			@Param("signStatus") String signStatus, @Param("scanStartDate") Date scanStartDate, @Param("scanEndDate") Date scanEndDate);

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
	public List<SignOrder> findSignAndAccountCount(@Param("tenantId") Integer tenantId, @Param("nextSiteCode") String nextSiteCode,
			@Param("createStartTime") Date createStartTime, @Param("createEndTime") Date createEndTime);
}
