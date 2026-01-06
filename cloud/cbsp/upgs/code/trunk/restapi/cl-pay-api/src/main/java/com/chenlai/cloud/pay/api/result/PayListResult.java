/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.api.result;

import java.util.List;

import com.chenlai.cloud.pay.api.entity.PayInfo;

/**
 * 批量查询支付结果
 * 
 * @author swing.luo
 */
public class PayListResult extends Result implements java.io.Serializable {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	private List<PayInfo> results;

	public List<PayInfo> getResults() {
		return results;
	}

	public void setResults(List<PayInfo> results) {
		this.results = results;
	}

}
