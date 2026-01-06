/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.destination;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 目的地实体类
 * 
 * @author Summer.Wu
 */
public class Destination extends AbstractStaticEntity {
	private Integer tenantId;

	private String destinationCode;

	private String destinationName;

	private String branchCode;

	private String province;

	private String city;

	private String remark;

	private String areaCode;

	private String areaName;

	private String parentArea;

	private String areaLevel;

	/**
	 * 获取区域编码
	 *
	 * @return areaCode 区域编码
	 */
	public String getAreaCode() {
		return areaCode;
	}

	/**
	 * 设置区域编码
	 *
	 * @param areaCode 区域编码
	 */
	public void setAreaCode(String areaCode) {
		this.areaCode = areaCode;
	}

	/**
	 * 获取区域名称
	 *
	 * @return areaName 区域名称
	 */
	public String getAreaName() {
		return areaName;
	}

	/**
	 * 设置区域名称
	 *
	 * @param areaName 区域名称
	 */
	public void setAreaName(String areaName) {
		this.areaName = areaName;
	}

	/**
	 * 获取上级区域
	 *
	 * @return parentArea 上级区域
	 */
	public String getParentArea() {
		return parentArea;
	}

	/**
	 * 设置上级区域
	 *
	 * @param parentArea 上级区域
	 */
	public void setParentArea(String parentArea) {
		this.parentArea = parentArea;
	}

	/**
	 * 获取区域等级
	 *
	 * @return areaLevel 区域等级
	 */
	public String getAreaLevel() {
		return areaLevel;
	}

	/**
	 * 设置区域等级
	 *
	 * @param areaLevel 区域等级
	 */
	public void setAreaLevel(String areaLevel) {
		this.areaLevel = areaLevel;
	}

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
	 * 获取目的地编号
	 *
	 * @return destinationCode 目的地编号
	 */
	public String getDestinationCode() {
		return destinationCode;
	}

	/**
	 * 设置目的地编号
	 *
	 * @param destinationCode 目的地编号
	 */
	public void setDestinationCode(String destinationCode) {
		this.destinationCode = destinationCode;
	}

	/**
	 * 获取目的地名称
	 *
	 * @return destinationName 目的地名称
	 */
	public String getDestinationName() {
		return destinationName;
	}

	/**
	 * 设置目的地名称
	 *
	 * @param destinationName 目的地名称
	 */
	public void setDestinationName(String destinationName) {
		this.destinationName = destinationName;
	}

	/**
	 * 获取网点编号
	 *
	 * @return branchCode 网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置网点编号
	 *
	 * @param branchCode 网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取所在省
	 *
	 * @return province 所在省
	 */
	public String getProvince() {
		return province;
	}

	/**
	 * 设置所在省
	 *
	 * @param province 所在省
	 */
	public void setProvince(String province) {
		this.province = province;
	}

	/**
	 * 获取所在市
	 *
	 * @return city 所在市
	 */
	public String getCity() {
		return city;
	}

	/**
	 * 设置所在市
	 *
	 * @param city 所在市
	 */
	public void setCity(String city) {
		this.city = city;
	}

	/**
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置备注
	 *
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

}
