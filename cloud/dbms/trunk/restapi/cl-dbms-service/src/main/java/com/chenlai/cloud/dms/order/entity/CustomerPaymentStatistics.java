/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.entity;

import java.math.BigDecimal;
import java.util.List;

/**
 * 
 * 客户货款统计自定义实体类
 * 
 * @author abin.ge
 */
public class CustomerPaymentStatistics extends Order {

	private static final long serialVersionUID = 1L;

	private Integer cashVotes;

	private BigDecimal amount;

	private Integer postVotes;

	private BigDecimal pos;

	private Integer totalVotes;

	private BigDecimal totalAmountAndPos;

	private String queryType;

	private String isLike;

	// 仓库网点集合
	private List<String> branchCodes;

	/**
	 * 获取[查询类别]
	 *
	 * @return queryType [查询类别]
	 */
	public String getQueryType() {
		return queryType;
	}

	/**
	 * 设置[查询类别]
	 * 
	 * @param queryType [查询类别]
	 */
	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}

	/**
	 * 获取[设置 判断是否是模糊查询]
	 *
	 * @return isLike [设置 判断是否是模糊查询]
	 */
	public String getIsLike() {
		return isLike;
	}

	/**
	 * 设置[设置 判断是否是模糊查询]
	 * 
	 * @param isLike [设置 判断是否是模糊查询]
	 */
	public void setIsLike(String isLike) {
		this.isLike = isLike;
	}

	/**
	 * 获取[现金票数]
	 *
	 * @return cashVotes [现金票数]
	 */
	public Integer getCashVotes() {
		return cashVotes;
	}

	/**
	 * 设置[现金票数]
	 * 
	 * @param cashVotes [现金票数]
	 */
	public void setCashVotes(Integer cashVotes) {
		this.cashVotes = cashVotes;
	}

	/**
	 * 获取[现金数量]
	 *
	 * @return amount [现金数量]
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * 设置 [现金数量]
	 * 
	 * @param amount [现金数量]
	 */
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	/**
	 * 获取[pos票数]
	 *
	 * @return postVotes [pos票数]
	 */
	public Integer getPostVotes() {
		return postVotes;
	}

	/**
	 * 设置[pos票数]
	 * 
	 * @param postVotes [pos票数]
	 */
	public void setPostVotes(Integer postVotes) {
		this.postVotes = postVotes;
	}

	/**
	 * 获取[pos付款数量]
	 *
	 * @return pos [pos付款数量]
	 */
	public BigDecimal getPos() {
		return pos;
	}

	/**
	 * 设置[pos付款数量]
	 * 
	 * @param pos [pos付款数量]
	 */
	public void setPos(BigDecimal pos) {
		this.pos = pos;
	}

	/**
	 * 获取[现金和pos票数]
	 *
	 * @return totalVotes [totalVotes]
	 */
	public Integer getTotalVotes() {
		return totalVotes;
	}

	/**
	 * 设置[现金和pos票数]
	 * 
	 * @param totalVotes [现金和pos票数]
	 */
	public void setTotalVotes(Integer totalVotes) {
		this.totalVotes = totalVotes;
	}

	/**
	 * 获取[现金和pos合计金额]
	 *
	 * @return totalAmountAndPos [现金和pos合计金额]
	 */
	public BigDecimal getTotalAmountAndPos() {
		return totalAmountAndPos;
	}

	/**
	 * 设置[现金和pos合计金额]
	 * 
	 * @param totalAmountAndPos [现金和pos合计金额]
	 */
	public void setTotalAmountAndPos(BigDecimal totalAmountAndPos) {
		this.totalAmountAndPos = totalAmountAndPos;
	}

	/**
	 * 获取[serialversionuid]
	 *
	 * @return serialversionuid [serialversionuid]
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	/**
	 * 获取[所属网点集合]
	 *
	 * @return branchCodes [所属网点集合]
	 */
	public List<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置[所属网点集合]
	 * 
	 * @param branchCodes [所属网点集合]
	 */
	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}

}
