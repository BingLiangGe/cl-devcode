/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.util;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.chenlai.cloud.paas.common.exception.PAYException;

/**
 * 参数验证工具类
 * 
 * @author swing.luo
 */
public class ParamValid {

	private static final String DEFAULT_CHARSHET = "UTF-8";

	// 金额表达式
	private static final String REGEX_RULE_FEE = "^(([1-9]\\d{0,9})|0)(\\.\\d{1,2})?$";

	// 最大金额
	private static final BigDecimal MAX_FEE = BigDecimal.valueOf(100000000.00);

	/**
	 * 
	 * 验证参数是否为空，为空则抛出异常
	 *
	 * @param value 验证值
	 * @param errorCode 显示的错误编号
	 */
	public static void validNull(String value, String errorCode) {
		if (StringUtils.isBlank(value)) {
			throw new PAYException(errorCode);
		}
	}

	/**
	 * 
	 * 验证参数长度验证
	 *
	 * @param value 验证值
	 * @param maxLength 最大长度
	 * @param errorCode 显示的错误编号
	 */
	public static void validMaxLen(String value, int maxLength, String errorCode) {
		if (StringUtils.isBlank(value)) {
			return;
		}
		if (value.length() > maxLength) {
			throw new PAYException(errorCode);
		}
		// 一个中文字符的长度等3
		int length = 0;
		try {
			length = value.getBytes(DEFAULT_CHARSHET).length;
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		if (length > maxLength) {
			throw new PAYException(errorCode);
		}
	}

	/**
	 * 
	 * 判断是否为数字
	 *
	 * @param value
	 * @param errorCode
	 */
	public static void validNumber(String value, String errorCode) {
		if (StringUtils.isBlank(value)) {
			return;
		}
		if (!NumberUtils.isNumber(value)) {
			throw new PAYException(errorCode);
		}
	}

	/**
	 * 
	 * 金额验证 范围为[0.01，100000000.00]，精确到小数点后两位。
	 *
	 * @param value
	 * @param errorCode
	 */
	public static void validFee(String value, String errorCode) {
		if (StringUtils.isBlank(value)) {
			return;
		}
		validRegex(value, REGEX_RULE_FEE, errorCode);
		BigDecimal fee = NumberUtils.createBigDecimal(value);
		if (fee.compareTo(MAX_FEE) > 0) {
			throw new PAYException(errorCode);
		}
	}

	/**
	 * 
	 * 验证URL
	 *
	 * @param value
	 * @param errorCode
	 */
	public static void validURL(String value, String errorCode) {
		if (StringUtils.isBlank(value)) {
			return;
		}
		// 是否http或https开头开头
		boolean validPrefix = StringUtils.startsWithIgnoreCase(value, "http://") || StringUtils.startsWithIgnoreCase(value, "https://");
		if (!validPrefix) {
			throw new PAYException(errorCode);
		}
		// 是否含有特殊符号
		boolean notValidChar = StringUtils.contains(value, "?") || StringUtils.contains(value, "&");
		if (notValidChar) {
			throw new PAYException(errorCode);
		}
	}

	/**
	 * 
	 * 正则表达式验证
	 *
	 * @param value 验证值
	 * @param regexRule 正常表达式
	 * @param errorCode 错误编码
	 */
	public static void validRegex(String value, String regexRule, String errorCode) {
		if (StringUtils.isBlank(value)) {
			return;
		}
		if (!RegexUtils.regex(regexRule, value)) {
			throw new PAYException(errorCode);
		}
	}

	/**
	 * 
	 * 比较两个值是否相等，如果不相等则抛出异常
	 *
	 * @param value1 验证值1
	 * @param value2 验证值2
	 * @param errorCode 显示的错误编号
	 */
	public static void validNotEquals(String value1, String value2, String errorCode) {
		if (!StringUtils.equals(value1, value2)) {
			throw new PAYException(errorCode);
		}
	}

}
