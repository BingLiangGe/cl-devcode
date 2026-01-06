/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 出货订单费用
 * 
 * @author swing.luo
 */
public class StockOutOrderFee extends AbstractStaticEntity {

	private Integer tenantId;

	private Integer orderId;

	private Integer feeId;

	private Double amount;

	/**
	 * 获取租户id
	 *
	 * @return tenantId 租户id
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantId 租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取出货订单id
	 *
	 * @return orderId 出货订单id
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 设置出货订单id
	 *
	 * @param orderId 出货订单id
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	/**
	 * 获取出货费用id
	 *
	 * @return feeId 出货费用id
	 */
	public Integer getFeeId() {
		return feeId;
	}

	/**
	 * 设置出货费用id
	 *
	 * @param feeId 出货费用id
	 */
	public void setFeeId(Integer feeId) {
		this.feeId = feeId;
	}

	/**
	 * 获取费用金额
	 *
	 * @return amount 费用金额
	 */
	public Double getAmount() {
		return amount;
	}

	/**
	 * 设置费用金额
	 *
	 * @param amount 费用金额
	 */
	public void setAmount(Double amount) {
		this.amount = amount;
	}
}
