/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util;

import org.apache.commons.lang.StringUtils;

/**
 *  
 * 参数处理工具类
 * @auther swing.luo	
 */
public class ParamUtils {

	
	/**
	 * 用户查询输入%转义
	 * @param param
	 * @return
	 */
	public static String replaceSQLParam(String param){
		if(StringUtils.isBlank(param)){
			return param;
		}
		param = StringUtils.trim(param);
		param = StringUtils.replace(param,"%", "\\%");
		param = StringUtils.replace(param, "_", "\\_");
		return param;
	}
}

