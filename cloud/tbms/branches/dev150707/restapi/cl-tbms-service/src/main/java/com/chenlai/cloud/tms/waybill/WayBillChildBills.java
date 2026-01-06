/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 子单明细实体类
 * 
 * @author Lance.Lin
 */
public class WayBillChildBills extends DynamicEntity {

	private static final long serialVersionUID = 1664096167457069104L;

	/**
	 * 获取明细ID，主键自增长
	 *
	 * @return childBillDetailId 明细ID，主键自增长
	 */
	public Integer getChildBillDetailId() {
		return this.getValue("childBillDetailId");
	}

	/**
	 * 设置明细ID，主键自增长
	 * 
	 * @param childBillDetailId 明细ID，主键自增长
	 */
	public void setChildBillDetailId(Integer childBillDetailId) {
		this.setValue("childBillDetailId", childBillDetailId);
	}

	/**
	 * 获取货物明细ID
	 *
	 * @return BillDetailId 货物明细ID
	 */
	public Integer getBillDetailId() {
		return this.getValue("billDetailId");
	}

	/**
	 * 设置货物明细ID
	 * 
	 * @param billDetailId 货物明细ID
	 */
	public void setBillDetailId(Integer billDetailId) {
		this.setValue("billDetailId", billDetailId);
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
	 * @return waybillNo 运单编号
	 */
	public String getWaybillNo() {
		return this.getValue("waybillNo");
	}

	/**
	 * 设置运单编号
	 * 
	 * @param waybillNo 运单编号
	 */
	public void setWaybillNo(String waybillNo) {
		this.setValue("waybillNo", waybillNo);
	}

	/**
	 * 获取子单编号
	 *
	 * @return childBillNo 子单编号
	 */
	public String getChildBillNo() {
		return this.getValue("childBillNo");
	}

	/**
	 * 设置子单编号
	 * 
	 * @param childBillNo 子单编号
	 */
	public void setChildBillNo(String childBillNo) {
		this.setValue("childBillNo", childBillNo);
	}

	/**
	 * 获取操作网点编号
	 *
	 * @return branchCode 操作网点编号
	 */
	public String getBranchCode() {
		return this.getValue("branchCode");
	}

	/**
	 * 设置操作网点编号
	 * 
	 * @param branchCode 操作网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.setValue("branchCode", branchCode);
	}

	@Override
	public String toString() {
		return "WayBillChildBills [getChildBillDetailId()=" + getChildBillDetailId() + ", getTenantId()=" + getTenantId() + ", getWaybillNo()="
				+ getWaybillNo() + ", getChildBillNo()=" + getChildBillNo() + ", getBranchCode()=" + getBranchCode() + "]";
	}
}
