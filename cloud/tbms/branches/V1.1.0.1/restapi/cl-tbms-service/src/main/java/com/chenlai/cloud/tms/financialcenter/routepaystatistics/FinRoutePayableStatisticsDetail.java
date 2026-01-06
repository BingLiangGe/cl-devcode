/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.routepaystatistics;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 干线费统计明细的实体
 * 
 * @author arvin.yang
 */
public class FinRoutePayableStatisticsDetail extends AbstractStaticEntity {

	private static final long serialVersionUID = -7798894153206487478L;

	private String stowageNo;

	private String createTime;

	private String viaBranch;

	private Integer feeId;

	private String branchCode;

	private Double amount;

	private String feeName;

	private String targetBranch;

	/**
	 * 获取目的网点
	 *
	 * @return targetBranch 目的网点
	 */
	public String getTargetBranch() {
		return targetBranch;
	}

	/**
	 * 设置目的网点
	 * 
	 * @param targetBranch 目的网点
	 */
	public void setTargetBranch(String targetBranch) {
		this.targetBranch = targetBranch;
	}

	/**
	 * 获取/配载单号
	 *
	 * @return stowageNo /配载单号
	 */
	public String getStowageNo() {
		return stowageNo;
	}

	/**
	 * 设置/配载单号
	 *
	 * @param stowageNo /配载单号
	 */
	public void setStowageNo(String stowageNo) {
		this.stowageNo = stowageNo;
	}

	/**
	 * 获取支出时间
	 *
	 * @return createTime 支出时间
	 */
	public String getCreateTime() {
		return createTime;
	}

	/**
	 * 设置支出时间
	 *
	 * @param createTime 支出时间
	 */
	public void setCreateTime(String createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取途径网点
	 *
	 * @return viaBranch 途径网点
	 */
	public String getViaBranch() {
		return viaBranch;
	}

	/**
	 * 设置途径网点
	 *
	 * @param viaBranch 途径网点
	 */
	public void setViaBranch(String viaBranch) {
		this.viaBranch = viaBranch;
	}

	/**
	 * 获取费用类型
	 *
	 * @return feeId 费用类型
	 */
	public Integer getFeeId() {
		return feeId;
	}

	/**
	 * 设置费用类型
	 *
	 * @param feeId 费用类型
	 */
	public void setFeeId(Integer feeId) {
		this.feeId = feeId;
	}

	/**
	 * 获取/发车网点
	 *
	 * @return branchCode /发车网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置/发车网点
	 *
	 * @param branchCode /发车网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取支出金额
	 *
	 * @return amount 支出金额
	 */
	public Double getAmount() {
		return amount;
	}

	/**
	 * 设置支出金额
	 *
	 * @param amount 支出金额
	 */
	public void setAmount(Double amount) {
		this.amount = amount;
	}

	/**
	 * 获取费用类型
	 *
	 * @return feeName 费用类型
	 */
	public String getFeeName() {
		return feeName;
	}

	/**
	 * 设置费用类型
	 *
	 * @param feeName 费用类型
	 */
	public void setFeeName(String feeName) {
		this.feeName = feeName;
	}

}
