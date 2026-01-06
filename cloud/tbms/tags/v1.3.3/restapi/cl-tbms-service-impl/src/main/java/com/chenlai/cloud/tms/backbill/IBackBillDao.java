/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.backbill;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 回单DAO
 *
 * @author wolf.lang
 */
public interface IBackBillDao extends ITbmsMarker {

	/**
	 * 查询扫描信息
	 *
	 * @param backBillNo 回单号
	 * @param tenantId 租户id
	 * @param receiverName 收件客户姓名
	 * @return
	 */
	List<IDynamicEntity> findScanInfo(@Param("backBillNo") String backBillNo, @Param("tenantId") Integer tenantId,
			@Param("receiverName") String receiverName, @Param("senderCustomer") String senderCustomer);

	/**
	 * 查询收件客户
	 *
	 * @param backBillNo 回单号
	 * @param tenantId 租户id
	 * @return
	 */
	String findReceiver(@Param("backBillNo") String backBillNo, @Param("tenantId") Integer tenantId);

	/**
	 * 查询寄件客户
	 *
	 * @param backBillNo 回单号
	 * @param tenantId 租户id
	 * @return
	 */
	String findSender(@Param("backBillNo") String backBillNo, @Param("tenantId") Integer tenantId);

	/**
	 * 保存
	 *
	 * @param list
	 */
	void saveScanInfo(List<IDynamicEntity> list);

	/**
	 * 查询总数
	 *
	 * @param params
	 * @return
	 */
	List<Map<String, String>> findBranchAndBackBillNoInfo(Map<String, Object> params);

	/**
	 * 查询扫描记录
	 *
	 * @param params
	 * @return
	 */
	List<Map<String, Object>> findScanCount(Map<String, Object> params);

	/**
	 * 回单信息查询
	 *
	 * @param waybill 对象参数的传入
	 * @return List<WayBill> 返回一个集合
	 */
	public List<IDynamicEntity> findBackBillbyNo(@Param("queryType") String queryType, @Param("allBillNos") List<String> allBillNos,
			@Param("tenantId") Integer tenantId, @Param("branchCodeList") List<String> branchCodeList);

	/**
	 * 回单信息查询（多条件）
	 *
	 * @param waybill 对象参数的传入
	 * @return List<WayBill> 返回一个集合
	 */
	public List<IDynamicEntity> findBackBill(Map<String, Object> params);

	/**
	 * 查询中转网点的回单信息
	 *
	 * @param params
	 * @return
	 */
	List<Map<String, String>> findMidBranchAndBackBillNoInfo(Map<String, Object> params);

	/**
	 * 查询中转网点扫描信息
	 *
	 * @param params
	 * @return
	 */
	List<Map<String, Object>> findMidScanInfo(Map<String, Object> params);

	List<String> validateBackBillNo(@Param("backBillNos") List<String> backBillNos, @Param("tenantId") Integer tenantId,
			@Param("scanType") String scanType);

	/**
	 * 查询branchCode
	 *
	 * @param params tenantId branchCode
	 * @return
	 */
	List<String> findbranchCode(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 * 查询中转网点的应到总数
	 *
	 * @param params
	 * @return
	 */
	List<String> findMidBranchTotal(Map<String, Object> params);

	/**
	 * 查询中转网点的已到未发总数
	 *
	 * @param params
	 * @return
	 */
	List<String> findMidBranchArrival(Map<String, Object> params);

	/**
	 * 查询中转网点的已发总数
	 *
	 * @param params
	 * @return
	 */
	List<String> findMidBranchSender(Map<String, Object> params);

	/**
	 * 查询中转网点总数的详情
	 *
	 * @param simpleCriteria
	 * @return
	 */
	List<IDynamicEntity> findMidBranchTotalDetail(Map<String, Object> simpleCriteria);

	/**
	 * 查询中转网点已到未发的详情
	 *
	 * @param simpleCriteria
	 * @return
	 */
	List<IDynamicEntity> findMidBranchArrivalDetail(Map<String, Object> simpleCriteria);

	/**
	 * 查询中转网点未到的详情
	 *
	 * @param simpleCriteria
	 * @return
	 */
	List<IDynamicEntity> findMidBranchNotArrivalDetail(Map<String, Object> simpleCriteria);

	/**
	 * 查询中转网点已发的详情
	 *
	 * @param simpleCriteria
	 * @return
	 */
	List<IDynamicEntity> findMidBranchSenderDetail(Map<String, Object> simpleCriteria);

	/**
	 * 查询寄件网点总数
	 *
	 * @param params
	 * @return
	 */
	List<String> findSenderTotalCount(Map<String, Object> params);

	/**
	 * 查询寄件网点已到未返总数
	 *
	 * @param params
	 * @return
	 */
	List<String> findSenderArrialCount(Map<String, Object> params);

	/**
	 * 查询寄件网点已返总数
	 *
	 * @param params
	 * @return
	 */
	List<String> findSenderBackCount(Map<String, Object> params);

	/**
	 * 查询派件网点总数
	 *
	 * @param params
	 * @return
	 */
	List<String> findReceiverTotalCount(Map<String, Object> params);

	/**
	 * 查询派件网点已收总数
	 *
	 * @param params
	 * @return
	 */
	List<String> findReceiverPickUpCount(Map<String, Object> params);

	/**
	 * 查询派件网点已发总数
	 *
	 * @param params
	 * @return
	 */
	List<String> findReceiverSenderCount(Map<String, Object> params);

	/**
	 * 查询寄件网点总数详情
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findSenderTotalDetail(Map<String, Object> simpleCriteria);

	/**
	 * 查询寄件网点已到详情
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findSenderArrialDetail(Map<String, Object> simpleCriteria);

	/**
	 * 查询寄件网点未到详情
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findSenderNotArrialDetail(Map<String, Object> simpleCriteria);

	/**
	 * 查询寄件网点已返详情
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findSenderBackDetail(Map<String, Object> simpleCriteria);

	/**
	 * 查询派件网点总数详情
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findReceiverTotalDetail(Map<String, Object> simpleCriteria);

	/**
	 * 查询派件网点收件详情
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findReceiverPickUpDetail(Map<String, Object> simpleCriteria);

	/**
	 * 查询派件网点未收详情
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findReceiverNotPickUpDetail(Map<String, Object> simpleCriteria);

	/**
	 * 查询派件网点已发详情
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findReceiverSenderDetail(Map<String, Object> simpleCriteria);

}