/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 接货派车费用明细实体类
 * 
 * @author Lance.Lin
 */
public class PickupDispatchFee extends AbstractStaticEntity {

	private static final long serialVersionUID = -7802081515895003453L;

	private Integer dispatchFeeId;

	private Integer tenantId;

	private String dispatchNo;

	private String branchCode;

	private Integer feeId;

	private Double amount;

	/**
	 * 获取 派车费用明细ID，主键自增长
	 *
	 * @return dispatchFeeId 派车费用明细ID，主键自增长
	 */
	public Integer getDispatchFeeId() {
		return dispatchFeeId;
	}

	/**
	 * 设置 派车费用明细ID，主键自增长
	 *
	 * @param dispatchFeeId 派车费用明细ID，主键自增长
	 */
	public void setDispatchFeeId(Integer dispatchFeeId) {
		this.dispatchFeeId = dispatchFeeId;
	}

	/**
	 * 获取 租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置 租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取 出车编号
	 *
	 * @return dispatchNo 出车编号
	 */
	public String getDispatchNo() {
		return dispatchNo;
	}

	/**
	 * 设置 出车编号
	 *
	 * @param dispatchNo 出车编号
	 */
	public void setDispatchNo(String dispatchNo) {
		this.dispatchNo = dispatchNo;
	}

	/**
	 * 获取 操作网点编号
	 *
	 * @return branchCode 操作网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置 操作网点编号
	 *
	 * @param branchCode 操作网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取 费用ID： 关联基础资料维护的费用（中心）表。
	 *
	 * @return feeId 费用ID： 关联基础资料维护的费用（中心）表。
	 */
	public Integer getFeeId() {
		return feeId;
	}

	/**
	 * 设置 费用ID： 关联基础资料维护的费用（中心）表。
	 *
	 * @param feeId 费用ID： 关联基础资料维护的费用（中心）表。
	 */
	public void setFeeId(Integer feeId) {
		this.feeId = feeId;
	}

	/**
	 * 获取 金额
	 *
	 * @return amount 金额
	 */
	public Double getAmount() {
		return amount;
	}

	/**
	 * 设置 金额
	 *
	 * @param amount 金额
	 */
	public void setAmount(Double amount) {
		this.amount = amount;
	}
}
