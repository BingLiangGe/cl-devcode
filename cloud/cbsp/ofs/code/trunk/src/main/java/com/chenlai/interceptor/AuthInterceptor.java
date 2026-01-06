/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.interceptor;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache.ValueWrapper;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

/**
 * 请求鉴权
 * 
 * @author gavinzhou
 */
public class AuthInterceptor extends HandlerInterceptorAdapter {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private RedisCacheManager redisCacheManager;

	private final static String CACHENAME = "s";

	private final static String CACHENAME_APP = "app";

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		// 防盗链处理
		String retferer = request.getHeader("referer");
		log.info("拦截来源地址：" + retferer);
		String authtoken = request.getParameter("authtoken");
		if (authtoken == null || StringUtils.isEmpty(authtoken)) {
			authtoken = request.getHeader("authtoken");
		}
		JSONObject findResult = getUserInfoByToken(authtoken);
		if (findResult == null) {
			resultMap.put("errorCode", "6666");
			resultMap.put("errorMessage", "登录超时！");
			writer(response, resultMap);
			return false;
		}
		request.setAttribute("tenantId", findResult.getInteger("tenantId"));
		String productCode = request.getParameter("productCode");
		if (StringUtils.isEmpty(productCode)) {
			productCode = findResult.getString("productCode");
		}
		request.setAttribute("productCode", productCode);
		return super.preHandle(request, response, handler);
	}

	/**
	 * 通过token获取用户的登录信息
	 * 
	 * @param authtoken 令牌
	 * @return JSONObject
	 */
	private JSONObject getUserInfoByToken(String authtoken) {
		JSONObject jsonValue = null;
		ValueWrapper value = redisCacheManager.getCache(CACHENAME).get(authtoken);
		if (value == null) {
			value = redisCacheManager.getCache(CACHENAME_APP).get(authtoken);
		}
		if (value != null) {
			jsonValue = JSON.parseObject((String) value.get());
		}
		return jsonValue;
	}

	/**
	 * 
	 * 输出json到页面
	 *
	 * @param response
	 * @param object
	 * @return
	 */
	public void writer(HttpServletResponse response, Object object) {
		response.setContentType("application/json;charset=UTF-8");
		String json = JSON.toJSONString(object);
		PrintWriter out = null;
		try {
			out = response.getWriter();
			out.flush();
			out.write(json);
		} catch (IOException e) {
			log.error("输出Json数据异常");
		} finally {
			if (out != null) {
				out.close();
			}
		}
	}
}
