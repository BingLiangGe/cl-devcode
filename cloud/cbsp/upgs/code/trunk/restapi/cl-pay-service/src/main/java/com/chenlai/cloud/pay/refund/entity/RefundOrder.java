/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.refund.entity;

import java.math.BigDecimal;

/**
 * 退款订单实体
 * 
 * @author swing.luo
 */
public class RefundOrder {

	private String refundNo;

	private String productCode;

	private String businessNo;

	private String payNo;

	private BigDecimal refundFee;

	private String refundReason;

	private java.util.Date createTime;

	private String extraParm;

	private String refundStatus;

	private java.util.Date refundTime;

	private String tradeNo;

	private String notifyUrl;

	/**
	 * 设置退款订单号
	 *
	 * @param refundNo 退款订单号
	 */
	public void setRefundNo(String refundNo) {
		this.refundNo = refundNo;
	}

	/**
	 * 获取退款订单号
	 *
	 * @return refundNo 退款订单号
	 */
	public String getRefundNo() {
		return this.refundNo;
	}

	/**
	 * 设置产品编号
	 *
	 * @param productCode 产品编号
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	/**
	 * 获取产品编号
	 *
	 * @return productCode 产品编号
	 */
	public String getProductCode() {
		return this.productCode;
	}

	/**
	 * 设置业务系统编号，最大64位
	 *
	 * @param businessNo 业务系统编号，最大64位
	 */
	public void setBusinessNo(String businessNo) {
		this.businessNo = businessNo;
	}

	/**
	 * 获取业务系统编号，最大64位
	 *
	 * @return businessNo 业务系统编号，最大64位
	 */
	public String getBusinessNo() {
		return this.businessNo;
	}

	/**
	 * 设置原支付订单号
	 *
	 * @param payNo 原支付订单号
	 */
	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	/**
	 * 获取原支付订单号
	 *
	 * @return payNo 原支付订单号
	 */
	public String getPayNo() {
		return this.payNo;
	}

	/**
	 * 设置退款金额
	 *
	 * @param refundFee 退款金额
	 */
	public void setRefundFee(BigDecimal refundFee) {
		this.refundFee = refundFee;
	}

	/**
	 * 获取退款金额
	 *
	 * @return refundFee 退款金额
	 */
	public BigDecimal getRefundFee() {
		return this.refundFee;
	}

	/**
	 * 设置退款原因
	 *
	 * @param refundReason 退款原因
	 */
	public void setRefundReason(String refundReason) {
		this.refundReason = refundReason;
	}

	/**
	 * 获取退款原因
	 *
	 * @return refundReason 退款原因
	 */
	public String getRefundReason() {
		return this.refundReason;
	}

	/**
	 * 设置创建时间
	 *
	 * @param createTime 创建时间
	 */
	public void setCreateTime(java.util.Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取创建时间
	 *
	 * @return createTime 创建时间
	 */
	public java.util.Date getCreateTime() {
		return this.createTime;
	}

	/**
	 * 设置附加参数
	 *
	 * @param extraParm 附加参数
	 */
	public void setExtraParm(String extraParm) {
		this.extraParm = extraParm;
	}

	/**
	 * 获取附加参数
	 *
	 * @return extraParm 附加参数
	 */
	public String getExtraParm() {
		return this.extraParm;
	}

	/**
	 * 设置退款状态
	 *
	 * @param refundStatus 退款状态
	 */
	public void setRefundStatus(String refundStatus) {
		this.refundStatus = refundStatus;
	}

	/**
	 * 获取退款状态
	 *
	 * @return refundStatus 退款状态
	 */
	public String getRefundStatus() {
		return this.refundStatus;
	}

	/**
	 * 设置退款时间 -接收到第三方通知时间，并非指到账时间
	 *
	 * @param refundTime 退款时间 -接收到第三方通知时间，并非指到账时间
	 */
	public void setRefundTime(java.util.Date refundTime) {
		this.refundTime = refundTime;
	}

	/**
	 * 获取退款时间 -接收到第三方通知时间，并非指到账时间
	 *
	 * @return refundTime 退款时间 -接收到第三方通知时间，并非指到账时间
	 */
	public java.util.Date getRefundTime() {
		return this.refundTime;
	}

	/**
	 * 设置外部交易号 第三方平台唯一交易编号 ，支付宝【批次号】
	 *
	 * @param tradeNo 外部交易号 第三方平台唯一交易编号 ，支付宝【批次号】
	 */
	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}

	/**
	 * 获取外部交易号 第三方平台唯一交易编号 ，支付宝【批次号】
	 *
	 * @return tradeNo 外部交易号 第三方平台唯一交易编号 ，支付宝【批次号】
	 */
	public String getTradeNo() {
		return this.tradeNo;
	}

	/**
	 * 设置服务器异步通知路径
	 *
	 * @param notifyUrl 服务器异步通知路径
	 */
	public void setNotifyUrl(String notifyUrl) {
		this.notifyUrl = notifyUrl;
	}

	/**
	 * 获取服务器异步通知路径
	 *
	 * @return notifyUrl 服务器异步通知路径
	 */
	public String getNotifyUrl() {
		return this.notifyUrl;
	}
}
