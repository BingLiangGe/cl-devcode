/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.user;

import com.chenlai.cloud.ems.entity.AbstractStaticEntity;

/**
 * 用户实体对象
 * 
 * @auther infi.wang
 */
public class UserJoin extends AbstractStaticEntity {

	// T_USER（用户信息表）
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
	 * 密码
	 */
	private String password;

	/**
	 * 网点名称
	 */
	private String siteName;

	/**
	 * 网点编号
	 */
	private String siteCode;

	/**
	 * 公司名称
	 */
	private String tenantName;

	/**
	 * 用户信息最近更新时间
	 */
	private String updateTime;

	/**
	 * 角色名称
	 */
	private String roleName;

	/**
	 * 是否可更新
	 */
	private Integer updated;

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public Integer getUpdated() {
		return updated;
	}

	public void setUpdated(Integer updated) {
		this.updated = updated;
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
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

	@Override
	public String toString() {
		return "UserJoin [tenantId=" + tenantId + ", userCode=" + userCode + ", userName=" + userName + ", password=" + password + ", siteName="
				+ siteName + ", siteCode=" + siteCode + ", tenantName=" + tenantName + ", updateTime=" + updateTime + "]";
	}

}
