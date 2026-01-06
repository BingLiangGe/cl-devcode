/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.authentication.interceptor;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.chenlai.cloud.paas.common.authentication.annotation.DisableAuth;
import com.chenlai.cloud.paas.common.cache.SessionCacheWrapper;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.JsonUtil;

/**
 * 用户登录信息过期拦截器
 *
 * @author Henry.liu
 */
public class AuthInterceptor extends HandlerInterceptorAdapter {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		HandlerMethod method = (HandlerMethod) handler;
		// 判断是否鉴权
		DisableAuth auth = method.getMethod().getAnnotation(DisableAuth.class);
		if (isDisableAuth(auth)) {
			return super.preHandle(request, response, handler);
		}

		String token = getAuthToken(request);
		UserSession session = SessionCacheWrapper.get(token);
		// 判断用是否登录
		if (session == null) {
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
		UserSessionContext.setSessionContext(session);

		// added by bill XU, for CORS purpose
		response.setHeader("Access-Control-Allow-Origin", "*");

		return super.preHandle(request, response, handler);
	}

	private String getAuthToken(HttpServletRequest request) {
		String token = null;
		token = request.getParameter("authtoken");
		if (token == null) {
			token = request.getHeader("authtoken");
		}
		return token;
	}

	public String getBodyString(BufferedReader br) {
		String inputLine;
		String bodyValueStr = "";
		try {
			while ((inputLine = br.readLine()) != null) {
				bodyValueStr += inputLine;
			}
		} catch (IOException e) {
			log.error("AuthInterceptor类中getBodyString()发生IO异常", e);
		} finally {
			try {
				br.close();
			} catch (IOException e) {
				log.error("AuthInterceptor类中getBodyString()释放资源发生IO异常", e);
			}
		}
		return bodyValueStr;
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
