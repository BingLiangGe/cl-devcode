/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.site;

import java.util.Date;

import com.alibaba.fastjson.annotation.JSONField;
import com.chenlai.cloud.ems.entity.AbstractStaticEntity;

/**
 * 
 *
 */
public class Site extends AbstractStaticEntity {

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
	 * 派送区域
	 */
	private String deliveryResion;

	/**
	 * 网点负责人
	 */
	private String principal;

	/**
	 * 联系电话
	 */
	private String phoneNo;

	/**
	 * 网点地址
	 */
	private String address;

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

	public String getDeliveryResion() {
		return deliveryResion;
	}

	public void setDeliveryResion(String deliveryResion) {
		this.deliveryResion = deliveryResion;
	}

	public String getPrincipal() {
		return principal;
	}

	public void setPrincipal(String principal) {
		this.principal = principal;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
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

}
