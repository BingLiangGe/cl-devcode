/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 预配载货物子明细静态实体机交互类
 * 
 * @author Summer.Wu
 */
public class PreStowageSubDetail extends AbstractStaticEntity {

	private static final long serialVersionUID = -2356323652445824992L;

	private Integer tenantId;

	private String preStowageNo;

	private String wayBillNo;

	private Integer billDetailId;

	private Integer quantity;

	private Double volume;

	private Double weight;

	private String stockBranchCode;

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
	 * 获取配载单号
	 *
	 * @return preStowageNo 配载单号
	 */
	public String getPreStowageNo() {
		return preStowageNo;
	}

	/**
	 * 设置配载单号
	 *
	 * @param preStowageNo 配载单号
	 */
	public void setPreStowageNo(String preStowageNo) {
		this.preStowageNo = preStowageNo;
	}

	/**
	 * 获取运单编号
	 *
	 * @return wayBillNo 运单编号
	 */
	public String getWayBillNo() {
		return wayBillNo;
	}

	/**
	 * 设置运单编号
	 * 
	 * @param wayBillNo 运单编号
	 */
	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}

	/**
	 * 获取运单明细ID
	 *
	 * @return billDetailId 运单明细ID
	 */
	public Integer getBillDetailId() {
		return billDetailId;
	}

	/**
	 * 设置运单明细ID
	 * 
	 * @param billDetailId 运单明细ID
	 */
	public void setBillDetailId(Integer billDetailId) {
		this.billDetailId = billDetailId;
	}

	/**
	 * 获取拆件数
	 *
	 * @return quantity 拆件数
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置拆件数
	 * 
	 * @param quantity 拆件数
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取拆件体积
	 *
	 * @return volume 拆件体积
	 */
	public Double getVolume() {
		return volume;
	}

	/**
	 * 设置拆件体积
	 * 
	 * @param volume 拆件体积
	 */
	public void setVolume(Double volume) {
		this.volume = volume;
	}

	/**
	 * 获取拆件重量
	 *
	 * @return weight 拆件重量
	 */
	public Double getWeight() {
		return weight;
	}

	/**
	 * 设置拆件重量
	 * 
	 * @param weight 拆件重量
	 */
	public void setWeight(Double weight) {
		this.weight = weight;
	}

	/**
	 * 获取库存网点（更新时候用）
	 *
	 * @return stockBranchCode 库存网点（更新时候用）
	 */
	public String getStockBranchCode() {
		return stockBranchCode;
	}

	/**
	 * 设置库存网点（更新时候用）
	 * 
	 * @param stockBranchCode 库存网点（更新时候用）
	 */
	public void setStockBranchCode(String stockBranchCode) {
		this.stockBranchCode = stockBranchCode;
	}

}
