/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monthlybillmanage;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 月结单管理DAO
 *
 * @author Summer.Wu
 */
public interface IMonthlyBillDao extends ITbmsMarker {

	/**
	 * 根据客户名称查询月结单
	 *
	 * @param tenantId - 租户ID
	 * @param customerName - 客户名称
	 * @return List<MonthlyBill> 月结单List
	 */
	public List<MonthlyBill> findEntityByCustomerName(@Param("tenantId") Integer tenantId, @Param("customerName") String customerName);

	/**
	 * 新增月结单
	 *
	 * @param monthlyBill - 月结单对象
	 */
	public void insert(MonthlyBill monthlyBill);

	/**
	 * 修改月结单
	 *
	 * @param monthlyBill - 月结单对象
	 */
	public void update(MonthlyBill monthlyBill);

	/**
	 * 查询月结单-月结单修改查询
	 *
	 * @param monthlyBill -月结单对象
	 * @return List<MonthlyBill>
	 */
	public List<MonthlyBill> findMonthlyBill(MonthlyBill monthlyBill);

	/**
	 * 根据月结单号删除月结单
	 *
	 * @param monthlyBillNo -月结单号
	 */
	public void delete(@Param("tenantId") Integer tenantId, @Param("monthlyBillNo") String monthlyBillNo);

	/**
	 * 查询月结单-月结单核销查询
	 *
	 * @param monthlyBill -月结单对象
	 * @return List<MonthlyBill>
	 */
	public List<MonthlyBill> findVerifyCancelMonthlyBill(MonthlyBill monthlyBill);

	/**
	 * 通过月结单号和ID查询中心收款信息
	 *
	 * @param tenantId -租户ID
	 * @param monthlyBillNo -月结单号
	 * @param monthlyBillId -月结单ID
	 * @return List<DynamicEntity>
	 */
	public List<DynamicEntity> findCollectorOrderByMonthlyBillNo(@Param("tenantId") Integer tenantId, @Param("monthlyBillNo") String monthlyBillNo,
			@Param("monthlyBillId") Integer monthlyBillId);

	/**
	 * 月结现金收入确认查询
	 *
	 * @param params -参数
	 * @return List<DynamicEntity>
	 */
	public List<IDynamicEntity> findMonthlyBillCash(Map<String, Object> params);

	/**
	 * 查询还未产生月结单的月结运单
	 *
	 * @param wayBill -运单
	 * @return List<WayBill>
	 */
	public List<WayBill> findWaybills(WayBill wayBill);

	/**
	 * 修改月结金额
	 *
	 * @param monthlyBill -月结单对象
	 */
	public void updateMonthlyAmount(MonthlyBill monthlyBill);

	/**
	 * 修改未核销月结单金额
	 *
	 * @param monthlyBill -月结单对象
	 */
	public void calculateUnVerifyPaidAmount(MonthlyBill monthlyBill);

	/**
	 * 修改月结单的实收金额
	 *
	 * @param tenantId -租户ID
	 * @param monthlyBillNo -月结单号
	 * @param paidAmount -实收金额
	 */
	public void updatePaidAmount(@Param("tenantId") Integer tenantId, @Param("monthlyBillId") Integer monthlyBillId,
			@Param("paidAmount") Double paidAmount);

	/**
	 * 获取月单信息
	 *
	 * @param monthlyBill -月结单对象
	 * @return
	 */
	public MonthlyBill findMonthlyBillInfo(MonthlyBill monthlyBill);
}
