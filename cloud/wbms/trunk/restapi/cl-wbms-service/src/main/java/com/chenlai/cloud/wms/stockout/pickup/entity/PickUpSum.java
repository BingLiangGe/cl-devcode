/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockout.pickup.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 拣货信息统计
 *
 * @author Bill XU
 */
public class PickUpSum extends AbstractStaticEntity {

	private Integer pickUpListId;

	private String pickListCode;

	private Integer tenantId;

	private String branchCode;

	private Integer customerId;

	private String customerCode;

	private String customerName;

	private Integer goodsId;

	private String goodsCode;

	private String goodsName;

	private Integer quantity;

	private Date pickUpDate;

	// @@check 缺失注释 - Tony
	public Integer getPickUpListId() {
		return pickUpListId;
	}

	public void setPickUpListId(Integer pickUpListId) {
		this.pickUpListId = pickUpListId;
	}

	public String getPickListCode() {
		return pickListCode;
	}

	public void setPickListCode(String pickListCode) {
		this.pickListCode = pickListCode;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public Integer getGoodsId() {
		return goodsId;
	}

	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	public String getGoodsCode() {
		return goodsCode;
	}

	public void setGoodsCode(String goodsCode) {
		this.goodsCode = goodsCode;
	}

	public String getGoodsName() {
		return goodsName;
	}

	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Date getPickUpDate() {
		return pickUpDate;
	}

	public void setPickUpDate(Date pickUpDate) {
		this.pickUpDate = pickUpDate;
	}

}
