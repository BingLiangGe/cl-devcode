/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.backbill;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;

/**
 * 回单管理接口
 *
 * @author wolf.lang vincent.deng
 */
public interface IBackBillService {

	/**
	 * 获得扫描的信息
	 *
	 * @param backBillNo 回单号
	 * @param scanType
	 * @param preornextbranch
	 */
	List<IDynamicEntity> findScanInfo(String backBillNo, UserSession user, String scanType, String receiverName, String senderCustomer,
			String preOrNextBranch);

	/**
	 * 查询扫描记录
	 *
	 * @param backBillNo - 回单号
	 * @param tenantId - 租户ID
	 * @param receiverName - 收件客户
	 * @param senderCustomer - 寄件客户
	 * @return
	 */
	List<IDynamicEntity> findScanInfo(String backBillNo, Integer tenantId, String receiverName, String senderCustomer);

	/**
	 *
	 * 查询收件客户
	 *
	 * @param backBillNo 回单号
	 * @param tenantId 租户id
	 * @return
	 */
	String findReceiver(String backBillNo, Integer tenantId);

	/**
	 *
	 * 查询寄件客户
	 *
	 * @param backBillNo 回单号
	 * @param tenantId 租户id
	 * @return
	 */
	String findSender(String backBillNo, Integer tenantId);

	/**
	 * 保存
	 *
	 * @param paramEntity
	 * @param user
	 * @return
	 */
	boolean saveScanInfo(DynamicExchangeEntity paramEntity, UserSession user);

	/**
	 * 查询监控信息
	 *
	 * @param tenantId 租户id
	 * @param startSenderTime 寄件时间start
	 * @param endSenderTime 寄件时间end
	 * @param branchCode 网点编号
	 * @return
	 */
	List<IDynamicEntity> findMonitorInfo(Integer tenantId, Date startSenderTime, Date endSenderTime, List<String> branchCode);

	/**
	 * 回单信息查询
	 *
	 * @param params 多条件
	 * @return DynamicExchangeEntity 动态实体类
	 */
	public List<IDynamicEntity> findBackBill(int tenantId, List<String> branchCodes, Map<String, Object> params);

	/**
	 * 回单信息查询
	 *
	 * @param paramWaybillNo，paramBackBillNo 回单号和运单号
	 * @return DynamicExchangeEntity 动态实体类
	 */
	public List<IDynamicEntity> findBackBillbyNo(String queryType, List<String> allBillNos, Integer tenantId, List<String> branchCodes);

	/**
	 * 查询中转网点统计信息
	 *
	 * @param tenantId 租户id
	 * @param startSenderTime 寄件开始时间
	 * @param endSenderTime 寄件结束时间
	 * @param branchCode 网点号
	 * @return
	 */
	List<IDynamicEntity> findMidMonitorInfo(Integer tenantId, Date startSenderTime, Date endSenderTime, List<String> branchCode);

	List<String> validateBackBillNo(List<? extends IDynamicEntity> main, Integer tenantId, String scanType);

	List<IDynamicEntity> findMidBranchBackBill(Integer tenantId, Map<String, Object> simpleCriteria);

	List<String> validateBackBillNo(String backBillNo, Integer tenantId, String scanType);
}
