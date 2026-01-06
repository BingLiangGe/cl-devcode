/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.report.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 费用表实体。格式要修改
 * 
 * @author infi.wang
 */
public class Fee extends AbstractStaticEntity {
	private Integer feeId;

	private String feeName;

	/**
	 * 获取费用id
	 *
	 * @return feeId 费用id
	 */
	public Integer getFeeId() {
		return feeId;
	}

	/**
	 * 设置费用id
	 *
	 * @param feeId 费用id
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
}
