/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.accountsheet.entity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 网点货款统计自定义实体类
 * 
 * @author agin.ge
 */
public class BranchPaymentStatistics extends AbstractStaticEntity {

	private String queryType;

	private String isLike;

	private Date startTime;

	private Date endTime;

	private Integer cashVotes;

	private BigDecimal amount;

	private Integer posVotes;

	private BigDecimal pos;

	private Integer totalVotes;

	private BigDecimal totalAmount;

	private Integer totalNumber;

	private Double totalWeight;

	private Date orderTime;

	private List<String> branchCodes;

	private Integer payMethod;

	private Integer collectId;

	private Integer tenantId;

	private String orderNo;

	private String dispatchBranch;

	/**
	 * 获取[orderTime]
	 *
	 * @return orderTime [orderTime]
	 */
	public Date getOrderTime() {
		return orderTime;
	}

	/**
	 * 设置[orderTime]
	 * 
	 * @param orderTime [orderTime]
	 */
	public void setOrderTime(Date orderTime) {
		this.orderTime = orderTime;
	}

	/**
	 * 获取[查询类型]
	 *
	 * @return queryType [查询类型]
	 */
	public String getQueryType() {
		return queryType;
	}

	/**
	 * 设置[查询类型]
	 * 
	 * @param queryType [查询类型]
	 */
	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}

	/**
	 * 获取[isLike]
	 *
	 * @return isLike [isLike]
	 */
	public String getIsLike() {
		return isLike;
	}

	/**
	 * 设置[isLike]
	 * 
	 * @param isLike [isLike]
	 */
	public void setIsLike(String isLike) {
		this.isLike = isLike;
	}

	/**
	 * 获取[开始查询时间]
	 *
	 * @return startTime [开始查询时间]
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置[开始查询时间]
	 * 
	 * @param startTime [开始查询时间]
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 获取[结束时间]
	 *
	 * @return endTime [结束时间]
	 */
	public Date getEndTime() {
		return endTime;
	}

	/**
	 * 设置[结束时间]
	 * 
	 * @param endTime [结束时间]
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	/**
	 * 获取[现金总计]
	 *
	 * @return cashVotes [现金总计]
	 */
	public Integer getCashVotes() {
		return cashVotes;
	}

	/**
	 * 设置[现金总计]
	 * 
	 * @param cashVotes [现金总计]
	 */
	public void setCashVotes(Integer cashVotes) {
		this.cashVotes = cashVotes;
	}

	/**
	 * 获取[amount]
	 *
	 * @return amount [amount]
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * 设置[现金金额]
	 * 
	 * @param amount [现金金额]
	 */
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	/**
	 * 获取[post票数]
	 *
	 * @return posVotes [post票数]
	 */
	public Integer getPosVotes() {
		return posVotes;
	}

	/**
	 * 设置[post票数]
	 * 
	 * @param posVotes [post票数]
	 */
	public void setPosVotes(Integer posVotes) {
		this.posVotes = posVotes;
	}

	/**
	 * 获取[pos金额数]
	 *
	 * @return pos [pos金额数]
	 */
	public BigDecimal getPos() {
		return pos;
	}

	/**
	 * 设置[pos金额数]
	 * 
	 * @param pos [pos金额数]
	 */
	public void setPos(BigDecimal pos) {
		this.pos = pos;
	}

	/**
	 * 获取[现金跟pos总票数]
	 *
	 * @return totalVotes [现金跟pos总票数]
	 */
	public Integer getTotalVotes() {
		return totalVotes;
	}

	/**
	 * 设置[现金跟pos总票数]
	 * 
	 * @param totalVotes [现金跟pos总票数]
	 */
	public void setTotalVotes(Integer totalVotes) {
		this.totalVotes = totalVotes;
	}

	/**
	 * 获取[现金跟Pos合计金额]
	 *
	 * @return totalAmount [现金跟Pos合计金额]
	 */
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	/**
	 * 设置[现金跟Pos合计金额]
	 * 
	 * @param totalAmount [现金跟Pos合计金额]
	 */
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	/**
	 * 获取[货物总件数]
	 *
	 * @return totalNumber [货物总件数]
	 */
	public Integer getTotalNumber() {
		return totalNumber;
	}

	/**
	 * 设置[货物总件数]
	 * 
	 * @param totalNumber [货物总件数]
	 */
	public void setTotalNumber(Integer totalNumber) {
		this.totalNumber = totalNumber;
	}

	/**
	 * 获取[货物总重量]
	 *
	 * @return totalWeight [货物总重量]
	 */
	public Double getTotalWeight() {
		return totalWeight;
	}

	/**
	 * 设置[货物总重量]
	 * 
	 * @param totalWeight [货物总重量]
	 */
	public void setTotalWeight(Double totalWeight) {
		this.totalWeight = totalWeight;
	}

	/**
	 * 获取当前以及下属网点集合
	 *
	 * @return branchCodes 当前以及下属网点集合
	 */
	public List<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置当前以及下属网点集合
	 * 
	 * @param branchCodes 当前以及下属网点集合
	 */
	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}

	/**
	 * 获取收款支付方式
	 *
	 * @return payMethod 收款支付方式
	 */
	public Integer getPayMethod() {
		return payMethod;
	}

	/**
	 * 设置收款支付方式
	 * 
	 * @param payMethod 收款支付方式
	 */
	public void setPayMethod(Integer payMethod) {
		this.payMethod = payMethod;
	}

	/**
	 * 获取货款id
	 *
	 * @return collectId 货款id
	 */
	public Integer getCollectId() {
		return collectId;
	}

	/**
	 * 设置货款id
	 * 
	 * @param collectId 货款id
	 */
	public void setCollectId(Integer collectId) {
		this.collectId = collectId;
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
	 * 获取订单编号
	 *
	 * @return orderNo 订单编号
	 */
	public String getOrderNo() {
		return orderNo;
	}

	/**
	 * 设置订单编号
	 * 
	 * @param orderNo 订单编号
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 获取派件网点
	 *
	 * @return dispatchBranch 派件网点
	 */
	public String getDispatchBranch() {
		return dispatchBranch;
	}

	/**
	 * 设置派件网点
	 * 
	 * @param dispatchBranch 派件网点
	 */
	public void setDispatchBranch(String dispatchBranch) {
		this.dispatchBranch = dispatchBranch;
	}
}
