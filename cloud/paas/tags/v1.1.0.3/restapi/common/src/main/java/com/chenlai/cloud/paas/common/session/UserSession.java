/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.session;

import java.io.Serializable;

/**
 * 用于存放用户的Session数据
 *
 * @author Tony.Tong
 */
public class UserSession implements Serializable {

	private static final long serialVersionUID = 3978303522071012869L;

	private String sessionId;

	private int tenantId;

	private int userId;

	private String appCode;

	private String branchCode;

	private String clientType;

	/**
	 * 获取用户session Id
	 *
	 * @return sessionId 用户session Id
	 */
	public String getSessionId() {
		return sessionId;
	}

	/**
	 * 设置用户session Id
	 *
	 * @param sessionId 用户session Id
	 */
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public int getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(int tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取用户ID
	 *
	 * @return userId 用户ID
	 */
	public int getUserId() {
		return userId;
	}

	/**
	 * 设置用户ID
	 *
	 * @param userId 用户ID
	 */
	public void setUserId(int userId) {
		this.userId = userId;
	}

	/**
	 * 获取应用编码
	 *
	 * @return appCode 应用编码
	 */
	public String getAppCode() {
		return appCode;
	}

	/**
	 * 设置应用编码
	 *
	 * @param appCode 应用编码
	 */
	public void setAppCode(String appCode) {
		this.appCode = appCode;
	}

	/**
	 * 获取分支机构编码
	 *
	 * @return branchCode 分支机构编码
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置分支机构编码
	 *
	 * @param branchCode 分支机构编码
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取客户端类型
	 *
	 * @return clientType 客户端类型
	 */
	public final String getClientType() {
		return clientType;
	}

	/**
	 * 设置客户端类型
	 *
	 * @param clientType 客户端类型
	 */
	public final void setClientType(String clientType) {
		this.clientType = clientType;
	}

}
