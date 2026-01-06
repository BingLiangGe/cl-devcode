/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.interceptor;

import java.util.Enumeration;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.ttms.util.ResultMapUtils;

/**
 * 异常拦截器
 * 
 * @auther swing.luo
 */
public class ExceptionInterceptor extends HandlerInterceptorAdapter {

	/**
	 * log
	 */
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
		if (ex != null) {
			String code = "9999";
			String msg = "";
			if (ex instanceof CLException) {
				code = ((CLException) ex).getCode();
				msg = ex.getMessage();
			} else {
				msg = MessageHelper.getMessage(code);
			}
			logger(request, handler, ex);
			Map<String, Object> resultMap = ResultMapUtils.getResultMap();
			resultMap.put("status", code);
			resultMap.put("message", msg);

			response.setContentType("application/json;charset=UTF-8");
			JSON.writeJSONStringTo(resultMap, response.getWriter());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} else {
			super.afterCompletion(request, response, handler, ex);
		}
		super.afterCompletion(request, response, handler, ex);
	}

	/**
	 * 记录日志
	 * 
	 * @param request
	 * @param handler
	 * @param ex
	 */
	public void logger(HttpServletRequest request, Object handler, Exception ex) {
		StringBuffer msg = new StringBuffer();
		msg.append("异常拦截日志");
		msg.append("[uri:").append(request.getRequestURI()).append("]");
		Enumeration<String> enumer = request.getParameterNames();
		while (enumer.hasMoreElements()) {
			String name = enumer.nextElement();
			String[] values = request.getParameterValues(name);
			msg.append("[").append(name).append("=");
			if (values != null) {
				int i = 0;
				for (String value : values) {
					i++;
					msg.append(value);
					if (i < values.length) {
						msg.append("｜");
					}
				}
			}
			msg.append("]");
		}
		log.error(msg.toString());
	}
}
