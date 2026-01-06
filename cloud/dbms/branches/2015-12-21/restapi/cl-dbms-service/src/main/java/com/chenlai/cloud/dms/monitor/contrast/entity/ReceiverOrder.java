/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.contrast.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 收件监控统计实体
 * 
 * @author infi.wang
 */
public class ReceiverOrder extends AbstractStaticEntity {

	private static final long serialVersionUID = 1L;

	private Integer receiverCustomerId;

	private String receiverCustomer;

	private Integer orderQuantity;

	private Integer transitQuantity;

	private Integer onlyOrderQuantity;

	private Integer onlyTransitQuantity;

	private String customerCode;

	private Integer senderCustomerId;
	
	private String orderNo;

	/**
	 * 获取寄件客户id
	 *
	 * @return SenderCustomerId 寄件客户id
	 */
	public Integer getSenderCustomerId() {
		return senderCustomerId;
	}

	/**
	 * 设置寄件客户id
	 *
	 * @param SenderCustomerId 寄件客户id
	 */
	public void setSenderCustomerId(Integer senderCustomerId) {
		this.senderCustomerId = senderCustomerId;
	}

	/**
	 * 获取客户编号
	 *
	 * @return customerCode 客户编号
	 */
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * 设置客户编号
	 *
	 * @param customerCode 客户编号
	 */
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	/**
	 * 获取客户id
	 *
	 * @return receiverCustomerId 客户id
	 */
	public Integer getReceiverCustomerId() {
		return receiverCustomerId;
	}

	/**
	 * 设置客户id
	 *
	 * @param receiverCustomerId 客户id
	 */
	public void setReceiverCustomerId(Integer receiverCustomerId) {
		this.receiverCustomerId = receiverCustomerId;
	}

	/**
	 * 获取客户名称
	 *
	 * @return receiverCustomer 客户名称
	 */
	public String getReceiverCustomer() {
		return receiverCustomer;
	}

	/**
	 * 设置客户名称
	 *
	 * @param receiverCustomer 客户名称
	 */
	public void setReceiverCustomer(String receiverCustomer) {
		this.receiverCustomer = receiverCustomer;
	}

	/**
	 * 获取订单数量
	 *
	 * @return orderQuantity 订单数量
	 */
	public Integer getOrderQuantity() {
		return orderQuantity;
	}

	/**
	 * 设置订单数量
	 *
	 * @param orderQuantity 订单数量
	 */
	public void setOrderQuantity(Integer orderQuantity) {
		this.orderQuantity = orderQuantity;
	}

	/**
	 * 获取扫描订单数量
	 *
	 * @return transitQuantity 扫描订单数量
	 */
	public Integer getTransitQuantity() {
		return transitQuantity;
	}

	/**
	 * 设置扫描订单数量
	 *
	 * @param transitQuantity 扫描订单数量
	 */
	public void setTransitQuantity(Integer transitQuantity) {
		this.transitQuantity = transitQuantity;
	}

	/**
	 * 获取有订单无扫描的订单数量
	 *
	 * @return onlyOrderQuantity 有订单无扫描的订单数量
	 */
	public Integer getOnlyOrderQuantity() {
		return onlyOrderQuantity;
	}

	/**
	 * 设置有订单无扫描的订单数量
	 *
	 * @param onlyOrderQuantity 有订单无扫描的订单数量
	 */
	public void setOnlyOrderQuantity(Integer onlyOrderQuantity) {
		this.onlyOrderQuantity = onlyOrderQuantity;
	}

	/**
	 * 获取有扫描无订单的订单数量
	 *
	 * @return onlyTransitQuantity 有扫描无订单的订单数量
	 */
	public Integer getOnlyTransitQuantity() {
		return onlyTransitQuantity;
	}

	/**
	 * 设置有扫描无订单的订单数量
	 *
	 * @param onlyTransitQuantity 有扫描无订单的订单数量
	 */
	public void setOnlyTransitQuantity(Integer onlyTransitQuantity) {
		this.onlyTransitQuantity = onlyTransitQuantity;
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
}
