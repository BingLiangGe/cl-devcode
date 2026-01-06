/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.session;

/**
 * 用户的session数据Context类，用于将UserSession数据存入ThreadLocal中。 UserSessionContext的数据在拦截器中进行填充。
 *
 * @author tony.tong
 */
public class UserSessionContext {
	private static final ThreadLocal<UserSession> sessionContext = new ThreadLocal<UserSession>();

	/**
	 * 获取当前的UserSession数据.
	 *
	 * @return
	 */
	public static UserSession getSessionContext() {
		return sessionContext.get();
	}

	/**
	 * 设置UserSession，在拦截器中进行执行 @see com.chenlai.cloud.paas.common.authentication.interceptor.AuthInterceptor.
	 *
	 * @param userSession
	 */
	public static void setSessionContext(UserSession userSession) {
		sessionContext.set(userSession);
	}

}
