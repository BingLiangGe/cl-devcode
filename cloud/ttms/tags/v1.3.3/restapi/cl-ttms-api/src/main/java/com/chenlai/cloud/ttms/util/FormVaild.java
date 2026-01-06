/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.util;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 公共的参数验证方法
 *
 * @auther swing.luo
 */
public class FormVaild {

	/**
	 * 参数验证
	 *
	 * @param value
	 * @param msg
	 * @throws CLException
	 */
	public static void validNull(String value, String code, String... datas) throws CLException {
		if (StringUtils.isBlank(value)) {
			throw new CLException(code, datas);
		}
	}

	/**
	 * 判断对象是否为空
	 *
	 * @param obj
	 * @param msg
	 * @throws CLException
	 */
	public static void validNull(Object obj, String code, String... datas) throws CLException {
		if (null == obj) {
			throw new CLException(code, datas);
		}
	}

	/**
	 * 参数验证
	 *
	 * @param value
	 * @param msg
	 * @throws CLException
	 */
	public static void validEmpty(Object[] values, String code, String... datas) throws CLException {
		if (values == null || values.length < 1) {
			throw new CLException(code, datas);
		}
	}

	/**
	 * 参数验证
	 *
	 * @param value
	 * @param msg
	 * @throws CLException
	 */
	public static void validNull(Integer value, String code, String... datas) throws CLException {
		if (value == null) {
			throw new CLException(code, datas);
		}
	}

	/**
	 * 判断字符串长度
	 *
	 * @param value
	 * @param minLen
	 * @param maxLen
	 * @param msg
	 * @throws CLException
	 */
	public static void validLen(String value, Integer maxLen, String code, String... datas) throws CLException {
		int len = StringUtils.isNotBlank(value) ? value.length() : 0;
		if (len > maxLen) {
			throw new CLException(code, datas);
		}
	}

	/**
	 * 判断字符串长度
	 *
	 * @param value
	 * @param minLen
	 * @param maxLen
	 * @param msg
	 * @throws CLException
	 */
	public static void validLen(String value, Integer minLen, Integer maxLen, String code, String... datas) throws CLException {
		int len = StringUtils.isNotBlank(value) ? value.length() : 0;
		if (len < minLen || len > maxLen) {
			throw new CLException(code, datas);
		}
	}

	/**
	 * 验证是否数字
	 *
	 * @param value
	 * @param minLen
	 * @param maxLen
	 * @param msg
	 * @throws CLException
	 */
	public static void validNumber(String value, String code, String... datas) throws CLException {
		if (!NumberUtils.isNumber(value)) {
			throw new CLException(code, datas);
		}
	}

	/**
	 * 验证是否int 数字
	 *
	 * @param value
	 * @param minLen
	 * @param maxLen
	 * @param msg
	 * @throws CLException
	 */
	public static void validInt(String value, String code, String... datas) throws CLException {
		try {
			Integer.parseInt(value);
		} catch (Exception e) {
			throw new CLException(code, datas);
		}
	}

	/**
	 * 验证是否Float 数字
	 *
	 * @param value
	 * @param minLen
	 * @param maxLen
	 * @param msg
	 * @throws CLException
	 */
	public static void validFloat(String value, String code, String... datas) throws CLException {
		try {
			Float.parseFloat(value);
		} catch (Exception e) {
			throw new CLException(code, datas);
		}
	}

	/**
	 *
	 * 根据正则表达式验证
	 *
	 * @param value 验证值
	 * @param regex 正则表达式
	 * @param code 错误编码
	 * @throws CLException
	 */
	public static void validValue(String value, String regex, String code, String... datas) throws CLException {
		if (StringUtils.isNotBlank(regex)) {
			if (!RegexUtils.regex(regex, value)) {
				throw new CLException(code, datas);
			}
		}
	}

	/**
	 * 验证邮箱格式
	 *
	 * @param value 验证值
	 * @param code 错误编码
	 * @throws CLException
	 */
	public static void validEmail(String email, String code, String... datas) throws CLException {
		validValue(email, RegexExpression.EMAIL, code, datas);
	}

	/**
	 * 验证手机号码格式
	 *
	 * @param value 验证值
	 * @param code 错误编码
	 * @throws CLException
	 */
	public static void validMobile(String value, String code, String... datas) throws CLException {
		validValue(value, RegexExpression.mobile, code, datas);
	}

	/**
	 *
	 * 比较两个值是否登录
	 *
	 * @param value1 比较值1
	 * @param value2 比较值2
	 * @param code 错误编码
	 * @throws CLException
	 */
	public static void validEqual(String value1, String value2, String code, String... datas) throws CLException {
		if (!value1.equals(value2)) {
			throw new CLException(code, datas);
		}
	}
}
