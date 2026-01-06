/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.api.result;

import java.util.List;

import com.chenlai.cloud.pay.api.entity.RefundInfo;

/**
 * 批量查询退款结果
 * 
 * @author swing.luo
 */
public class RefundListResult extends Result implements java.io.Serializable {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	private List<RefundInfo> results;

	public List<RefundInfo> getResults() {
		return results;
	}

	public void setResults(List<RefundInfo> results) {
		this.results = results;
	}

}
