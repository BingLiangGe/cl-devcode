/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.delivery.fee;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 送货登记费用明细
 * 
 * @author jerry.chen
 */
public class DeliveryFee extends AbstractStaticEntity {

	private static final long serialVersionUID = 3688949969655014347L;

	private Integer tenantId;

	private String deliveryNo;

	private Integer feeId;

	private double amount;

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取送货编号
	 *
	 * @return deliveryNo 送货编号
	 */
	public String getDeliveryNo() {
		return deliveryNo;
	}

	/**
	 * 设置送货编号
	 * 
	 * @param deliveryNo 送货编号
	 */
	public void setDeliveryno(String deliveryNo) {
		this.deliveryNo = deliveryNo;
	}

	/**
	 * 获取费用ID
	 *
	 * @return feeId 费用ID
	 */
	public Integer getFeeId() {
		return feeId;
	}

	/**
	 * 设置费用ID
	 * 
	 * @param feeid 费用ID
	 */
	public void setFeeId(Integer feeId) {
		this.feeId = feeId;
	}

	/**
	 * 获取金额
	 *
	 * @return amount 金额
	 */
	public double getAmount() {
		return amount;
	}

	/**
	 * 设置金额
	 * 
	 * @param amount 金额
	 */
	public void setAmount(double amount) {
		this.amount = amount;
	}

}
