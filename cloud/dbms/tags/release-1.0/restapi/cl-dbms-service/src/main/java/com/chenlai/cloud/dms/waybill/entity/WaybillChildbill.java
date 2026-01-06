/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.entity;

/**
 * 运单子单号
 * 
 * @author swing.luo
 */
public class WaybillChildbill {

	private Integer childBillDetailId;

	private Integer tenantId;

	private String waybillNo;

	private Integer billDetailId;

	private String childBillNo;

	private String branchCode;

	/**
	 * 设置明细ID#自增长
	 *
	 * @param childBillDetailId 明细ID#自增长
	 */
	public void setChildBillDetailId(Integer childBillDetailId) {
		this.childBillDetailId = childBillDetailId;
	}

	/**
	 * 获取明细ID#自增长
	 *
	 * @return childBillDetailId 明细ID#自增长
	 */
	public Integer getChildBillDetailId() {
		return this.childBillDetailId;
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
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return this.tenantId;
	}

	/**
	 * 设置运单编号#可关联运单信息表
	 *
	 * @param waybillNo 运单编号#可关联运单信息表
	 */
	public void setWaybillNo(String waybillNo) {
		this.waybillNo = waybillNo;
	}

	/**
	 * 获取运单编号#可关联运单信息表
	 *
	 * @return waybillNo 运单编号#可关联运单信息表
	 */
	public String getWaybillNo() {
		return this.waybillNo;
	}

	/**
	 * 设置运单货物明细ID
	 *
	 * @param billDetailId 运单货物明细ID
	 */
	public void setBillDetailId(Integer billDetailId) {
		this.billDetailId = billDetailId;
	}

	/**
	 * 获取运单货物明细ID
	 *
	 * @return billDetailId 运单货物明细ID
	 */
	public Integer getBillDetailId() {
		return this.billDetailId;
	}

	/**
	 * 设置子单号
	 *
	 * @param childBillNo 子单号
	 */
	public void setChildBillNo(String childBillNo) {
		this.childBillNo = childBillNo;
	}

	/**
	 * 获取子单号
	 *
	 * @return childBillNo 子单号
	 */
	public String getChildBillNo() {
		return this.childBillNo;
	}

	/**
	 * 设置操作网点编号
	 *
	 * @param branchCode 操作网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取操作网点编号
	 *
	 * @return branchCode 操作网点编号
	 */
	public String getBranchCode() {
		return this.branchCode;
	}
}
