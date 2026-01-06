/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.customer;

import java.util.Date;

import com.alibaba.fastjson.annotation.JSONField;
import com.chenlai.cloud.ems.basicdata.BasicCacheBiz;

/**
 * 客户实体对象
 * 
 * @auther infi.wang
 */
public class Customer extends BasicCacheBiz {
	/**
	 * 客户表id（自增长）
	 */
	private Integer customerId;

	/**
	 * 客户编号
	 */
	private String customerCode;

	/**
	 * 客户名称
	 */
	private String customerName;

	/**
	 * 公司编号
	 */
	private Integer tenantId;

	/**
	 * 公司名称
	 */
	private String tenantName;

	/**
	 * 网点id
	 */
	private Integer siteId;

	/**
	 * 网点编码
	 */
	private String siteCode;

	/**
	 * 网点名称
	 */
	private String siteName;

	/**
	 * 客户全称
	 */
	private String allName;

	/**
	 * 更新时间
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date updateTime;

	/**
	 * 状态
	 */
	private Integer status;

	/**
	 * 同步时间
	 */
	private Date synTime;

	/**
	 * 删除状态：默认0=不删除 1=删除
	 */
	private Integer deleteFlag;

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

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public String getTenantName() {
		return tenantName;
	}

	public void setTenantName(String tenantName) {
		this.tenantName = tenantName;
	}

	public Integer getSiteId() {
		return siteId;
	}

	public void setSiteId(Integer siteId) {
		this.siteId = siteId;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public Date getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public String getAllName() {
		return allName;
	}

	public void setAllName(String allName) {
		this.allName = allName;
	}

	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", customerCode=" + customerCode + ", customerName=" + customerName + ", tenantId=" + tenantId
				+ ", tenantName=" + tenantName + ", siteId=" + siteId + ", siteName=" + siteName + ", updateTime=" + updateTime + ", status="
				+ status + "]";
	}

	@Override
	public Date getSynTime() {
		return synTime;
	}

	@Override
	public void setSynTime(Date synTime) {
		this.synTime = synTime;
	}

	@Override
	public Integer getDeleteFlag() {
		return deleteFlag;
	}

	@Override
	public void setDeleteFlag(Integer deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

}
