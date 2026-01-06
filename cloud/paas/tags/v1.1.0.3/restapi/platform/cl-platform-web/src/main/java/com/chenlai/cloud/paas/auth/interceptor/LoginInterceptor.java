/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.auth.interceptor;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.chenlai.cloud.paas.common.annotation.DisableAuth;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.util.JsonUtil;

/**
 * 用户登录信息过期拦截器
 * 
 * @author Henry.liu
 */
public class LoginInterceptor extends HandlerInterceptorAdapter {
	/**
	 * log
	 */
	private final static Logger log = Logger.getLogger(LoginInterceptor.class);

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		HandlerMethod method = (HandlerMethod) handler;
		// 判断是否鉴权
		DisableAuth auth = method.getMethod().getAnnotation(DisableAuth.class);
		if (isDisableAuth(auth)) {
			return super.preHandle(request, response, handler);
		}

		// 其它终端请求时需要带上令牌ID
		String token = request.getParameter("token");

		// 判断用是否登录
		if (RedisCacheUtils.getUser(request) == null && RedisCacheUtils.getUser(token) == null) {
			if (log.isInfoEnabled()) {
				log.info("后台拦截到未登录请求 ：" + method.getBean().getClass() + method.getMethod().getName());
			}
			String reqUrl = request.getRequestURI();
			Map<String, Object> resultMap = new HashMap<String, Object>();
			resultMap.put("errorCode", "6666");
			resultMap.put("errorMessage", MessageHelper.getMessage("p3007"));// 登录超时，请重新操作
			resultMap.put("url", reqUrl);
			JsonUtil.writer(response, resultMap);
			return false;
		}
		return super.preHandle(request, response, handler);
	}

	/**
	 * 
	 * 判断是否鉴权
	 *
	 * @param auth
	 * @return
	 */
	private static boolean isDisableAuth(DisableAuth auth) {
		if (auth != null) {
			return true;
		}
		return false;
	}
}
