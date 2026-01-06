/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.auth;

import com.chenlai.cloud.paas.common.session.UserSession;

/**
 * 用户登录和登出
 *
 * @author Bill Xu
 * @author Tony.Tong
 */
public interface Authentication {

	/**
	 * 登录.
	 *
	 * @param tenantCode 租户编码
	 * @param branchCode 租户分支编码
	 * @param userCode 用户编码
	 * @param password 密码
	 * @return 用户Session
	 */
	public UserSession login(String tenantCode, String branchCode, String userCode, String password);

	/**
	 * 登出.
	 *
	 * @param userSession 用户session数据
	 */
	public void logout(UserSession userSession);

	/**
	 * 切换产品.
	 *
	 * @param productCode 产品编码
	 */
	public void switchProduct(String productCode);
}
