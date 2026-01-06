/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.web.servlet.ModelAndView;

import com.chenlai.cloud.ems.util.Pager;

/**
 *  controller基础类，理论上所有Controller都需要继承此类 
 * 
 * @auther swing.luo	
 */
public class ControllerUtil {

	   
		 /**
		  * 获取IP地址
		  * @param request
		  * @return 远程请求的真实IP
		  */
		 public String getIpAddr(HttpServletRequest request) {
			String ip = request.getHeader("x-forwarded-for");
			if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
				ip = request.getHeader("Proxy-Client-IP");
			}
			if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
				ip = request.getHeader("WL-Proxy-Client-IP");
			}
			if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
				ip = request.getRemoteAddr();
			}
			return ip;
		}

		/**
		 * 
		 * 转向解析的视图页面
		 * @param viewName
		 * @param context
		 * @return 转向指定view
		 */
		public ModelAndView forword(String viewName,Map<String,Object> context){
			return new ModelAndView(viewName,context); 
		}
		
		
		/**
		 * 获取分页
		 * @param request
		 * @return 分页信息
		 */
		public Pager getPager(HttpServletRequest request){
			Pager pager = new Pager();
			int curPage = 1;
			int pagesize = 10;
			String page = request.getParameter("page");
			String rows = request.getParameter("rows");
			String sort = request.getParameter("sort");
			String order = request.getParameter("order");
			if(StringUtils.isNotBlank(page) && StringUtils.isNumeric(page)){
				curPage = Integer.valueOf(page);
			}
			if(StringUtils.isNotBlank(rows) && StringUtils.isNumeric(rows)){
				pagesize = Integer.valueOf(rows);
			}
			pager.setSort(sort);
			pager.setOrder(order);
			pager.setCurPage(curPage);
			pager.setPageSize(pagesize);
			return pager;
		}
}

