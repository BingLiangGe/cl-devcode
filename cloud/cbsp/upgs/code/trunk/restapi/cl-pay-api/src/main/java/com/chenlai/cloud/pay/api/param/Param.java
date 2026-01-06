/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.api.param;

import java.io.Serializable;
import java.util.Map;

/**
 * 支付订单参数
 * 
 * @author swing.luo
 */
public abstract class Param implements Serializable {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 * 将所有参数转换成Map对象
	 *
	 * @return
	 */
	public abstract Map<String, String> toMap();

	private String sign;

	/**
	 * 
	 * 获取签名
	 *
	 * @return 签名
	 */
	public String getSign() {
		return sign;
	}

	/**
	 * 
	 * 设置签名
	 *
	 * @param sign 签名
	 */
	public void setSign(String sign) {
		this.sign = sign;
	}

}
