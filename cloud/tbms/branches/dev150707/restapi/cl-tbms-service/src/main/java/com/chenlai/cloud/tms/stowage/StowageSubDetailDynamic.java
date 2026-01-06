/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 配载货物明细动态实体类
 * 
 * @author infi.wang
 */
public class StowageSubDetailDynamic extends DynamicEntity {
	private static final long serialVersionUID = 8660309613129907059L;

	/**
	 * 获取运单明细编号：匹配货物明细\n
	 *
	 * @return getValue("billDetailId 运单明细编号：匹配货物明细\n
	 */
	public Integer getBillDetailId() {
		return getValue("billDetailId");
	}

	/**
	 * 设置运单明细编号：匹配货物明细\n
	 * 
	 * @param billDetailId 运单明细编号：匹配货物明细\n
	 */
	public void setBillDetailId(Integer billDetailId) {
		this.setValue("billDetailId", billDetailId);
	}

	/**
	 * 获取租户ID
	 *
	 * @return getValue("tenantId 租户ID
	 */
	public Integer getTenantId() {
		return getValue("tenantId");
	}

	/**
	 * 设置租户ID
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.setValue("tenantId", tenantId);
	}

	/**
	 * 获取配载单号
	 *
	 * @return getValue("stowageNo 配载单号
	 */
	public String getStowageNo() {
		return getValue("stowageNo");
	}

	/**
	 * 设置配载单号
	 * 
	 * @param stowageNo 配载单号
	 */
	public void setStowageNo(String stowageNo) {
		this.setValue("stowageNo", stowageNo);
	}

	/**
	 * 获取运单编号
	 *
	 * @return getValue("waybillNo 运单编号
	 */
	public String getWaybillNo() {
		return getValue("waybillNo");
	}

	/**
	 * 设置运单编号
	 * 
	 * @param waybillNo 运单编号
	 */
	public void setWaybillNo(String waybillNo) {
		this.setValue("waybillNo", waybillNo);
	}

	/**
	 * 获取quantity
	 *
	 * @return getValue("quantity quantity
	 */
	public Integer getSubQuantity() {
		return getValue("quantity");
	}

	/**
	 * 设置quantity
	 * 
	 * @param quantity quantity
	 */
	public void setSubQuantity(Integer quantity) {
		this.setValue("quantity", quantity);
	}

	/**
	 * 获取拆件体积
	 *
	 * @return getValue("volume 拆件体积
	 */
	public String getSubVolume() {
		return getValue("volume");
	}

	/**
	 * 设置拆件体积
	 * 
	 * @param volume 拆件体积
	 */
	public void setSubVolume(String volume) {
		this.setValue("volume", volume);
	}

	/**
	 * 获取拆件重量
	 *
	 * @return getValue("weight 拆件重量
	 */
	public String getSubWeight() {
		return getValue("weight");
	}

	/**
	 * 设置拆件重量
	 * 
	 * @param weight 拆件重量
	 */
	public void setSubWeight(String weight) {
		this.setValue("weight", weight);
	}

}
