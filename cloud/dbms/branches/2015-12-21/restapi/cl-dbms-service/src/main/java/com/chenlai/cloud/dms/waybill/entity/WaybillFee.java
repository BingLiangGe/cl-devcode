/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 运单费用
 * 
 * @author lance.lin
 */
public class WaybillFee extends AbstractStaticEntity {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	private Integer billFeeDetailId;

	private Integer tenantId;

	private String waybillNo;

	private Integer feeId;

	private Double amount;

	private String branchCode;

	/**
	 * 设置订单费用明细ID#自增长
	 *
	 * @param billFeeDetailId 订单费用明细ID#自增长
	 */
	public void setBillFeeDetailId(Integer billFeeDetailId) {
		this.billFeeDetailId = billFeeDetailId;
	}

	/**
	 * 获取订单费用明细ID#自增长
	 *
	 * @return billFeeDetailId 订单费用明细ID#自增长
	 */
	public Integer getBillFeeDetailId() {
		return this.billFeeDetailId;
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
	 * @param orderNo 运单编号#可关联运单信息表
	 */
	public void setWaybillNo(String waybillNo) {
		this.waybillNo = waybillNo;
	}

	/**
	 * 获取运单编号#可关联运单信息表
	 *
	 * @return orderNo 运单编号#可关联运单信息表
	 */
	public String getWaybillNo() {
		return this.waybillNo;
	}

	/**
	 * 设置费用ID# 关联基础资料维护的费用（中心）表。
	 *
	 * @param feeId 费用ID# 关联基础资料维护的费用（中心）表。
	 */
	public void setFeeId(Integer feeId) {
		this.feeId = feeId;
	}

	/**
	 * 获取费用ID# 关联基础资料维护的费用（中心）表。
	 *
	 * @return feeId 费用ID# 关联基础资料维护的费用（中心）表。
	 */
	public Integer getFeeId() {
		return this.feeId;
	}

	/**
	 * 设置金额
	 *
	 * @param amount 金额
	 */
	public void setAmount(Double amount) {
		this.amount = amount;
	}

	/**
	 * 获取金额
	 *
	 * @return amount 金额
	 */
	public Double getAmount() {
		return this.amount;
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
