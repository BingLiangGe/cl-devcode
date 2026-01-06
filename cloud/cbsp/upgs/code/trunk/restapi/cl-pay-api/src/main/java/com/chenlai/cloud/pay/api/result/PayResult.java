/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.api.result;

/**
 * 支付结果
 * 
 * @author swing.luo
 */
public class PayResult extends Result implements java.io.Serializable {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	private String payNo;

	/**
	 * 
	 * 获取支付订单号
	 *
	 * @return 支付订单号
	 */
	public String getPayNo() {
		return payNo;
	}

	/**
	 * 
	 * 设置支付订单号
	 *
	 * @param payNo 支付订单号
	 */
	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

}
