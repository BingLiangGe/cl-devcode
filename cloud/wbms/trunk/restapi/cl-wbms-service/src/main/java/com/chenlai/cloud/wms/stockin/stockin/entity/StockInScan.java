/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.stockin.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * PDA上架扫描类
 *
 * @author Bill Xu
 */
public class StockInScan extends AbstractStaticEntity {

	private Integer tenantId;

	private String branchCode;

	private Integer customerId;

	private Integer orderId;

	private String warehouseCode;

	private Integer goodsId;

	private int seqNo;

	private int quantity;

	private String deviceNo;

	private Integer operatorId;

	private Date operateTime;

	private String goodsNo;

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
	 * 库位编码
	 *
	 * @return
	 */
	public String getWarehouseCode() {
		return warehouseCode;
	}

	/**
	 * 
	 * 库位编码
	 *
	 * @param warehouseCode
	 */
	public void setWarehouseCode(String warehouseCode) {
		this.warehouseCode = warehouseCode;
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
	 * 顺序号
	 *
	 * @return
	 */
	public int getSeqNo() {
		return seqNo;
	}

	/**
	 * 
	 * 顺序号
	 *
	 * @param seqNo
	 */
	public void setSeqNo(int seqNo) {
		this.seqNo = seqNo;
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
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 
	 * 操作时间
	 *
	 * @param operateTime
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 *
	 * 货物编码
	 *
	 * @return
	 */
	public String getGoodsNo() {
		return goodsNo;
	}

	/**
	 *
	 * 货物编码
	 *
	 * @param goodsNo
	 */
	public void setGoodsNo(String goodsNo) {
		this.goodsNo = goodsNo;
	}

	@Override
	public String toString() {
		return "StockInScan [tenantId=" + tenantId + ", branchCode=" + branchCode + ", customerId=" + customerId + ", orderId=" + orderId
				+ ", warehouseCode=" + warehouseCode + ", goodsId=" + goodsId + ", seqNo=" + seqNo + ", quantity=" + quantity + ", deviceNo="
				+ deviceNo + ", operatorId=" + operatorId + ", operateTime=" + operateTime + ", goodsNo=" + goodsNo + "]";
	}

}
