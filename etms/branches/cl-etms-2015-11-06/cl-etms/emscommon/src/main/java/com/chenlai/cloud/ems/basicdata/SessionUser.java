/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.basicdata;

import java.io.Serializable;

/**
 * session中用户对象
 * 
 * @auther swing.luo
 */
public class SessionUser implements Serializable {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 218258213374127099L;

	/**
	 * 租户id
	 */
	private Integer tenantId;

	/**
	 * 租户名称
	 */
	private String tenantName;

	/**
	 * 租户用户名
	 */
	private String userName;

	/**
	 * 登录用户名
	 */
	private String loginUser;

	/**
	 * 是否超级管理员
	 */
	private boolean isAdmin;

	/**
	 * 是否可以显示设备管理
	 */
	private boolean manageDevice;

	public boolean isManageDevice() {
		return manageDevice;
	}

	public void setManageDevice(boolean manageDevice) {
		this.manageDevice = manageDevice;
	}

	public String getLoginUser() {
		return loginUser;
	}

	public void setLoginUser(String loginUser) {
		this.loginUser = loginUser;
	}

	public boolean isAdmin() {
		return isAdmin;
	}

	public void setAdmin(boolean isAdmin) {
		this.isAdmin = isAdmin;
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

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + (isAdmin ? 1231 : 1237);
		result = prime * result + ((loginUser == null) ? 0 : loginUser.hashCode());
		result = prime * result + (manageDevice ? 1231 : 1237);
		result = prime * result + ((tenantId == null) ? 0 : tenantId.hashCode());
		result = prime * result + ((tenantName == null) ? 0 : tenantName.hashCode());
		result = prime * result + ((userName == null) ? 0 : userName.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SessionUser other = (SessionUser) obj;
		if (isAdmin != other.isAdmin)
			return false;
		if (loginUser == null) {
			if (other.loginUser != null)
				return false;
		} else if (!loginUser.equals(other.loginUser))
			return false;
		if (manageDevice != other.manageDevice)
			return false;
		if (tenantId == null) {
			if (other.tenantId != null)
				return false;
		} else if (!tenantId.equals(other.tenantId))
			return false;
		if (tenantName == null) {
			if (other.tenantName != null)
				return false;
		} else if (!tenantName.equals(other.tenantName))
			return false;
		if (userName == null) {
			if (other.userName != null)
				return false;
		} else if (!userName.equals(other.userName))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "SessionUser [tenantId=" + tenantId + ", tenantName=" + tenantName + ", userName=" + userName + ", loginUser=" + loginUser
				+ ", isAdmin=" + isAdmin + ", manageDevice=" + manageDevice + "]";
	}

}
