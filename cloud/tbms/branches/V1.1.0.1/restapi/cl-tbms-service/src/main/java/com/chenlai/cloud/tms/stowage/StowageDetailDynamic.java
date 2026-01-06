/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 配载运单表动态实体类
 * 
 * @author infi.wang
 */
public class StowageDetailDynamic extends DynamicEntity {
	private static final long serialVersionUID = -6907038093895776248L;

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
	 * 获取运单号
	 *
	 * @return getValue("waybillNo 运单号
	 */
	public String getWaybillNo() {
		return getValue("waybillNo");
	}

	/**
	 * 设置运单号
	 * 
	 * @param waybillNo 运单号
	 */
	public void setWaybillNo(String waybillNo) {
		this.setValue("waybillNo", waybillNo);
	}

	/**
	 * 获取拆件数
	 *
	 * @return getValue("subQuantity 拆件数
	 */
	public Integer getSubQuantity() {
		return getValue("subQuantity");
	}

	/**
	 * 设置拆件数
	 * 
	 * @param subQuantity 拆件数
	 */
	public void setSubQuantity(Integer subQuantity) {
		this.setValue("subQuantity", subQuantity);
	}

	/**
	 * 获取拆件体积
	 *
	 * @return getValue("subVolume 拆件体积
	 */
	public String getSubVolume() {
		return getValue("subVolume");
	}

	/**
	 * 设置拆件体积
	 * 
	 * @param subVolume 拆件体积
	 */
	public void setSubVolume(String subVolume) {
		this.setValue("subVolume", subVolume);
	}

	/**
	 * 获取拆件重量
	 *
	 * @return getValue("subWeight 拆件重量
	 */
	public String getSubWeight() {
		return getValue("subWeight");
	}

	/**
	 * 设置拆件重量
	 * 
	 * @param subWeight 拆件重量
	 */
	public void setSubWeight(String subWeight) {
		this.setValue("subWeight", subWeight);
	}

	/**
	 * 获取单位体积
	 *
	 * @return unitOfVolume 单位体积
	 */
	public double getUnitOfVolume() {
		return getValue("unitOfVolume");
	}

	/**
	 * 设置单位体积
	 *
	 * @param unitOfVolume 单位体积
	 */
	public void setUnitOfVolume(double unitOfVolume) {
		this.setValue("unitOfVolume", unitOfVolume);
	}

	/**
	 * 获取单位重量
	 *
	 * @return unitOfWeight 单位重量
	 */
	public double getUnitOfWeight() {
		return getValue("unitOfWeight");
	}

	/**
	 * 设置单位重量
	 *
	 * @param unitOfWeight 单位重量
	 */
	public void setUnitOfWeight(double unitOfWeight) {
		this.setValue("unitOfWeight", unitOfWeight);
	}

	/**
	 * 获取可用数量
	 *
	 * @return permissionQuantity 可用数量
	 */
	public Integer getPermissionQuantity() {
		return getValue("permissionQuantity");
	}

	/**
	 * 设置可用数量
	 *
	 * @param permissionQuantity 可用数量
	 */
	public void setPermissionQuantity(Integer permissionQuantity) {
		this.setValue("permissionQuantity", permissionQuantity);
	}

	/**
	 * 获取可用体积
	 *
	 * @return permissionVolume 可用体积
	 */
	public double getPermissionVolume() {
		return getValue("permissionVolume");
	}

	/**
	 * 设置可用体积
	 *
	 * @param permissionVolume 可用体积
	 */
	public void setPermissionVolume(double permissionVolume) {
		this.setValue("permissionVolume", permissionVolume);
	}

	/**
	 * 获取可用重量
	 *
	 * @return permissionWeight 可用重量
	 */
	public double getPermissionWeight() {
		return getValue("permissionWeight");
	}

	/**
	 * 设置可用重量
	 *
	 * @param permissionWeight 可用重量
	 */
	public void setPermissionWeight(double permissionWeight) {
		this.setValue("permissionWeight", permissionWeight);
	}

	/**
	 * 获取辅助计算的数量
	 *
	 * @return subsidiaryQuantity 辅助计算的数量
	 */
	public Integer getSubsidiaryQuantity() {
		return getValue("subsidiaryQuantity");
	}

	/**
	 * 设置辅助计算的数量
	 *
	 * @param subsidiaryQuantity 辅助计算的数量
	 */
	public void setSubsidiaryQuantity(Integer subsidiaryQuantity) {
		this.setValue("subsidiaryQuantity", subsidiaryQuantity);
	}

	/**
	 * 获取这件货物在本配载单号中是否已经配载过
	 *
	 * @return isStowed 这件货物在本配载单号中是否已经配载过
	 */
	public Integer getIsStowed() {
		return getValue("isStowed");
	}

	/**
	 * 设置这件货物在本配载单号中是否已经配载过
	 *
	 * @param isStowed 这件货物在本配载单号中是否已经配载过
	 */
	public void setIsStowed(Integer isStowed) {
		this.setValue("isStowed", isStowed);
	}
}
