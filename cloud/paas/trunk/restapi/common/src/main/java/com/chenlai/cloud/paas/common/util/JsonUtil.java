/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.util;

import java.io.IOException;

import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.alibaba.fastjson.JSON;

/**
 * Json工具类
 * 
 * @author swing.luo
 */
public class JsonUtil {

	/**
	 * log
	 */
	private final static Logger log = LoggerFactory.getLogger(JsonUtil.class);

	/**
	 * 
	 * 输出json到页面
	 *
	 * @param response
	 * @param object
	 * @return
	 */
	public static void writer(HttpServletResponse response, Object object) {
		response.setContentType("application/json;charset=UTF-8");
		String json = JSON.toJSONString(object);
		try {
			response.getWriter().print(json);
			response.getWriter().flush();
			response.getWriter().close();
		} catch (IOException e) {
			log.error("输出Json数据异常");
		}
	}
}
