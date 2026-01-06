/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *  正则表达式工具类
 * 
 * @auther swing.luo	
 */
public class RegexUtils {

	
	/**
	 * 
	 * 正则表达式匹配
	 *
	 * @param regexRule 正则表示式
	 * @param value 	匹配值
	 * @return
	 */
	public static boolean regex(String regexRule, String value) {
        Pattern pattern = Pattern.compile(regexRule,Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(value);
        return matcher.find();
    }
}

