/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.payorder.entity;

import java.math.BigDecimal;

/**
 * 支付订单实体
 * 
 * @author swing.luo
 */
public class PayOrder {

	private String payNo;

	private String productCode;

	private Integer tenantId;

	private String businessNo;

	private String subject;

	private String body;

	private BigDecimal totalFee;

	private String extraParm;

	private java.util.Date createTime;

	private String tradeStatus;

	private String paymentMethod;

	private java.util.Date paymentTime;

	private String outTradeNo;

	private java.util.Date closeTime;

	private String refundStatus;

	private java.util.Date refundtime;

	private String payerAcc;

	private String notifyUrl;

	private String returnUrl;

	/**
	 * 设置支付订单编号
	 *
	 * @param payNo 支付订单编号
	 */
	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	/**
	 * 获取支付订单编号
	 *
	 * @return payNo 支付订单编号
	 */
	public String getPayNo() {
		return this.payNo;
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
	 * 设置租户id
	 *
	 * @param tenantId 租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取租户id
	 *
	 * @return tenantId 租户id
	 */
	public Integer getTenantId() {
		return this.tenantId;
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
	 * 设置商品名称
	 *
	 * @param subject 商品名称
	 */
	public void setSubject(String subject) {
		this.subject = subject;
	}

	/**
	 * 获取商品名称
	 *
	 * @return subject 商品名称
	 */
	public String getSubject() {
		return this.subject;
	}

	/**
	 * 设置详细描述
	 *
	 * @param body 详细描述
	 */
	public void setBody(String body) {
		this.body = body;
	}

	/**
	 * 获取详细描述
	 *
	 * @return body 详细描述
	 */
	public String getBody() {
		return this.body;
	}

	/**
	 * 设置交易金额
	 *
	 * @param totalFee 交易金额
	 */
	public void setTotalFee(BigDecimal totalFee) {
		this.totalFee = totalFee;
	}

	/**
	 * 获取交易金额
	 *
	 * @return totalFee 交易金额
	 */
	public BigDecimal getTotalFee() {
		return this.totalFee;
	}

	/**
	 * 设置附加参数，原样返回
	 *
	 * @param extraParm 附加参数，原样返回
	 */
	public void setExtraParm(String extraParm) {
		this.extraParm = extraParm;
	}

	/**
	 * 获取附加参数，原样返回
	 *
	 * @return extraParm 附加参数，原样返回
	 */
	public String getExtraParm() {
		return this.extraParm;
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
	 * 设置交易状态
	 *
	 * @param tradeStatus 交易状态
	 */
	public void setTradeStatus(String tradeStatus) {
		this.tradeStatus = tradeStatus;
	}

	/**
	 * 获取交易状态
	 *
	 * @return tradeStatus 交易状态
	 */
	public String getTradeStatus() {
		return this.tradeStatus;
	}

	/**
	 * 设置支付方式
	 *
	 * @param paymentMethod 支付方式
	 */
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	/**
	 * 获取支付方式
	 *
	 * @return paymentMethod 支付方式
	 */
	public String getPaymentMethod() {
		return this.paymentMethod;
	}

	/**
	 * 设置付款时间，以第三方交易时间为准
	 *
	 * @param paymentTime 付款时间，以第三方交易时间为准
	 */
	public void setPaymentTime(java.util.Date paymentTime) {
		this.paymentTime = paymentTime;
	}

	/**
	 * 获取付款时间，以第三方交易时间为准
	 *
	 * @return paymentTime 付款时间，以第三方交易时间为准
	 */
	public java.util.Date getPaymentTime() {
		return this.paymentTime;
	}

	/**
	 * 设置第三方支付交易号
	 *
	 * @param outTradeNo 第三方支付交易号
	 */
	public void setOutTradeNo(String outTradeNo) {
		this.outTradeNo = outTradeNo;
	}

	/**
	 * 获取第三方支付交易号
	 *
	 * @return outTradeNo 第三方支付交易号
	 */
	public String getOutTradeNo() {
		return this.outTradeNo;
	}

	/**
	 * 设置关闭时间
	 *
	 * @param closeTime 关闭时间
	 */
	public void setCloseTime(java.util.Date closeTime) {
		this.closeTime = closeTime;
	}

	/**
	 * 获取关闭时间
	 *
	 * @return closeTime 关闭时间
	 */
	public java.util.Date getCloseTime() {
		return this.closeTime;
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
	 * 设置退款时间
	 *
	 * @param refundtime 退款时间
	 */
	public void setRefundtime(java.util.Date refundtime) {
		this.refundtime = refundtime;
	}

	/**
	 * 获取退款时间
	 *
	 * @return refundtime 退款时间
	 */
	public java.util.Date getRefundtime() {
		return this.refundtime;
	}

	/**
	 * 设置付款人账号 支付宝id或银行账号
	 *
	 * @param payerAcc 付款人账号 支付宝id或银行账号
	 */
	public void setPayerAcc(String payerAcc) {
		this.payerAcc = payerAcc;
	}

	/**
	 * 获取付款人账号 支付宝id或银行账号
	 *
	 * @return payerAcc 付款人账号 支付宝id或银行账号
	 */
	public String getPayerAcc() {
		return this.payerAcc;
	}

	/**
	 * 
	 * 获取 异步通知URL
	 *
	 * @return
	 */
	public String getNotifyUrl() {
		return notifyUrl;
	}

	/**
	 * 
	 * 设置 异步通知URL
	 *
	 * @param notifyUrl 异步通知URL
	 */
	public void setNotifyUrl(String notifyUrl) {
		this.notifyUrl = notifyUrl;
	}

	/**
	 * 
	 * 获取 同步通知页面URL
	 *
	 * @return
	 */
	public String getReturnUrl() {
		return returnUrl;
	}

	/**
	 * 
	 * 设置 通知页面URL
	 *
	 * @param returnUrl 通知页面URL
	 */
	public void setReturnUrl(String returnUrl) {
		this.returnUrl = returnUrl;
	}

}
