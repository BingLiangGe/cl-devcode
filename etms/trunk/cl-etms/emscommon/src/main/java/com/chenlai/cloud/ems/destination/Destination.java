/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.destination;

import java.util.Date;

import com.alibaba.fastjson.annotation.JSONField;
import com.chenlai.cloud.ems.basicdata.BasicCacheBiz;

/**
 * 目的地实体类
 * 
 * @auther piano.pi
 */
public class Destination extends BasicCacheBiz {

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
	private String siteCode;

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

	/**
	 * 最大到付金额
	 */
	private Double arriveMoney;

	/**
	 * 最大代收金额
	 */
	private Double goodsMax;

	/**
	 * 可否代签货单,1:是,0:否
	 */
	private Integer signbills;

	/**
	 * 最后修改时间
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date modifyTime;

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

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public Double getArriveMoney() {
		return arriveMoney;
	}

	public void setArriveMoney(Double arriveMoney) {
		this.arriveMoney = arriveMoney;
	}

	public Double getGoodsMax() {
		return goodsMax;
	}

	public void setGoodsMax(Double goodsMax) {
		this.goodsMax = goodsMax;
	}

	public Integer getSignbills() {
		return signbills;
	}

	public void setSignbills(Integer signbills) {
		this.signbills = signbills;
	}

	public Date getModifyTime() {
		return modifyTime;
	}

	public void setModifyTime(Date modifyTime) {
		this.modifyTime = modifyTime;
	}

}
