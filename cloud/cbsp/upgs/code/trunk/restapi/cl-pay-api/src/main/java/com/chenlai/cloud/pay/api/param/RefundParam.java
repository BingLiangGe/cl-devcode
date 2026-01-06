/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.api.param;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * 退款订单参数
 * 
 * @author swing.luo
 */
public class RefundParam extends Param implements Serializable {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	private String productCode;

	private String businessNo;

	private String payNo;

	private String refundFee;

	private String refundReason;

	private String extraParm;

	private String notifyUrl;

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
	public void setRefundFee(String refundFee) {
		this.refundFee = refundFee;
	}

	/**
	 * 获取退款金额
	 *
	 * @return refundFee 退款金额
	 */
	public String getRefundFee() {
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
	 * 
	 * 获取 服务器异步通知页面路径
	 *
	 * @return
	 */
	public String getNotifyUrl() {
		return notifyUrl;
	}

	/**
	 * 
	 * 设置 服务器异步通知页面路径
	 *
	 * @param notifyUrl 服务器异步通知页面路径
	 */
	public void setNotifyUrl(String notifyUrl) {
		this.notifyUrl = notifyUrl;
	}

	@Override
	public Map<String, String> toMap() {
		Map<String, String> result = new HashMap<String, String>();
		result.put("productCode", productCode);
		result.put("businessNo", businessNo);
		result.put("payNo", payNo);
		result.put("refundFee", refundFee);
		result.put("refundReason", refundReason);
		result.put("extraParm", extraParm);
		result.put("notifyUrl", notifyUrl);
		return result;
	}

}
