/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.entity;

/**
 * 签收率统计实体体
 * 
 * @author abin.ge
 * @Date 2015-8-27
 */
public class SignRateStatistics extends Order {

	private static final long serialVersionUID = 1L;

	private String queryType;

	private String isLike;

	private Integer totalOrders;

	private Integer totalNumberSign;

	private String signRate;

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
	 * 获取[订单数合计]
	 *
	 * @return totalOrders [订单数合计]
	 */
	public Integer getTotalOrders() {
		return totalOrders;
	}

	/**
	 * 设置[订单数合计]
	 * 
	 * @param totalOrders [订单数合计]
	 */
	public void setTotalOrders(Integer totalOrders) {
		this.totalOrders = totalOrders;
	}

	/**
	 * 获取[签收数合计]
	 *
	 * @return totalNumberSign [签收数合计]
	 */
	public Integer getTotalNumberSign() {
		return totalNumberSign;
	}

	/**
	 * 设置[签收数合计]
	 * 
	 * @param totalNumberSign [签收数合计]
	 */
	public void setTotalNumberSign(Integer totalNumberSign) {
		this.totalNumberSign = totalNumberSign;
	}

	/**
	 * 获取[签收率]
	 *
	 * @return signRate [签收率]
	 */
	public String getSignRate() {
		return signRate;
	}

	/**
	 * 设置[签收率]
	 * 
	 * @param signRate [签收率]
	 */
	public void setSignRate(String signRate) {
		this.signRate = signRate;
	}

}
