/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.advancepay;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 预付款台账实体类
 * 
 * @author Summer.Wu
 */
public class AdvanceRecord extends AbstractStaticEntity {

	private static final long serialVersionUID = -217669332504879132L;

	private Integer tenantId;

	private Integer recordId;

	private Date bookDate;

	private Date sendDate;

	private String wayBillNo;

	private String center;

	private String branchCode;

	private Integer dataFrom;

	private String feeCode;

	private Double beforeBalance;

	private Double amount;

	private Double afterBalance;

	private String remark;

	private Integer operator;

	private Integer centerRedState;

	private Date centerRedTime;

	private Integer centerRedUser;

	private Integer branchRedState;

	private Date branchRedTime;

	private Integer branchRedUser;

	private Date payDate;

	private String recordNo;

	private Date accountSheetDate;

	private List<String> wayBillNos;

	private Date queryTimeStart;

	private Date queryTimeEnd;

	private Integer timeQueryType;

	private String localBranch;

	private String accountName;

	private String accountId;

	private Integer accountType;

	/**
	 * 获取[账户类型]
	 *
	 * @return accountType [账户类型]
	 */
	public Integer getAccountType() {
		return accountType;
	}

	/**
	 * 设置[账户类型]
	 * 
	 * @param accountType [账户类型]
	 */
	public void setAccountType(Integer accountType) {
		this.accountType = accountType;
	}

	/**
	 * 获取当前网点
	 *
	 * @return localBranch 当前网点
	 */
	public String getLocalBranch() {
		return localBranch;
	}

	/**
	 * 设置当前网点
	 *
	 * @param localBranch 当前网点
	 */
	public void setLocalBranch(String localBranch) {
		this.localBranch = localBranch;
	}

	/**
	 * 获取查询时间类型
	 *
	 * @return timeQueryType 查询时间类型
	 */
	public Integer getTimeQueryType() {
		return timeQueryType;
	}

	/**
	 * 设置查询时间类型
	 *
	 * @param timeQueryType 查询时间类型
	 */
	public void setTimeQueryType(Integer timeQueryType) {
		this.timeQueryType = timeQueryType;
	}

	/**
	 * 获取 查询开始时间
	 *
	 * @return queryTimeStart 查询开始时间
	 */
	public Date getQueryTimeStart() {
		return queryTimeStart;
	}

	/**
	 * 设置 查询开始时间
	 *
	 * @param queryTimeStart 查询开始时间
	 */
	public void setQueryTimeStart(Date queryTimeStart) {
		this.queryTimeStart = queryTimeStart;
	}

	/**
	 * 获取 查询结束时间
	 *
	 * @return queryTimeEnd 查询结束时间
	 */
	public Date getQueryTimeEnd() {
		return queryTimeEnd;
	}

	/**
	 * 设置 查询结束时间
	 *
	 * @param queryTimeEnd 查询结束时间
	 */
	public void setQueryTimeEnd(Date queryTimeEnd) {
		this.queryTimeEnd = queryTimeEnd;
	}

	/**
	 * 获取运单号列表[wayBillNos]
	 *
	 * @return wayBillNos [wayBillNos]
	 */
	public List<String> getWayBillNos() {
		return wayBillNos;
	}

	/**
	 * 设置[wayBillNos]
	 * 
	 * @param wayBillNos [wayBillNos]
	 */
	public void setWayBillNos(List<String> wayBillNos) {
		this.wayBillNos = wayBillNos;
	}

	/**
	 * 获取流水号
	 *
	 * @return recordNo 流水号
	 */
	public String getRecordNo() {
		return recordNo;
	}

	/**
	 * 设置流水号
	 *
	 * @param recordNo 流水号
	 */
	public void setRecordNo(String recordNo) {
		this.recordNo = recordNo;
	}

	/**
	 * 获取交款日期
	 *
	 * @return payDate 交款日期
	 */
	public Date getPayDate() {
		return payDate;
	}

	/**
	 * 设置交款日期
	 *
	 * @param payDate 交款日期
	 */
	public void setPayDate(Date payDate) {
		this.payDate = payDate;
	}

	/**
	 * 获取账单时间
	 *
	 * @return accountSheetDate 账单时间
	 */
	public void setAccountSheetDate(Date accountSheetDate) {
		this.accountSheetDate = accountSheetDate;
	}

