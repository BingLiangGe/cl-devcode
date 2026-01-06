/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.report.entity;

import java.math.BigDecimal;

import com.chenlai.cloud.dms.order.entity.Order;

/**
 * 客户费用统计查询条件
 * 
 * @author abin.ge
 */
public class CustomerFeesStatistics extends Order {
	private static final long serialVersionUID = 1L;

	private String queryType;

	private String isLike;

	private BigDecimal total;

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
	 * 获取[合计]
	 *
	 * @return total [合计]
	 */
	public BigDecimal getTotal() {
		return total;
	}

	/**
	 * 设置[合计]
	 * 
	 * @param total [合计]
	 */
	public void setTotal(BigDecimal total) {
		this.total = total;
	}

}
