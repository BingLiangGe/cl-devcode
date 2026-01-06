/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monthlybillmanage;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 月结单明细DAO
 *
 * @author Summer.Wu
 */
public interface IMonthlyBillDetailDao extends ITbmsMarker {

	/**
	 * 通过月结单号查找月结单明细
	 *
	 * @param tenantId - 租户ID
	 * @param monthlyBillNos - 月结单号集合
	 * @return
	 */
	public List<String> findWayBillNoByMonthlyBillNo(@Param("tenantId") Integer tenantId, @Param("monthlyBillNo") String monthlyBillNos);

	/**
	 * 新增月结单明细记录
	 *
	 * @param monthlyBillDetail - 月结单明细对象
	 */
	public void insert(MonthlyBillDetail monthlyBillDetail);

	/**
	 * 删除
	 *
	 * @param monthlyBillDetail -月结单明细对象
	 */
	public void deleteByEntity(MonthlyBillDetail monthlyBillDetail);

	/**
	 * 根据编号查询月结明细信息
	 *
	 * @param tenantId 租户ID
	 * @param monthlyBillNo 月结单号
	 * @return
	 */
	public List<String> findMonthlyBillDetailByNo(@Param("tenantId") Integer tenantId, @Param("monthlyBillNo") Object monthlyBillNo);

	/**
	 * 通过租户ID，运单编号查找月结单明细
	 *
	 * @param tenantId -租户ID
	 * @param wayBillNo -运单编号
	 * @return
	 */
	public MonthlyBillDetail findByWayBillNo(@Param("tenantId") Integer tenantId, @Param("wayBillNo") String wayBillNo);
}
