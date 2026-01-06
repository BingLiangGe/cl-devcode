/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monthlybillmanage;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 月结单明细实体类
 * 
 * @author Summer.Wu
 */
public class MonthlyBillDetail extends AbstractStaticEntity {

	private static final long serialVersionUID = -1295836292052051735L;

	private Integer monthlyDetailId;

	private String monthlyBillNo;

	private Integer tenantId;

	private String wayBillNo;

	/**
	 * 获取月结单明细ID#自增长
	 *
	 * @return monthlyDetailId 月结单明细ID#自增长
	 */
	public Integer getMonthlyDetailId() {
		return monthlyDetailId;
	}

	/**
	 * 设置月结单明细ID#自增长
	 *
	 * @param monthlyDetailId 月结单明细ID#自增长
	 */
	public void setMonthlyDetailId(Integer monthlyDetailId) {
		this.monthlyDetailId = monthlyDetailId;
	}

	/**
	 * 获取月结单号
	 *
	 * @return monthlyBillNo 月结单号
	 */
	public String getMonthlyBillNo() {
		return monthlyBillNo;
	}

	/**
	 * 设置月结单号
	 *
	 * @param monthlyBillNo 月结单号
	 */
	public void setMonthlyBillNo(String monthlyBillNo) {
		this.monthlyBillNo = monthlyBillNo;
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取运单号
	 *
	 * @return wayBillNo 运单号
	 */
	public String getWayBillNo() {
		return wayBillNo;
	}

	/**
	 * 设置运单号
	 *
	 * @param wayBillNo 运单号
	 */
	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}
}
