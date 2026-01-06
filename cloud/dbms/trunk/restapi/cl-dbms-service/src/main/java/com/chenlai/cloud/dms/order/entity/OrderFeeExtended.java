/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.entity;

/**
 * 订单其他费用扩展类
 * 
 * @author infi.wang 2015-09-08
 */
public class OrderFeeExtended extends OrderFee {
	private Integer senderCustomerId;

	private String formatOrderTime;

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
	 * 获取订单时间（年月日字符串格式）
	 *
	 * @return formatOrderTime 订单时间（年月日字符串格式）
	 */
	public String getFormatOrderTime() {
		return formatOrderTime;
	}

	/**
	 * 设置订单时间（年月日字符串格式）
	 *
	 * @param formatOrderTime 订单时间（年月日字符串格式）
	 */
	public void setFormatOrderTime(String formatOrderTime) {
		this.formatOrderTime = formatOrderTime;
	}
}
