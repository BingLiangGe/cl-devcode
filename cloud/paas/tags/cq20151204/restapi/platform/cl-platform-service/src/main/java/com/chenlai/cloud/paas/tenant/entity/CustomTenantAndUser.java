/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.entity;

/**
 * 
 * 租户和用户自定义实体类
 * 
 * @author
 */
public class CustomTenantAndUser extends Tenant {

	private static final long serialVersionUID = 6568942487733899171L;

	/* 用户类别 */
	public static final int USER_TYPE_USER = 0; // 租户内部用户

	public static final int USER_TYPE_CONSUMER = 1; // 租户客户用户

	private Integer userId;

	private Integer userType;

	private String userCode;

	private String userName;

	/**
	 * 获取[用户ID]
	 *
	 * @return userId [用户ID]
	 */
	public Integer getUserId() {
		return userId;
	}

	/**
	 * 设置[用户ID]
	 * 
	 * @param userId [用户ID]
	 */
	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	/**
	 * 获取[用户类型]
	 *
	 * @return userType [用户类型]
	 */
	public Integer getUserType() {
		return userType;
	}

	/**
	 * 设置[用户类型]
	 * 
	 * @param userType [用户类型]
	 */
	public void setUserType(Integer userType) {
		this.userType = userType;
	}

	/**
	 * 获取[用户编码]
	 *
	 * @return userCode [用户编码]
	 */
	public String getUserCode() {
		return userCode;
	}

	/**
	 * 设置[用户编码]
	 * 
	 * @param userCode [用户编码]
	 */
	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}

	/**
	 * 获取[用户名称]
	 *
	 * @return userName [用户名称]
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * 设置[用户名称]
	 * 
	 * @param userName [用户名称]
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}

}
