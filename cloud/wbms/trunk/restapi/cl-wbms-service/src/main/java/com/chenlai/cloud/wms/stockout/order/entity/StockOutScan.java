/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 出货扫描
 *
 * @author Bill XU
 */
public class StockOutScan extends AbstractStaticEntity {

	private Integer orderId;

	private Integer tenantId;

	private String branchCode;

	private Integer goodsId;

	private String lotNo;

	private Integer quantity;

	private String deviceNo;

	private Integer operatorId;

	private Date operatorTime;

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
	 * 所属仓库
	 *
	 * @return
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 
	 * 所属仓库
	 *
	 * @param branchCode
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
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
	 * 批次号
	 *
	 * @return
	 */
	public String getLotNo() {
		return lotNo;
	}

	/**
	 * 
	 * 批次号
	 *
	 * @param lotNo
	 */
	public void setLotNo(String lotNo) {
		this.lotNo = lotNo;
	}

	/**
	 * 
	 * 数量
	 *
	 * @return
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 
	 * 数量
	 *
	 * @param quantity
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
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
	 * 操作员ID
	 *
	 * @return
	 */
	public Integer getOperatorId() {
		return operatorId;
	}

	/**
	 * 
	 * 操作员ID
	 *
	 * @param operatorId
	 */
	public void setOperatorId(Integer operatorId) {
		this.operatorId = operatorId;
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

}
