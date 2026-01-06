/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.destination;

import com.chenlai.cloud.ems.entity.AbstractStaticEntity;

/**
 * 目的地实体类
 * 
 * @auther piano.pi
 */
public class Destination extends AbstractStaticEntity {

	/**
	 * 目的地ID
	 */
	private Integer destinationId;

	/**
	 * 目的地code
	 */
	private String destinationCode;

	/**
	 * 目的地名称
	 */
	private String destinationName;

	/**
	 * 租户ID
	 */
	private Integer tenantId;

	/**
	 * 
	 */
	private Integer siteId;

	/**
	 * 省
	 */
	private String province;

	/**
	 * 城市
	 */
	private String city;

	/**
	 * 网点名称
	 */
	private String siteName;

	/**
	 * 机构（租户）名称
	 */
	private String tenantName;

	public Integer getDestinationId() {
		return destinationId;
	}

	public void setDestinationId(Integer destinationId) {
		this.destinationId = destinationId;
	}

	public String getDestinationCode() {
		return destinationCode;
	}

	public void setDestinationCode(String destinationCode) {
		this.destinationCode = destinationCode;
	}

	public String getDestinationName() {
		return destinationName;
	}

	public void setDestinationName(String destinationName) {
		this.destinationName = destinationName;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public Integer getSiteId() {
		return siteId;
	}

	public void setSiteId(Integer siteId) {
		this.siteId = siteId;
	}

	public String getProvince() {
		return province;
	}

	public void setProvince(String province) {
		this.province = province;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public String getTenantName() {
		return tenantName;
	}

	public void setTenantName(String tenantName) {
		this.tenantName = tenantName;
	}

}
