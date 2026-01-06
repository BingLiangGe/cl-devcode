/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.interceptor;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.chenlai.cloud.ems.annotation.DisableAuth;
import com.chenlai.cloud.ems.util.CacheUtils;
import com.chenlai.cloud.ems.util.JsonUtils;
import com.chenlai.cloud.ems.util.RedisTemplateUtil;
import com.chenlai.cloud.ems.util.ResultMapUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;
import com.chenlai.cloud.ems.util.message.MessageUtils;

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

	/**
	 * API包路径
	 */
	private final static String API_PACKAGE = "com.chenlai.cloud.ems.api";

	/**
	 * token参数名
	 */
	private final static String PARAM_TOKEN = "token";

	@Autowired
	private RedisTemplateUtil redisTemplate;

	/**
	 * 存入redis的有效时间
	 */
	@Value("#{properties['session.expire.time']}")
	private int session_expire_time;

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		HandlerMethod method = (HandlerMethod) handler;
		// 判断是否鉴权
		DisableAuth auth = method.getMethod().getAnnotation(DisableAuth.class);
		if (isDisableAuth(auth)) {
			return super.preHandle(request, response, handler);
		}
		String token = "";
		// 是否API的请求
		if (isApi(method.getBean().getClass())) {
			token = request.getParameter(PARAM_TOKEN);
			// 判断请求是否在黑名单里面
			if (token == null || redisTemplate.getValueByKey(token) == null) {
				if (log.isInfoEnabled()) {
					log.info("API拦截到未登录请求 ：" + method.getBean().getClass() + method.getMethod().getName());
				}
				JsonUtils.writer(response, ResultMapUtils.getResultMap(MessageConstant.CODE_9997));
				return false;
			}
		} else {
			// 判断用是否登录
			if (CacheUtils.getUser(request) == null) {
				if (log.isInfoEnabled()) {
					log.info("后台拦截到未登录请求 ：" + method.getBean().getClass() + method.getMethod().getName());
				}
				Map<String, Object> mapper = ResultMapUtils.getResultMap(MessageConstant.CODE_9996);
				mapper.put("errorCode", MessageConstant.CODE_9996);
				mapper.put("errorMessage", MessageUtils.getMessage(MessageConstant.CODE_9996));
				JsonUtils.writer(response, mapper);
				return false;
			}
		}
		redisTemplate.setValue(token, request.getSession().getId(), session_expire_time);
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

	/**
	 * 
	 * 判断是否API的Controller
	 *
	 * @param clazz
	 * @return
	 */
	private static boolean isApi(@SuppressWarnings("rawtypes") Class clazz) {
		if (StringUtils.startsWith(clazz.getName(), API_PACKAGE)) {
			return true;
		}
		return false;
	}
}
