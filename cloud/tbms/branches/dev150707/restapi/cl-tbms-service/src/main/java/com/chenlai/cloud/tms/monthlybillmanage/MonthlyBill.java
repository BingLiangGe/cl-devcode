/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monthlybillmanage;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 月结单实体类
 * 
 * @author Summer.Wu
 */
public class MonthlyBill extends AbstractStaticEntity {
	private static final long serialVersionUID = -3146386120168374725L;

	// 核销状态
	public static final int VERIFY_STATE_UNVERIFY = 0;

	public static final int VERIFY_STATE_VERIFIED = 1;

	private Integer tenantId;

	private Integer monthlyBillId;

	private String monthlyBillNo;

	private String customerName;

	private Double monthlyAmount;

	private String branchCode;

	private Integer creator;

	private Date createTime;

	private Double paidAmount;

	private Integer verifier;

	private Date verifyTime;

	private String remark;

	private Integer verifyState;

	private Date startTime;

	private Date endTime;

	private Date cancelStartTime;

	private Date cancelEndTime;

	private List<String> wayBillNos;

	private Integer paidState;

	private Integer collector;

	private Date collectTime;

	private Integer differenceStatus;

	/**
	 * 获取差异记录#可选值：1-是；0-否，默认为0
	 *
	 * @return differenceStatus 差异记录#可选值：1-是；0-否，默认为0
	 */
	public Integer getDifferenceStatus() {
		return differenceStatus;
	}

	/**
	 * 设置差异记录#可选值：1-是；0-否，默认为0
	 *
	 * @param differenceStatus 差异记录#可选值：1-是；0-否，默认为0
	 */
	public void setDifferenceStatus(Integer differenceStatus) {
		this.differenceStatus = differenceStatus;
	}

	/**
	 * 获取核销起始时间
	 *
	 * @return cancelStartTime 核销起始时间
	 */
	public Date getCancelStartTime() {
		return cancelStartTime;
	}

	/**
	 * 设置核销起始时间
	 *
	 * @param cancelStartTime 核销起始时间
	 */
	public void setCancelStartTime(Date cancelStartTime) {
		this.cancelStartTime = cancelStartTime;
	}

	/**
	 * 获取核销结束时间
	 *
	 * @return cancelEndTime 核销结束时间
	 */
	public Date getCancelEndTime() {
		return cancelEndTime;
	}

	/**
	 * 设置核销结束时间
	 *
	 * @param cancelEndTime 核销结束时间
	 */
	public void setCancelEndTime(Date cancelEndTime) {
		this.cancelEndTime = cancelEndTime;
	}

	/**
	 * 获取 收款时间
	 *
	 * @return collectTime 收款时间
	 */
	public Date getCollectTime() {
		return collectTime;
	}

	/**
	 * 设置 收款时间
	 *
	 * @param collectTime 收款时间
	 */
	public void setCollectTime(Date collectTime) {
		this.collectTime = collectTime;
	}

	/**
	 * 获取收款人
	 *
	 * @return collector 收款人
	 */
	public Integer getCollector() {
		return collector;
	}

	/**
	 * 设置收款人
	 *
	 * @param collector 收款人
	 */
	public void setCollector(Integer collector) {
		this.collector = collector;
	}

	/**
	 * 获取 收款状态：1，已收款。0，未收款
	 *
	 * @return paidState 收款状态：1，已收款。0，未收款
	 */
	public Integer getPaidState() {
		return paidState;
	}

	/**
	 * 设置 收款状态：1，已收款。0，未收款
	 *
	 * @param paidState 收款状态：1，已收款。0，未收款
	 */
	public void setPaidState(Integer paidState) {
		this.paidState = paidState;
	}

	/**
	 * 获取运单号集合
	 *
	 * @return wayBillNos 运单号集合
	 */
	public List<String> getWayBillNos() {
		return wayBillNos;
	}

	/**
	 * 设置运单号集合
	 * 
	 * @param wayBillNos 运单号集合
	 */
	public void setWayBillNos(List<String> wayBillNos) {
		this.wayBillNos = wayBillNos;
	}

	/**
	 * 获取查询开始时间
	 *
	 * @return startTime 查询开始时间
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置查询开始时间
	 *
	 * @param startTime 查询开始时间
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 获取查询结束时间
	 *
	 * @return endTime 查询结束时间
	 */
	public Date getEndTime() {
		return endTime;
	}

	/**
	 * 设置查询结束时间
	 *
	 * @param endTime 查询结束时间
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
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
	 * 获取月结单ID
	 *
	 * @return monthlyBillId 月结单ID
	 */
	public Integer getMonthlyBillId() {
		return monthlyBillId;
	}

	/**
	 * 设置月结单ID
	 *
	 * @param monthlyBillId 月结单ID
	 */
	public void setMonthlyBillId(Integer monthlyBillId) {
		this.monthlyBillId = monthlyBillId;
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
	 * 获取客户名称
	 *
	 * @return customerName 客户名称
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * 设置客户名称
	 *
	 * @param customerName 客户名称
	 */
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	/**
	 * 获取月结金额
	 *
	 * @return monthlyAmount 月结金额
	 */
	public Double getMonthlyAmount() {
		return monthlyAmount;
	}

	/**
	 * 设置月结金额
	 *
	 * @param monthlyAmount 月结金额
	 */
	public void setMonthlyAmount(Double monthlyAmount) {
		this.monthlyAmount = monthlyAmount;
	}

	/**
	 * 获取操作网点
	 *
	 * @return branchCode 操作网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置操作网点
	 *
	 * @param branchCode 操作网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取创建人
	 *
	 * @return creator 创建人
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 设置创建人
	 *
	 * @param creator 创建人
	 */
	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	/**
	 * 获取创建时间
	 *
	 * @return createTime 创建时间
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置创建时间
	 *
	 * @param createTime 创建时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取实收金额即核销金额
	 *
	 * @return paidAmount 实收金额即核销金额
	 */
	public Double getPaidAmount() {
		return paidAmount;
	}

	/**
	 * 设置实收金额即核销金额
	 *
	 * @param paidAmount 实收金额即核销金额
	 */
	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}

	/**
	 * 获取核销人
	 *
	 * @return verifier 核销人
	 */
	public Integer getVerifier() {
		return verifier;
	}

	/**
	 * 设置核销人
	 *
	 * @param verifier 核销人
	 */
	public void setVerifier(Integer verifier) {
		this.verifier = verifier;
	}

	/**
	 * 获取核销时间
	 *
	 * @return verifyTime 核销时间
	 */
	public Date getVerifyTime() {
		return verifyTime;
	}

	/**
	 * 设置核销时间
	 *
	 * @param verifyTime 核销时间
	 */
	public void setVerifyTime(Date verifyTime) {
		this.verifyTime = verifyTime;
	}

	/**
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置备注
	 *
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 获取核销状态：可选值：0-未核销；1-已核销
	 *
	 * @return verifyState 核销状态：可选值：0-未核销；1-已核销
	 */
	public Integer getVerifyState() {
		return verifyState;
	}

	/**
	 * 设置核销状态：可选值：0-未核销；1-已核销
	 *
	 * @param verifyState 核销状态：可选值：0-未核销；1-已核销
	 */
	public void setVerifyState(Integer verifyState) {
		this.verifyState = verifyState;
	}
}
