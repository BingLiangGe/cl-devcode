/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.util;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringEscapeUtils;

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

	/**
	 * 将参数中包含的特殊字符进行转义操作
	 * 
	 * @param arg 参数值
	 * @return 返回转义后的字符串
	 */
	public static String escapeSql(String arg) {
		if (isNullOrEmpty(arg)) {
			return null;
		}

		// 过滤其他的特殊字符
		arg = StringEscapeUtils.escapeSql(arg);

		// 过滤百分号%
		Pattern pattern = Pattern.compile("%");
		Matcher matcher = pattern.matcher(arg);

		arg = matcher.replaceAll("\\\\%");

		// 过滤下划线_
		pattern = Pattern.compile("_");
		matcher = pattern.matcher(arg);
		return matcher.replaceAll("\\\\_");
	}

	/**
	 * 将产品编码列表排序并转换成字符串
	 *
	 * @param list 产品编码列表
	 * @return
	 */
	public static String convertProductCodes2String(List<String> list) {
		// 列表排序
		Collections.sort(list, new Comparator<String>() {
			@Override
			public int compare(String first, String second) {
				return first.compareTo(second);
			}
		});

		// 结果
		StringBuffer buffer = new StringBuffer();
		for (String string : list) {
			buffer.append(string).append("_");
		}
		buffer.delete(buffer.length() - 1, buffer.length());

		return buffer.toString();
	}
}
