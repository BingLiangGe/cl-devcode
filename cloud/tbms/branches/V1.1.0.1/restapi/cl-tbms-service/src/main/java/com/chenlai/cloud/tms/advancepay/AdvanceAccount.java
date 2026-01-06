/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.advancepay;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * TODO
 * 
 * @author chenlai0030
 */
public class AdvanceAccount extends AbstractStaticEntity implements Serializable {

	private static final long serialVersionUID = 2073030535695493159L;

	private Integer accountId;

	private Integer tenantId;

	private String center;

	private String branchCode;

	private double currentBalance;

	private double alertBalance;

	private double closeSysAmount;

	private Date startTime;

	private String accountState;

	private String remark;

	private List<String> branchCodes;

	public Integer getAccountId() {
		return accountId;
	}

	public void setAccountId(Integer accountId) {
		this.accountId = accountId;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public double getCurrentBalance() {
		return currentBalance;
	}

	public void setCurrentBalance(double currentBalance) {
		this.currentBalance = currentBalance;
	}

	public double getAlertBalance() {
		return alertBalance;
	}

	public void setAlertBalance(double alertBalance) {
		this.alertBalance = alertBalance;
	}

	public double getCloseSysAmount() {
		return closeSysAmount;
	}

	public void setCloseSysAmount(double closeSysAmount) {
		this.closeSysAmount = closeSysAmount;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public String getAccountState() {
		return accountState;
	}

	public void setAccountState(String accountState) {
		this.accountState = accountState;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getCenter() {
		return center;
	}

	public void setCenter(String center) {
		this.center = center;
	}

	public List<String> getBranchCodes() {
		return branchCodes;
	}

	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}

}
