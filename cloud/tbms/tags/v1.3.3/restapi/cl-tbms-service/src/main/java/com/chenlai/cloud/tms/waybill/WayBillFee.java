/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 运单费用明细实体类
 * 
 * @author Lance.Lin
 */
public class WayBillFee extends DynamicEntity {

	private static final long serialVersionUID = 1003357690510437236L;

	/**
	 * 获取运单费用明细ID，自增长
	 *
	 * @return billFeeDetailId 运单费用明细ID，自增长
	 */
	public Integer getBillFeeDetailId() {
		return this.getValue("billFeeDetailId");
	}

	/**
	 * 设置运单费用明细ID，自增长
	 * 
	 * @param billFeeDetailId 运单费用明细ID，自增长
	 */
	public void setBillFeeDetailId(Integer billFeeDetailId) {
		this.setValue("billFeeDetailId", billFeeDetailId);
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return this.getValue("tenantId");
	}

	/**
	 * 设置租户ID
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.setValue("tenantId", tenantId);
	}

	/**
	 * 获取运单编号
	 *
	 * @return wayBillNo 运单编号
	 */
	public String getWayBillNo() {
		return this.getValue("wayBillNo");
	}

	/**
	 * 设置运单编号
	 * 
	 * @param wayBillNo 运单编号
	 */
	public void setWayBillNo(String wayBillNo) {
		this.setValue("wayBillNo", wayBillNo);
	}

	/**
	 * 获取费用ID： 关联基础资料维护的费用（中心）表。
	 *
	 * @return feeId 费用ID： 关联基础资料维护的费用（中心）表。
	 */
	public Integer getFeeId() {
		return this.getValue("feeId");
	}

	/**
	 * 设置费用ID： 关联基础资料维护的费用（中心）表。
	 * 
	 * @param feeId 费用ID： 关联基础资料维护的费用（中心）表。
	 */
	public void setFeeId(Integer feeId) {
		this.setValue("feeId", feeId);
	}

	/**
	 * 获取金额
	 *
	 * @return amount 金额
	 */
	public Double getAmount() {
		return this.getValue("amount");
	}

	/**
	 * 设置金额
	 * 
	 * @param amount 金额
	 */
	public void setAmount(Double amount) {
		this.setValue("amount", amount);
	}

	/**
	 * 获取所属网点编号
	 *
	 * @return branchCode 所属网点编号
	 */
	public String getBranchCode() {
		return this.getValue("branchCode");
	}

	/**
	 * 设置所属网点编号
	 * 
	 * @param branchCode 所属网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.setValue("branchCode", branchCode);
	}

	@Override
	public String toString() {
		return "WayBillFee [getBillFeeDetailId()=" + getBillFeeDetailId() + ", getTenantId()=" + getTenantId() + ", getWayBillNo()=" + getWayBillNo()
				+ ", getFeeId()=" + getFeeId() + ", getBranchCode()=" + getBranchCode() + "]";
	}
}
