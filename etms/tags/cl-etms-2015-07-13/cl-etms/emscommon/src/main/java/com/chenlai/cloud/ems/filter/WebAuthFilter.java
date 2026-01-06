/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.chenlai.cloud.ems.util.CacheUtils;

/**
 * HTML页面的权限拦截
 * 
 * @auther swing.luo
 */
public class WebAuthFilter implements Filter {

	/**
	 * log
	 */
	private Logger log = LoggerFactory.getLogger(this.getClass());

	public final static String LOGIN_PAGE = "/login.html";

	/**
	 * 初始化
	 */
	public void init(FilterConfig filterConfig) throws ServletException {

	}

	/**
	 * 
	 * Web页面权限处理
	 *
	 * @param request
	 * @param response
	 * @param chain
	 * @throws IOException
	 * @throws ServletException
	 */
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;
		// 判断用户是否登录，未登录跳转至登录页面
		if (CacheUtils.getUser(req) == null && req.getRequestURI().indexOf(LOGIN_PAGE) < 0) {
			if (log.isDebugEnabled()) {
				log.debug("未登录，请先登录");
			}
			resp.sendRedirect(req.getContextPath() + LOGIN_PAGE);
		}
		chain.doFilter(request, response);
	}

	/**
	 * 销毁
	 */
	public void destroy() {

	}
}
