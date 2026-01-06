/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monthlybillmanage;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 月结单管理接口
 *
 * @author Summer.Wu
 */
public interface IMonthlyBillManageService {

	/**
	 * 查找未月结的运单
	 *
	 * @param wayBill -运单对象
	 * @param StaticExchangeEntity<WayBill>
	 * @return
	 */
	public List<WayBill> findWayBills(WayBill wayBill, StaticExchangeEntity<WayBill> condition);

	/**
	 * 保存月结单和月结单明细
	 *
	 * @param tenantId -租户ID
	 * @param branchCode -网点编号
	 * @param innerCode -内部编码
	 * @param userId -用户ID
	 * @param condition - 运单信息集合
	 */
	public Map<String, Object> save(Integer tenantId, String branchCode, String innerCode, Integer userId, StaticExchangeEntity<WayBill> condition);

	/**
	 * 查询月结单 -月结单修改
	 *
	 * @param tenantId -租户ID
	 * @param branchCode -网点编号
	 * @param condition -静态实体对象
	 * @return
	 */
	public List<MonthlyBill> findMonthlyBillForUpdate(Integer tenantId, String branchCode, StaticExchangeEntity<MonthlyBill> condition);

	/**
	 * 查询月结单对应的运单
	 *
	 * @param wayBill -运单对象
	 * @return
	 */
	public List<WayBill> findMonthlyBillWayBills(WayBill wayBill);

	/**
	 * 修改月结单和月结单明细
	 *
	 * @param tenantId -租户ID
	 * @param branchCode -网点编号
	 * @param monthlyBillNo -月结单号
	 * @param condition -静态实体对象
	 * @return
	 */
	public Map<String, Object> updateMonthlyBill(Integer tenantId, String branchCode, String monthlyBillNo, StaticExchangeEntity<WayBill> condition);

	/**
	 * 查询月结单 -月结单核销
	 *
	 * @param tenantId -租户ID
	 * @param branchCode -网点编号
	 * @param condition -静态实体对象
	 * @return
	 */
	public List<MonthlyBill> findMonthlyBillForVerifyCancel(Integer tenantId, String branchCode, StaticExchangeEntity<MonthlyBill> condition);

	/**
	 * 查询月结单的收款明细
	 *
	 * @param tenantId -租户ID
	 * @param monthlyBillNo -月结单号
	 * @param monthlyBillId -月结单ID
	 * @param wayBillNos -运单编号集合
	 * @return
	 */
	public List<DynamicEntity> findCollectorOrderByMonthlyBillNo(Integer tenantId, String monthlyBillNo, Integer monthlyBillId);

	/**
	 * 月结单核销
	 *
	 * @param tenantId -租户ID
	 * @param userId -用户ID
	 * @param branchCode -网点编号
	 * @param monthlyBills -月结单集合
	 * @param hasDiff -差异标识
	 */
	public void verifyCancelMonthlyBill(Integer tenantId, String branchCode, Integer userId, List<MonthlyBill> monthlyBills, String hasDiff);

	/**
	 * 月结单强制核销
	 *
	 * @param tenantId -租户ID
	 * @param userId -用户ID
	 * @param branchCode -网点编号
	 * @param monthlyBills -月结单集合
	 */
	public void forceVerifyCancelMonthlyBill(Integer tenantId, String branchCode, Integer userId, List<MonthlyBill> monthlyBills);

	/**
	 * 月结现金收入确认查询
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点
	 * @param customerName 寄件客户
	 * @param monthlyBillNo 月结单号
	 * @param verifyState 核销状态
	 * @param startTime 月结时间上区间
	 * @param endTime 月结时间下区间
	 * @return
	 */
	public List<IDynamicEntity> findMonthlyBillCash(Integer tenantId, String branchCode, String customerName, String monthlyBillNo,
			String verifyState, Date startTime, Date endTime);

	/**
	 * 根据租户ID与月结单号查询对应的运单号然后根据运单号查询运单明细
	 *
	 * @param tenantId 租户ID
	 * @param monthlyBillNo 月结单号
	 * @return
	 * @throws SQLException
	 */
	public List<WayBill> findMonthlyBillByNo(Integer tenantId, String monthlyBillNo) throws SQLException;

	/**
	 * 根据租户ID、操作网点查询寄件客户去重复
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点
	 * @return
	 */
	public List<IDynamicEntity> findMonthlyBillTheName(Integer tenantId, String branchCode);

	/**
	 * 根据租户ID、操作网点查询月结单号去重复
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点
	 * @return
	 */
	public List<IDynamicEntity> findMonthlyBillTheNo(Integer tenantId, String branchCode);

	/**
	 * 修改月结单的实收金额
	 *
	 * @param tenantId -租户ID
	 * @param monthlyBillId -月结单ID
	 * @param paidAmount -实收金额
	 */
	public void updatePaidAmount(Integer tenantId, Integer monthlyBillId, Double paidAmount);

	/**
	 * 获取月单信息
	 *
	 * @param monthlyBill
	 * @return
	 */
	public MonthlyBill findMonthlyBillInfo(MonthlyBill monthlyBill);

	/**
	 * 修改未核销月结单金额
	 *
	 * @param monthlyBill
	 */
	public void calculateUnVerifyPaidAmount(MonthlyBill monthlyBill);
}
