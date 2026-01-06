/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.report.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 客户其他费用
 * 
 * @author infi.wang
 */
public class CustomerOtherFee extends AbstractStaticEntity {
	private Integer senderCustomerId;

	private String senderCustomer;

	private Integer feeId;

	private double amount;

	private String orderTime;

	/**
	 * 获取寄件客户id
	 *
	 * @return senderCustomerId 寄件客户id
	 */
	public Integer getSenderCustomerId() {
		return senderCustomerId;
	}

	/**
	 * 设置寄件客户id
	 *
	 * @param senderCustomerId 寄件客户id
	 */
	public void setSenderCustomerId(Integer senderCustomerId) {
		this.senderCustomerId = senderCustomerId;
	}

	/**
	 * 获取寄件客户名称
	 *
	 * @return senderCustomer 寄件客户名称
	 */
	public String getSenderCustomer() {
		return senderCustomer;
	}

	/**
	 * 设置寄件客户名称
	 *
	 * @param senderCustomer 寄件客户名称
	 */
	public void setSenderCustomer(String senderCustomer) {
		this.senderCustomer = senderCustomer;
	}

	/**
	 * 获取费用id
	 *
	 * @return feeId 费用id
	 */
	public Integer getFeeId() {
		return feeId;
	}

	/**
	 * 设置费用id
	 *
	 * @param feeId 费用id
	 */
	public void setFeeId(Integer feeId) {
		this.feeId = feeId;
	}

	/**
	 * 获取费用金额
	 *
	 * @return amount 费用金额
	 */
	public double getAmount() {
		return amount;
	}

	/**
	 * 设置费用金额
	 *
	 * @param amount 费用金额
	 */
	public void setAmount(double amount) {
		this.amount = amount;
	}

	/**
	 * 获取订单时间（年月日字符串）
	 *
	 * @return orderTime 订单时间（年月日字符串）
	 */
	public String getOrderTime() {
		return orderTime;
	}

	/**
	 * 设置订单时间（年月日字符串）
	 *
	 * @param orderTime 订单时间（年月日字符串）
	 */
	public void setOrderTime(String orderTime) {
		this.orderTime = orderTime;
	}

}
