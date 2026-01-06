/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.api.entity;

import java.io.Serializable;

/**
 * 支付结果信息对象，用于批量查询支付结果
 * 
 * @author swing.luo
 */
public class PayInfo implements Serializable {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	private String productCode;

	private Integer tenantId;

	private String businessNo;

	private String subject;

	private String body;

	private String totalFee;

	private String extraParm;

	private String paymentMethod;

	private java.util.Date paymentTime;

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
	 * 设置交易金额, 单位为RMB-Yuan。取值范围为[0.01，100000000.00]，精确到小数点后两位。
	 *
	 * @param totalFee 交易金额
	 */
	public void setTotalFee(String totalFee) {
		this.totalFee = totalFee;
	}

	/**
	 * 获取交易金额 ，单位为RMB-Yuan。取值范围为[0.01，100000000.00]，精确到小数点后两位。
	 *
	 * @return totalFee 交易金额
	 */
	public String getTotalFee() {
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

}
