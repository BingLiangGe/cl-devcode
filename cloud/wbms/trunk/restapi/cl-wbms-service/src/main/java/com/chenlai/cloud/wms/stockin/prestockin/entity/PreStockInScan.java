/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.prestockin.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * PDA收货扫描类
 *
 * @author Bill Xu
 */
public class PreStockInScan extends AbstractStaticEntity {

	private Integer tenantId;

	private String branchCode;

	private Integer orderId;

	private Integer goodsId;

	private Integer customerId;

	private int quantity;

	private String deviceNo;

	private Integer operatorId;

	private Date operatorTime;

	private String goodsNo;

	/**
	 * 
	 * 货物编号
	 *
	 * @return
	 */
	public String getGoodsNo() {
		return goodsNo;
	}

	/**
	 * 
	 * 货物编号
	 *
	 * @param goodsNo
	 */
	public void setGoodsNo(String goodsNo) {
		this.goodsNo = goodsNo;
	}

	/**
	 * 
	 * 租户ID
	 *
	 * @return
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 
	 * 租户ID
	 *
	 * @param tenantId
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 
	 * 所属网点
	 *
	 * @return
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 
	 * 所属网点
	 *
	 * @param branchCode
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 
	 * 订单ID
	 *
	 * @return
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 
	 * 订单ID
	 *
	 * @param orderId
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	/**
	 * 
	 * 客户ID
	 *
	 * @return
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 
	 * 客户ID
	 *
	 * @param customerId
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 
	 * 货物ID
	 *
	 * @return
	 */
	public Integer getGoodsId() {
		return goodsId;
	}

	/**
	 * 
	 * 货物ID
	 *
	 * @param goodsId
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 
	 * 设备编号
	 *
	 * @return
	 */
	public String getDeviceNo() {
		return deviceNo;
	}

	/**
	 * 
	 * 设备编号
	 *
	 * @param deviceNo
	 */
	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}

	/**
	 * 
	 * 数量
	 *
	 * @return
	 */
	public int getQuantity() {
		return quantity;
	}

	/**
	 * 
	 * 数量
	 *
	 * @param quantity
	 */
	public void setQuantity(int quantity) {
		this.quantity = quantity == 0 ? 1 : quantity;
	}

	/**
	 * 
	 * 操作员
	 *
	 * @return
	 */
	public Integer getOperatorId() {
		return operatorId;
	}

	/**
	 * 
	 * 操作员
	 *
	 * @param operator
	 */
	public void setOperatorId(Integer operator) {
		this.operatorId = operator;
	}

	/**
	 * 
	 * 操作时间
	 *
	 * @return
	 */
	public Date getOperatorTime() {
		return operatorTime;
	}

	/**
	 * 
	 * 操作时间
	 *
	 * @param operatorTime
	 */
	public void setOperatorTime(Date operatorTime) {
		this.operatorTime = operatorTime;
	}

	@Override
	public String toString() {
		return "PreStockInScan [tenantId=" + tenantId + ", branchCode=" + branchCode + ", orderId=" + orderId + ", goodsId=" + goodsId
				+ ", customerId=" + customerId + ", quantity=" + quantity + ", deviceNo=" + deviceNo + ", operatorId=" + operatorId
				+ ", operatorTime=" + operatorTime + "]";
	}

}
