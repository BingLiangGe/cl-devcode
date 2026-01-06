/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.interceptor;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.ttms.util.CommonContains;
import com.chenlai.cloud.ttms.util.DisableAuth;
import com.chenlai.cloud.ttms.util.MessageConstant;
import com.chenlai.cloud.ttms.util.ResultMapUtils;

/**
 * 权限拦截器
 * 
 * @auther swing.luo
 */
public class AuthInterceptor extends HandlerInterceptorAdapter {

	/**
	 * log
	 */
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		HandlerMethod method = (HandlerMethod) handler;
		// 判断是否鉴权
		DisableAuth auth = method.getMethod().getAnnotation(DisableAuth.class);
		if (isDisableAuth(auth)) {
			return super.preHandle(request, response, handler);
		}
		String token = request.getParameter(CommonContains.PARAM_TOKEN);
		// 判断请求是否在黑名单里面
		if (token == null || RedisCacheUtils.getAttr(token) == null) {
			if (log.isInfoEnabled()) {
				log.info("API拦截到未登录请求 ：" + method.getBean().getClass() + method.getMethod().getName());
			}
			// 权限验证
			Map<String, Object> resultMap = ResultMapUtils.getResultMap(MessageConstant.CODE_9997);
			response.setContentType("application/json;charset=UTF-8");
			JSON.writeJSONStringTo(resultMap, response.getWriter());
			response.getWriter().flush();
			response.getWriter().close();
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
