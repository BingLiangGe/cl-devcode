/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.routepaystatistics;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 干线费统计实体
 * 
 * @author arvin.yang
 */
public class FinRoutePayableStatistics extends AbstractStaticEntity {

	private static final long serialVersionUID = -4854478995377497279L;

	private Double total;

	private String createTime;

	private Integer feeId;

	private String feeName;

	/**
	 * 获取该项费用的总支付
	 *
	 * @return total 该项费用的总支付
	 */
	public Double getTotal() {
		return total;
	}

	/**
	 * 设置该项费用的总支付
	 *
	 * @param total 该项费用的总支付
	 */
	public void setTotal(Double total) {
		this.total = total;
	}

	/**
	 * 获取统计时间
	 *
	 * @return createTime 统计时间
	 */
	public String getCreateTime() {
		return createTime;
	}

	/**
	 * 设置统计时间
	 *
	 * @param createTime 统计时间
	 */
	public void setCreateTime(String createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取费用Id
	 *
	 * @return feeId 费用Id
	 */
	public Integer getFeeId() {
		return feeId;
	}

	/**
	 * 设置费用Id
	 *
	 * @param feeId 费用Id
	 */
	public void setFeeId(Integer feeId) {
		this.feeId = feeId;
	}

	/**
	 * 获取费用名称
	 *
	 * @return feeName 费用名称
	 */
	public String getFeeName() {
		return feeName;
	}

	/**
	 * 设置费用名称
	 *
	 * @param feeName 费用名称
	 */
	public void setFeeName(String feeName) {
		this.feeName = feeName;
	}

}
