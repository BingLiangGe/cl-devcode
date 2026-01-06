/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.dms.accountsheet.dao;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheet;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheetDetail;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheetObj;
import com.chenlai.cloud.dms.accountsheet.entity.BranchShipmentsStatics;
import com.chenlai.cloud.dms.signbill.entity.SignBill;

/**
 * 对账单DAO
 *
 * @author jerry.chen
 */
public interface IAccountSheetDao extends IDbmsMarker {

	/**
	 * 保存对账单
	 *
	 * @param accountSheet - 对账单实体
	 */
	public void add(AccountSheet accountSheet);

	/**
	 * 修改对账单
	 *
	 * @param accountSheet - 对账单实体
	 */
	public void update(AccountSheet accountSheet);

	/**
	 * 删除对账单
	 *
	 * @param tenantId - 租户ID
	 * @param sheetId - 对账单唯一主键
	 */
	public void delete(@Param("tenantId") Integer tenantId, @Param("sheetId") Integer sheetId);

	/**
	 * 查找对账单
	 *
	 * @param accountSheet - 对账单实体（查询条件）
	 * @return List<AccountSheet>
	 */
	public List<AccountSheet> find(AccountSheet accountSheet);

	/**
	 * 网点货量统计查询
	 *
	 * @param branchShipmentsStatics 网点货量统计对象
	 * @return
	 */
	public List<BranchShipmentsStatics> findBranchShipmentsStatics(BranchShipmentsStatics branchShipmentsStatics);

	/**
	 * 
	 * 查询对账单明细数据
	 *
	 * @param tenantId 租户id
	 * @param branchCode 下一站(网点编号)
	 * @param createStartTime 账单开始时间（查询条件）
	 * @param createEndTime 账单结束时间（查询条件）
	 * @param statustr 对账单状态，已签收或未签收
	 * @return 账单明细数据
	 */
	public List<AccountSheetDetail> findAccountSheetDetail(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("createStartTime") Date createStartTime, @Param("createEndTime") Date createEndTime, @Param("statustr") String statustr);

	/**
	 * 
	 * 修改签收人信息
	 *
	 * @param tenantId 租户id
	 * @param orderNo 订单编号
	 * @param signState 签收状态
	 * @param signBranch 签收网点
	 * @param signDate 签收时间
	 * @author infi.wang 2015-09-15
	 */
	public void updateSign(@Param("tenantId") Integer tenantId, @Param("orderNo") String orderNo, @Param("signState") Integer signState,
			@Param("signBranch") String signBranch, @Param("signDate") Date signDate);

	/**
	 * 
	 * 根据订单号查询账单表
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 订单编号
	 * @param waybillNo 运单编号
	 * @param isEBMS 是否EBMS
	 * @param center 所属网点中心（所属财务中心）
	 * @return
	 */
	public AccountSheet findAccountSheetByOrderNo(@Param("tenantId") Integer tenantId, @Param("orderNo") String orderNo,
			@Param("waybillNo") String waybillNo, @Param("center") String center, @Param("isEBMS") boolean isEBMS);

	/**
	 * 网点货款统计查询 按网点
	 *
	 * @param branchPaymentStatistics 网点货款统计对象
	 * @return List<BranchPaymentStatistics>
	 */
	public List<BranchShipmentsStatics> findBranchShipmentsStaticsByBranch(BranchShipmentsStatics branchShipmentsStatics);

	/**
	 * 网点货款统计查询 按日期
	 *
	 * @param branchPaymentStatistics 网点货款统计对象
	 * @return List<BranchPaymentStatistics>
	 */
	public List<BranchShipmentsStatics> findBranchShipmentsStaticsByDate(BranchShipmentsStatics branchShipmentsStatics);

	/**
	 * 
	 * 批量修改签收人信息
	 *
	 * @param tenantId 租户id
	 * @param signState 签收状态
	 * @param signBranch 签收网点
	 * @param signBillList 签收实体集合
	 * @author infi.wang 2015-09-22
	 */
	public void batchUpdateSign(@Param("tenantId") Integer tenantId, @Param("signState") Integer signState, @Param("signBranch") String signBranch,
			@Param("signBillList") List<SignBill> signBillList);

	/**
	 * 
	 * 账单报表网点查询寄件
	 *
	 * @param tenantId 租户id
	 */
	public List<AccountSheetObj> accountSheetStatisticsBranchJQuery(AccountSheetObj accountSheetObj);

	/**
	 * 
	 * 账单报表网点查询派件
	 *
	 * @param tenantId 租户id
	 */
	public List<AccountSheetObj> accountSheetStatisticsBranchPQuery(AccountSheetObj accountSheetObj);

	/**
	 * 
	 * 账单报表时间查询寄件
	 *
	 * @param tenantId 租户id
	 */
	public List<AccountSheetObj> accountSheetStatisticsTimeJQuery(AccountSheetObj accountSheetObj);

	/**
	 * 
	 * 账单报表时间查询派件
	 *
	 * @param tenantId 租户id
	 */
	public List<AccountSheetObj> accountSheetStatisticsTimePQuery(AccountSheetObj accountSheetObj);

	/**
	 * 
	 * 账单报表详细
	 *
	 * @param tenantId 租户id
	 */
	public List<AccountSheet> findDetailSheet(AccountSheet accountSheet);

}