/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.site;

import java.util.Date;

import com.alibaba.fastjson.annotation.JSONField;
import com.chenlai.cloud.ems.basicdata.BasicCacheBiz;

/**
 * 
 *
 */
public class Site extends BasicCacheBiz {

	private Integer siteId;

	/**
	 * 租户id
	 */
	private Integer tenantId;

	/**
	 * 网点编号
	 */
	private String siteCode;

	/**
	 * 网点名称
	 */
	private String siteName;

	/**
	 * 省
	 */
	private String province;

	/**
	 * 市
	 */
	private String city;

	/**
	 * 备注
	 */
	private String remark;

	/**
	 * 网点状态
	 */
	private String status;

	/**
	 * 所属网点
	 */
	private String parentSiteName;

	/**
	 * 机构名称
	 */
	private String tenantName;

	/**
	 * 更新时间
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date updateTime;

	/**
	 * 所属网点
	 */
	private String parentsiteCode;

	/**
	 * 财务中心
	 */
	private String payCenter;

	public String getParentsiteCode() {
		return parentsiteCode;
	}

	public void setParentsiteCode(String parentsiteCode) {
		this.parentsiteCode = parentsiteCode;
	}

	public String getTenantName() {
		return tenantName;
	}

	public void setTenantName(String tenantName) {
		this.tenantName = tenantName;
	}

	public String getParentSiteName() {
		return parentSiteName;
	}

	public void setParentSiteName(String parentSiteName) {
		this.parentSiteName = parentSiteName;
	}

	public Date getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	public Integer getSiteId() {
		return siteId;
	}

	public void setSiteId(Integer siteId) {
		this.siteId = siteId;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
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

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPayCenter() {
		return payCenter;
	}

	public void setPayCenter(String payCenter) {
		this.payCenter = payCenter;
	}

}
