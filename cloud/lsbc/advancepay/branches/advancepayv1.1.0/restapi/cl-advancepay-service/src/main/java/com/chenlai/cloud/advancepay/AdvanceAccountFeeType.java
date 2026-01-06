/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.advancepay;

import java.io.Serializable;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 
 * @author jerry.chen
 */
public class AdvanceAccountFeeType extends AbstractStaticEntity implements Serializable {

	private static final long serialVersionUID = -76468381490745955L;

	private Integer accountFeeTypeId;

	private Integer tenantId;

	private Integer accountId;

	private String feeCode;

	private Integer isAdvance;

	private String branchCode;

	/**
	 * 获取[网点编号]
	 *
	 * @return branchCode [网点编号]
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置[网点编号]
	 * 
	 * @param branchCode [网点编号]
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取[是否为预付款]
	 *
	 * @return isAdvance [是否为预付款]
	 */
	public Integer getIsAdvance() {
		return isAdvance;
	}

	/**
	 * 设置[是否为预付款]
	 * 
	 * @param isAdvance [是否为预付款]
	 */
	public void setIsAdvance(Integer isAdvance) {
		this.isAdvance = isAdvance;
	}

	/**
	 * 获取 预付款设置ID，主键
	 *
	 * @return accountFeeTypeId 预付款设置ID，主键
	 */
	public Integer getAccountFeeTypeId() {
		return accountFeeTypeId;
	}

	/**
	 * 设置 预付款设置ID，主键
	 *
	 * @param accountFeeTypeId 预付款设置ID，主键
	 */
	public void setAccountFeeTypeId(Integer accountFeeTypeId) {
		this.accountFeeTypeId = accountFeeTypeId;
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
	 * 获取 预付款账号ID
	 *
	 * @return accountId 预付款账号ID
	 */
	public Integer getAccountId() {
		return accountId;
	}

	/**
	 * 设置 预付款账号ID
	 *
	 * @param accountId 预付款账号ID
	 */
	public void setAccountId(Integer accountId) {
		this.accountId = accountId;
	}

	/**
	 * 获取 费用编码
	 *
	 * @return feeCode 费用编码
	 */
	public String getFeeCode() {
		return feeCode;
	}

	/**
	 * 设置 费用编码
	 *
	 * @param feeCode 费用编码
	 */
	public void setFeeCode(String feeCode) {
		this.feeCode = feeCode;
	}

}
