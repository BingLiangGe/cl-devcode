/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.auth;


/**
 * 用户登录和登出
 *
 * @author Bill Xu
 */
public interface Authentication {

	/**
	 * 登录.
	 *
	 * @param companyId 公司ID
	 * @param userCode 用户ID
	 * @param password 密码
	 * @return 用戶的Auth Token
	 */
	public String login(Integer companyId, String userCode, String password);

	/**
	 * 登出.
	 *
	 */
	public void logOut();
}
