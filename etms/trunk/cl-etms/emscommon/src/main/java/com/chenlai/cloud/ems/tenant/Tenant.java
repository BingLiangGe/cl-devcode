/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.tenant;

import java.util.Date;

import com.alibaba.fastjson.annotation.JSONField;
import com.chenlai.cloud.ems.entity.AbstractStaticEntity;

/**
 * 租户实体类
 * 
 * @auther swing.luo
 */
public class Tenant extends AbstractStaticEntity {

	/**
	 * 租户id
	 */
	private Integer tenantId;

	/**
	 * 租户名称
	 */
	private String tenantName;

	/**
	 * 注册地址
	 */
	private String address;

	/**
	 * 开始合作日期 格式: yyyyMMdd
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date startDate;

	/**
	 * 终止合作日期 格式: yyyyMMdd
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date endDate;

	/**
	 * 合作状态
	 */
	private Integer status;

	/**
	 * App版本号
	 */
	private Integer appVersion;

	/**
	 * App下载链接
	 */
	private String appLink;

	/**
	 * 用户名
	 */
	private String userName;

	/**
	 * 密码
	 */
	private String password;

	/**
	 * 快件跟踪web service地址
	 */
	private String expressTraceUrl;

	/**
	 * 是否可以管理设备，1=可以，0=不可以
	 */
	private Integer manageDevice;

	/**
	 * 单号规则版本号
	 */
	private Integer ruleVersion;

	/**
	 * 更新时间
	 */
	private Date updateTime;

	/**
	 * 设备版本号
	 * 
	 * @return
	 */
	private Integer proviceVersion;

	/**
	 * 注册时填写的邮箱(必填) 2015.03.11忘记密码功能,需要增加的字段
	 * 
	 * @author demo
	 * @return
	 */
	private String email;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Integer getAppVersion() {
		return appVersion;
	}

	public void setAppVersion(Integer appVersion) {
		this.appVersion = appVersion;
	}

	public String getAppLink() {
		return appLink;
	}

	public void setAppLink(String appLink) {
		this.appLink = appLink;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getExpressTraceUrl() {
		return expressTraceUrl;
	}

	public void setExpressTraceUrl(String expressTraceUrl) {
		this.expressTraceUrl = expressTraceUrl;
	}

	public Integer getManageDevice() {
		return manageDevice;
	}

	public void setManageDevice(Integer manageDevice) {
		this.manageDevice = manageDevice;
	}

	public Date getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	public Integer getRuleVersion() {
		return ruleVersion;
	}

	public void setRuleVersion(Integer ruleVersion) {
		this.ruleVersion = ruleVersion;
	}

	public Integer getProviceVersion() {
		return proviceVersion;
	}

	public void setProviceVersion(Integer proviceVersion) {
		this.proviceVersion = proviceVersion;
	}

}
