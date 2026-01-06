/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 配载费用动态实体类
 * 
 * @author infi.wang
 */
public class StowageFee extends DynamicEntity {
	private static final long serialVersionUID = 831766332303833027L;

	/**
	 * 
	 * StowageFee Constructor.
	 *
	 */
	public StowageFee() {
		super();
	}

	/**
	 * 
	 * StowageFee Constructor.
	 *
	 * @param entity
	 */
	public StowageFee(IDynamicEntity entity) {
		super(entity);
	}

	/**
	 * 获取[tenantId]
	 *
	 * @return getValue("tenantId [tenantId]
	 */
	public Integer getTenantId() {
		return getValue("tenantId");
	}

	/**
	 * 设置[tenantId]
	 * 
	 * @param tenantId [tenantId]
	 */
	public void setTenantId(Integer tenantId) {
		this.setValue("tenantId", tenantId);
	}

	/**
	 * 获取[stowageNo]
	 *
	 * @return getValue("stowageNo [stowageNo]
	 */
	public String getStowageNo() {
		return getValue("stowageNo");
	}

	/**
	 * 设置[stowageNo]
	 * 
	 * @param stowageNo [stowageNo]
	 */
	public void setStowageNo(String stowageNo) {
		this.setValue("stowageNo", stowageNo);
	}

	/**
	 * 获取[feeId]
	 *
	 * @return getValue("feeId [feeId]
	 */
	public Integer getFeeId() {
		return getValue("feeId");
	}

	/**
	 * 设置[feeId]
	 * 
	 * @param feeId [feeId]
	 */
	public void setFeeId(Integer feeId) {
		this.setValue("feeId", feeId);
	}

	/**
	 * 获取[amount]
	 *
	 * @return getValue("amount [amount]
	 */
	public Double getAmount() {
		return getValue("amount");
	}

	/**
	 * 设置[amount]
	 * 
	 * @param amount [amount]
	 */
	public void setAmount(Double amount) {
		this.setValue("amount", amount);
	}

}
