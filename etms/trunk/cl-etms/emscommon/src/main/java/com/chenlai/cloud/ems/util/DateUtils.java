/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *  日期工具类
 * 
 * @auther swing.luo	
 */
public class DateUtils {

	
	/**
	 * 
	 * Str转换成Date
	 *
	 * @param dateStr 日期类型的字符串
	 * @return
	 */
	public static Date strToDate(String dateStr) {
		if (dateStr == null)
			return null;
		SimpleDateFormat formatter;
		if (dateStr.length() == 19) {
			formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		} else if (dateStr.length() == 10) {
			formatter = new SimpleDateFormat("yyyy-MM-dd");
		} else if (dateStr.length() == 8) {
			formatter = new SimpleDateFormat("yyyyMMdd");
		} else if (dateStr.length() == 14) {
			formatter = new SimpleDateFormat("yyyyMMddHHmmss");
		} else {
			formatter = new SimpleDateFormat("yyyyMMddHHmmss");
		}
		ParsePosition pos = new ParsePosition(0);
		return formatter.parse(dateStr, pos);
	}
	
	/**
	 * 
	 * 日期转字符
	 *
	 * @param date
	 * @param formatStr
	 * @return
	 */
	public static String DateToStr(Date date, String formatStr) {
		String time = "";
		if (date != null) {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat(formatStr);
			time = simpleDateFormat.format(date);
		}
		return time;
	}
	
	
	/**
	 * 
	 * 获取当前时间
	 *
	 * @param format 时间格式
	 * @return
	 */
	public static String getNow(String format) {
		String now = "";
		if (format == null || "".equals(format)) {
			return "";
		}
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);
		Date date = new Date();
		now = simpleDateFormat.format(date);
		return now;
	}
	
	/**
	 * 
	 * 检查时间是否在指定时间内
	 *
	 * @param date  时间
	 * @param start 开始时间
	 * @param end   结束时间
	 * @return
	 */
	public static boolean checkTimeBetween(Date date, Date start, Date end) {
		Date s = start;
		Date e = end;
		if (start.getTime() > end.getTime()) {
			s = end;
			e = start;
		}
		if (date.getTime() < s.getTime() || date.getTime() > e.getTime())
			return false;
		return true;
	}
	
	
	/**
	 * 
	 * 计算两个时间之间秒数
	 *
	 * @param date1
	 * @param date2
	 * @return
	 */
	public static long getSecondBetween(Date date1,Date date2){
        long before = date1.getTime();
        long after = date2.getTime();
        long between = Math.abs(after-before)/1000;
		return between;
	}
}

