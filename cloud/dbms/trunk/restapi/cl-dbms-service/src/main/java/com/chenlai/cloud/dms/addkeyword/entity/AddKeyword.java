/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.addkeyword.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 地址关键字库
 * 
 * @author swing.luo
 */
public class AddKeyword extends AbstractStaticEntity {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = -7726484899253698421L;

	private Integer keyId;

	private Integer tenantId;

	private String provinceCode;

	private String cityCode;

	private String districtCode;

	private String keyword1;

	private String keyword2;

	private String keyword3;

	private String keyword4;

	private String branchCode;

	private String destinationCode;

	/**
	 * 设置关键字ID
	 *
	 * @param keyId 关键字ID
	 */
	public void setKeyId(Integer keyId) {
		this.keyId = keyId;
	}

	/**
	 * 获取关键字ID
	 *
	 * @return keyId 关键字ID
	 */
	public Integer getKeyId() {
		return this.keyId;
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
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return this.tenantId;
	}

	/**
	 * 设置行政区域（省份市，直辖市，自治区）
	 *
	 * @param provinceCode 行政区域（省份市，直辖市，自治区）
	 */
	public void setProvinceCode(String provinceCode) {
		this.provinceCode = provinceCode;
	}

	/**
	 * 获取行政区域（省份市，直辖市，自治区）
	 *
	 * @return provinceCode 行政区域（省份市，直辖市，自治区）
	 */
	public String getProvinceCode() {
		return this.provinceCode;
	}

	/**
	 * 设置行政区域（县级市）
	 *
	 * @param cityCode 行政区域（县级市）
	 */
	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	/**
	 * 获取行政区域（县级市）
	 *
	 * @return cityCode 行政区域（县级市）
	 */
	public String getCityCode() {
		return this.cityCode;
	}

	/**
	 * 设置行政区域（县，区，地级市）
	 *
	 * @param districtCode 行政区域（县，区，地级市）
	 */
	public void setDistrictCode(String districtCode) {
		this.districtCode = districtCode;
	}

	/**
	 * 获取行政区域（县，区，地级市）
	 *
	 * @return districtCode 行政区域（县，区，地级市）
	 */
	public String getDistrictCode() {
		return this.districtCode;
	}

	/**
	 * 设置关键字1
	 *
	 * @param keyword1 关键字1
	 */
	public void setKeyword1(String keyword1) {
		this.keyword1 = keyword1;
	}

	/**
	 * 获取关键字1
	 *
	 * @return keyword1 关键字1
	 */
	public String getKeyword1() {
		return this.keyword1;
	}

	/**
	 * 设置关键字2
	 *
	 * @param keyword2 关键字2
	 */
	public void setKeyword2(String keyword2) {
		this.keyword2 = keyword2;
	}

	/**
	 * 获取关键字2
	 *
	 * @return keyword2 关键字2
	 */
	public String getKeyword2() {
		return this.keyword2;
	}

	/**
	 * 设置关键字3
	 *
	 * @param keyword3 关键字3
	 */
	public void setKeyword3(String keyword3) {
		this.keyword3 = keyword3;
	}

	/**
	 * 获取关键字3
	 *
	 * @return keyword3 关键字3
	 */
	public String getKeyword3() {
		return this.keyword3;
	}

	/**
	 * 设置关键字4
	 *
	 * @param keyword4 关键字4
	 */
	public void setKeyword4(String keyword4) {
		this.keyword4 = keyword4;
	}

	/**
	 * 获取关键字4
	 *
	 * @return keyword4 关键字4
	 */
	public String getKeyword4() {
		return this.keyword4;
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
	 * 获取网点编号
	 *
	 * @return branchCode 网点编号
	 */
	public String getBranchCode() {
		return this.branchCode;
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
	 * 获取目的地编号
	 *
	 * @return destinationCode 目的地编号
	 */
	public String getDestinationCode() {
		return this.destinationCode;
	}
}
