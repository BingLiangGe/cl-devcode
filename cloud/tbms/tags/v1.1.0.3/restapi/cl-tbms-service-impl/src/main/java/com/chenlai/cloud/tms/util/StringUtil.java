/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 字符串的帮助类
 * 
 * @author Terry.Zhong
 */
public class StringUtil {

	/**
	 * 判断手机号码是否是一个合法的手机号码
	 *
	 * @param telephone 手机号码
	 * @return true:合法手机号码 false:非法手机号码
	 */
	public static boolean isMobileNO(String telephone) {
		Pattern pattern = Pattern.compile("^((13[0-9])|(15[^4,\\D])|(18[0,5-9]))\\d{8}$");
		Matcher matcher = pattern.matcher(telephone);

		return matcher.matches();
	}

	/**
	 * 判断字符串是否为空
	 *
	 * @param string 字符串
	 * @return true:空串 false:不是空串
	 */
	public static boolean isNullOrEmpty(String string) {
		if (string == null || "".equals(string.trim())) {
			return true;
		}
		return false;
	}

	/**
	 * 判断字符串是否包含且仅包含字母和数字
	 *
	 * @param string 字符串
	 * @return true: 包含且仅包含字母和数字 false:包含其他非法字符
	 */
	public static boolean isLetterAndNumber(String string) {
		if (isNullOrEmpty(string)) {
			return false;
		}

		String regex = "^[0-9a-zA-Z]+$";
		return string.matches(regex);
	}
}
