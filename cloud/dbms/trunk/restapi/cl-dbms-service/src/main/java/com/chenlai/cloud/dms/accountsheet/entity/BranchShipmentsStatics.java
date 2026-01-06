/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.accountsheet.entity;

import java.util.Date;
import java.util.List;

/**
 * 网点货量统计自定义实体类
 * 
 * @author geliangbin
 */
public class BranchShipmentsStatics extends AccountSheet {

	private static final long serialVersionUID = 1L;

	private Integer totalVotes;

	private Integer totalNumberOfGoods;

	private Double totalWeight;

	private Integer totalDeliveryFee;

	private String queryType;

	private String isLike;

	private Date startTime;

	private Date endTime;

	private Date orderTime;

	private List<String> branchCodes;

	/**
	 * 获取[branchCodes]
	 *
	 * @return branchCodes [branchCodes]
	 */
	public List<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置[branchCodes]
	 * 
	 * @param branchCodes [branchCodes]
	 */
	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}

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
	 * 获取[ 总票数]
	 *
	 * @return totalVotes [ 总票数]
	 */
	public Integer getTotalVotes() {
		return totalVotes;
	}

	/**
	 * 设置[ 总票数]
	 * 
	 * @param totalVotes [ 总票数]
	 */
	public void setTotalVotes(Integer totalVotes) {
		this.totalVotes = totalVotes;
	}

	/**
	 * 获取[货物件数合计]
	 *
	 * @return totalNumberOfGoods [货物件数合计]
	 */
	public Integer getTotalNumberOfGoods() {
		return totalNumberOfGoods;
	}

	/**
	 * 设置[货物件数合计]
	 * 
	 * @param totalNumberOfGoods [货物件数合计]
	 */
	public void setTotalNumberOfGoods(Integer totalNumberOfGoods) {
		this.totalNumberOfGoods = totalNumberOfGoods;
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
	 * 获取[派件费合计]
	 *
	 * @return totalDeliveryFee [派件费合计]
	 */
	public Integer getTotalDeliveryFee() {
		return totalDeliveryFee;
	}

	/**
	 * 设置[派件费合计]
	 * 
	 * @param totalDeliveryFee [派件费合计]
	 */
	public void setTotalDeliveryFee(Integer totalDeliveryFee) {
		this.totalDeliveryFee = totalDeliveryFee;

	}

	/**
	 * 获取[查询方式]
	 *
	 * @return queryType [查询方式]
	 */
	public String getQueryType() {
		return queryType;
	}

	/**
	 * 设置[查询方式]
	 * 
	 * @param queryType [查询方式]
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
	 * 获取[开始时间]
	 *
	 * @return startTime [startTime]
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置[开始时间]
	 * 
	 * @param startTime [startTime]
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

}
