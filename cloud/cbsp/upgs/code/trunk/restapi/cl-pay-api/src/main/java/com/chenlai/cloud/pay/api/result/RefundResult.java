/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.api.result;

/**
 * 创建退款订单结果
 * 
 * @author swing.luo
 */
public class RefundResult extends Result implements java.io.Serializable {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	private String refundNo;

	/**
	 * 
	 * 获取支付订单号
	 *
	 * @return 退款订单号
	 */
	public String getRefundNo() {
		return refundNo;
	}

	/**
	 * 
	 * 设置退款订单号
	 *
	 * @param refundNo 退款订单号
	 */
	public void setRefundNo(String refundNo) {
		this.refundNo = refundNo;
	}

}
