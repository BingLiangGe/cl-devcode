/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.tenant;

/**
 * TODO
 * 
 * @author piano.pi
 */
public class Administrator {

	/**
	 * 主键
	 */
	private Integer userId;

	/**
	 * 管理员名称
	 */
	private String userName;

	/**
	 * 管理员密码
	 */
	private String password;

	/**
	 * 是否禁用;0:否;1:禁用
	 */
	private Integer status;

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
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

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

}
