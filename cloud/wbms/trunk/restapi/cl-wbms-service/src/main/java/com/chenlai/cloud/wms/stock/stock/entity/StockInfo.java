/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.entity;

/**
 * 库位信息表
 * 
 * @author swing.luo
 */
public class StockInfo {

	private Integer stockInfoId;

	private Integer tenantId;

	private Integer customerId;

	private String branchCode;

	private String warehouseCode;

	private Double volume;

	private Double volumeIn;

	private Integer quantity;

	/**
	 * 设置库位信息id
	 *
	 * @param stockInfoId 库位信息id
	 */
	public void setStockInfoId(Integer stockInfoId) {
		this.stockInfoId = stockInfoId;
	}

	/**
	 * 获取库位信息id
	 *
	 * @return stockInfoId 库位信息id
	 */
	public Integer getStockInfoId() {
		return this.stockInfoId;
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
	 * 获取租户id
	 *
	 * @return tenantId 租户id
	 */
	public Integer getTenantId() {
		return this.tenantId;
	}

	/**
	 * 设置委托客户
	 *
	 * @param customerId 委托客户
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 获取委托客户
	 *
	 * @return customerId 委托客户
	 */
	public Integer getCustomerId() {
		return this.customerId;
	}

	/**
	 * 设置所属仓库
	 *
	 * @param branchCode 所属仓库
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取所属仓库
	 *
	 * @return branchCode 所属仓库
	 */
	public String getBranchCode() {
		return this.branchCode;
	}

	/**
	 * 设置库位编码
	 *
	 * @param warehouseCode 库位编码
	 */
	public void setWarehouseCode(String warehouseCode) {
		this.warehouseCode = warehouseCode;
	}

	/**
	 * 获取库位编码
	 *
	 * @return warehouseCode 库位编码
	 */
	public String getWarehouseCode() {
		return this.warehouseCode;
	}

	/**
	 * 设置库位体积
	 *
	 * @param volume 库位体积
	 */
	public void setVolume(Double volume) {
		this.volume = volume;
	}

	/**
	 * 获取库位体积
	 *
	 * @return volume 库位体积
	 */
	public Double getVolume() {
		return this.volume;
	}

	/**
	 * 设置剩余体积
	 *
	 * @param volumeIn 剩余体积
	 */
	public void setVolumeIn(Double volumeIn) {
		this.volumeIn = volumeIn;
	}

	/**
	 * 获取剩余体积
	 *
	 * @return volumeIn 剩余体积
	 */
	public Double getVolumeIn() {
		return this.volumeIn;
	}

	/**
	 * 设置库位存放货物数量
	 *
	 * @param quantity 库位存放货物数量
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取库位存放货物数量
	 *
	 * @return quantity 库位存放货物数量
	 */
	public Integer getQuantity() {
		return this.quantity;
	}

}
