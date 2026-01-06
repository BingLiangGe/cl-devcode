/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.user;

import com.chenlai.cloud.ems.basicdata.BasicCacheBiz;

/**
 * 用户实体对象
 * 
 * @auther infi.wang
 */
public class User extends BasicCacheBiz {

	// T_USER（用户信息表）
	private Integer userId;

	/**
	 * 公司编号
	 */
	private Integer tenantId;

	/**
	 * 用户编号
	 */
	private String userCode;

	/**
	 * 用户名称
	 */
	private String userName;

	/**
	 * 网点编号
	 */
	private String siteCode;

	/**
	 * 手机号码
	 */
	private String phoneNo;

	/**
	 * email地址
	 */
	private String email;

	/**
	 * 密码
	 */
	private String password;

	/**
	 * 网点名称
	 */
	private String siteName;

	/**
	 * 公司名称
	 */
	private String tenantName;

	/**
	 * 百度推送userId
	 */
	private String pushAccount;

	/**
	 * 用户信息最近更新时间
	 */
	private String updateTime;

	private Integer status;

	/**
	 * 角色名称
	 */
	private String roleName;

	/**
	 * 是否可更新
	 */
	private Integer updated;

	/**
	 * 是否把枪用户 0=不是，1=是
	 */
	private Integer isBarUser;

	public Integer getUpdated() {
		return updated;
	}

	public void setUpdated(Integer updated) {
		this.updated = updated;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public String getUserCode() {
		return userCode;
	}

	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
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

	public String getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(String updateTime) {
		this.updateTime = updateTime;
	}

	public String getPushAccount() {
		return pushAccount;
	}

	public void setPushAccount(String pushAccount) {
		this.pushAccount = pushAccount;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public Integer getIsBarUser() {
		return isBarUser;
	}

	public void setIsBarUser(Integer isBarUser) {
		this.isBarUser = isBarUser;
	}

	@Override
	public String toString() {
		return "User [tenantId=" + tenantId + ", userCode=" + userCode + ", userName=" + userName + ", siteCode=" + siteCode + ", phoneNo=" + phoneNo
				+ ", email=" + email + ", password=" + password + ", status=" + status + ", roleName=" + roleName + "]";
	}

}
