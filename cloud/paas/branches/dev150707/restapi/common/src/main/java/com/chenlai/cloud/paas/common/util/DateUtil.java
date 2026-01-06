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

	public static String ISO_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";

	public final static String FORMAT_yyyyMMddHHmmss = "yyyyMMddHHmmss";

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
		SimpleDateFormat isoDateFormat = new SimpleDateFormat(ISO_DATE_FORMAT);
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
		SimpleDateFormat isoDateFormat = new SimpleDateFormat(ISO_DATE_FORMAT);
		return isoDateFormat.format(date);
	}

	/**
	 * 格式化日期对象为ISO Date 规范的字符串（扫描表的日期格式）.
	 *
	 * @param date 日期对象
	 * @param format 日期格式
	 * @return ISO Date 规范的字符串
	 */
	public static String dateToStr(Date date, String format) {
		if (date == null || format == null) {
			return null;
		}
		SimpleDateFormat isoDateFormat = new SimpleDateFormat(format);
		return isoDateFormat.format(date);
	}

	/**
	 * 
	 * 将字符串按照指定格式转换为String类型（主要给PDA扫描时间所用如：yyyyMMddHHmmss转成yyyy-MM-dd HH:mm:ss）
	 *
	 * @param dateStr 要转化的数据(时间数据)
	 * @param oldFormatStr 老格式
	 * @param newFormatStr 新格式
	 * @return
	 * @throws CLException
	 */
	public static String strOldToNewStr(String dateStr, String oldFormatStr, String newFormatStr) throws CLException {
		if (StringUtils.isBlank(dateStr)) {
			return null;
		}
		SimpleDateFormat oldFormat = new SimpleDateFormat(oldFormatStr);
		SimpleDateFormat newFormat = new SimpleDateFormat(newFormatStr);
		try {
			Date date = oldFormat.parse(dateStr);
			return newFormat.format(date);
		} catch (ParseException e) {
			String errorMsg = MessageHelper.getMessage(ERROR_DATE_CODE, new Object[] { dateStr });
			logger.error(errorMsg, e);
			throw new CLException(ERROR_DATE_CODE, errorMsg);
		}
	}
}
