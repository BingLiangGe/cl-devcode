/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;

/**
 * 日期的工具类
 *
 * @author Tony.Tong
 */
public class DateUtil {
	private static Logger logger = LoggerFactory.getLogger(DateUtil.class);

	private static SimpleDateFormat isoDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	private static final String ERROR_DATE_CODE = "p0010";

	/**
	 * 
	 * 将字符串按照指定格式转换为date对象
	 *
	 * @param dateStr
	 * @param formatStr
	 * @return
	 * @throws CLException
	 */
	public static Date strToDate(String dateStr, String formatStr) throws CLException {
		if (StringUtils.isBlank(dateStr)) {
			return null;
		}
		SimpleDateFormat isoDateFormat = new SimpleDateFormat(formatStr);
		try {
			return isoDateFormat.parse(dateStr);
		} catch (ParseException e) {
			String errorMsg = MessageHelper.getMessage(ERROR_DATE_CODE, new Object[] { dateStr });
			logger.error(errorMsg, e);
			throw new CLException(ERROR_DATE_CODE, errorMsg);
		}
	}

	/**
	 * 
	 * 获取当前日期对象
	 *
	 * @return
	 * @throws CLException
	 */
	public static Date getNow() throws CLException {
		return new Date();
	}

	/**
	 * 转换ISODate格式的字符串为日期对象.
	 *
	 * @param dateStr ISODate格式字符串
	 * @return 日期对象
	 * @throws CLException
	 */
	public static Date parseISODate(String dateStr) throws CLException {
		if (StringUtils.isBlank(dateStr)) {
			return null;
		}
		try {
			return isoDateFormat.parse(dateStr.replace("T", " "));
		} catch (ParseException e) {
			String errorMsg = MessageHelper.getMessage(ERROR_DATE_CODE, new Object[] { dateStr });
			logger.error(errorMsg, e);
			throw new CLException(ERROR_DATE_CODE, errorMsg);
		}
	}

	/**
	 * 格式化日期对象为ISO Date 规范的字符串.
	 *
	 * @param date 日期对象
	 * @return ISO Date 规范的字符串
	 */
	public static String formatISODate(Date date) {
		if (date == null) {
			return null;
		}
		return isoDateFormat.format(date);
	}
}