	/**
	 * 设置账单时间
	 *
	 * @return accountSheetDate 账单时间
	 */
	public Date getAccountSheetDate() {
		return this.accountSheetDate;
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
	 * 获取流水号
	 *
	 * @return recordId 流水号
	 */
	public Integer getRecordId() {
		return recordId;
	}

	/**
	 * 设置流水号
	 *
	 * @param recordId 流水号
	 */
	public void setRecordId(Integer recordId) {
		this.recordId = recordId;
	}

	/**
	 * 获取产生日期
	 *
	 * @return bookDate 产生日期
	 */
	public Date getBookDate() {
		return bookDate;
	}

	/**
	 * 设置产生日期
	 *
	 * @param bookDate 产生日期
	 */
	public void setBookDate(Date bookDate) {
		this.bookDate = bookDate;
	}

	/**
	 * 获取寄件日期
	 *
	 * @return sendDate 寄件日期
	 */
	public Date getSendDate() {
		return sendDate;
	}

	/**
	 * 设置寄件日期
	 *
	 * @param sendDate 寄件日期
	 */
	public void setSendDate(Date sendDate) {
		this.sendDate = sendDate;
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

	/**
	 * 获取财务中心
	 *
	 * @return center 财务中心
	 */
	public String getCenter() {
		return center;
	}

	/**
	 * 设置财务中心
	 *
	 * @param center 财务中心
	 */
	public void setCenter(String center) {
		this.center = center;
	}

	/**
	 * 获取网点
	 *
	 * @return branchCode 网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置网点
	 *
	 * @param branchCode 网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取#来源#可选值：1-系统；2-用户
	 *
	 * @return dataFrom #来源#可选值：1-系统；2-用户
	 */
	public Integer getDataFrom() {
		return dataFrom;
	}

	/**
	 * 设置#来源#可选值：1-系统；2-用户
	 *
	 * @param dataFrom #来源#可选值：1-系统；2-用户
	 */
	public void setDataFrom(Integer dataFrom) {
		this.dataFrom = dataFrom;
	}

	/**
	 * 获取#费用类型
	 *
	 * @return feeCode #费用类型
	 */
	public String getFeeCode() {
		return feeCode;
	}

	/**
	 * 设置#费用类型
	 *
	 * @param feeCode #费用类型
	 */
	public void setFeeCode(String feeCode) {
		this.feeCode = feeCode;
	}

	/**
	 * 获取前余额
	 *
	 * @return beforeBalance 前余额
	 */
	public Double getBeforeBalance() {
		return beforeBalance;
	}

	/**
	 * 设置前余额
	 *
	 * @param beforeBalance 前余额
	 */
	public void setBeforeBalance(Double beforeBalance) {
		this.beforeBalance = beforeBalance;
	}

	/**
	 * 获取发生金额
	 *
	 * @return amount 发生金额
	 */
	public Double getAmount() {
		return amount;
	}

	/**
	 * 设置发生金额
	 *
	 * @param amount 发生金额
	 */
	public void setAmount(Double amount) {
		this.amount = amount;
	}

	/**
	 * 获取后余额
	 *
	 * @return afterBalance 后余额
	 */
	public Double getAfterBalance() {
		return afterBalance;
	}

	/**
	 * 设置后余额
	 *
	 * @param afterBalance 后余额
	 */
	public void setAfterBalance(Double afterBalance) {
		this.afterBalance = afterBalance;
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
	 * 获取操作人
	 *
	 * @return operator 操作人
	 */
	public Integer getOperator() {
		return operator;
	}

	/**
	 * 设置操作人
	 *
	 * @param operator 操作人
	 */
	public void setOperator(Integer operator) {
		this.operator = operator;
	}

	/**
	 * 获取中心阅读状态
	 *
	 * @return centerRedState 中心阅读状态
	 */
	public Integer getCenterRedState() {
		return centerRedState;
	}

	/**
	 * 设置中心阅读状态
	 *
	 * @param centerRedState 中心阅读状态
	 */
	public void setCenterRedState(Integer centerRedState) {
		this.centerRedState = centerRedState;
	}

	/**
	 * 获取中心阅读时间
	 *
	 * @return centerRedTime 中心阅读时间
	 */
	public Date getCenterRedTime() {
		return centerRedTime;
	}

	/**
	 * 设置中心阅读时间
	 *
	 * @param centerRedTime 中心阅读时间
	 */
	public void setCenterRedTime(Date centerRedTime) {
		this.centerRedTime = centerRedTime;
	}

	/**
	 * 获取中心阅读人
	 *
	 * @return centerRedUser 中心阅读人
	 */
	public Integer getCenterRedUser() {
		return centerRedUser;
	}

	/**
	 * 设置中心阅读人
	 *
	 * @param centerRedUser 中心阅读人
	 */
	public void setCenterRedUser(Integer centerRedUser) {
		this.centerRedUser = centerRedUser;
	}

	/**
	 * 获取网点阅读状态
	 *
	 * @return branchRedState 网点阅读状态
	 */
	public Integer getBranchRedState() {
		return branchRedState;
	}

	/**
	 * 设置网点阅读状态
	 *
	 * @param branchRedState 网点阅读状态
	 */
	public void setBranchRedState(Integer branchRedState) {
		this.branchRedState = branchRedState;
	}

	/**
	 * 获取网点阅读时间
	 *
	 * @return branchRedTime 网点阅读时间
	 */
	public Date getBranchRedTime() {
		return branchRedTime;
	}

	/**
	 * 设置网点阅读时间
	 *
	 * @param branchRedTime 网点阅读时间
	 */
	public void setBranchRedTime(Date branchRedTime) {
		this.branchRedTime = branchRedTime;
	}

	/**
	 * 获取网点阅读人
	 *
	 * @return branchRedUser 网点阅读人
	 */
	public Integer getBranchRedUser() {
		return branchRedUser;
	}

	/**
	 * 设置网点阅读人
	 *
	 * @param branchRedUser 网点阅读人
	 */
	public void setBranchRedUser(Integer branchRedUser) {
		this.branchRedUser = branchRedUser;
	}

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

}
