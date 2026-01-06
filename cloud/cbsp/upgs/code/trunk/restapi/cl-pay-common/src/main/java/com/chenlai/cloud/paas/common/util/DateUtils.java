/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.common.util;

import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;

public class DateUtils {

	/**
	 * 获取两个日期之间的实际天数，支持跨年
	 */
	public static int getDaysBetween(Calendar start, Calendar end) {
		int days = 0;
		if (start.before(end)) {
			days = end.get(Calendar.DAY_OF_YEAR) - start.get(Calendar.DAY_OF_YEAR);
			int y2 = end.get(Calendar.YEAR);
			if (start.get(Calendar.YEAR) != y2) {
				start = (Calendar) start.clone();
				do {
					days += start.getActualMaximum(Calendar.DAY_OF_YEAR);
					start.add(Calendar.YEAR, 1);
				} while (start.get(Calendar.YEAR) != y2);
			}
		}
		return days;
	}

	/**
	 * 
	 * Description : 字符串日期转换成Date
	 * 
	 * @param sStr
	 * @return
	 * 
	 */
	public static Date strToDate(String sStr) {
		if (sStr == null)
			return null;
		SimpleDateFormat formatter;
		if (sStr.length() == 19) {
			formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		} else if (sStr.length() == 10) {
			formatter = new SimpleDateFormat("yyyy-MM-dd");
		} else if (sStr.length() == 8) {
			formatter = new SimpleDateFormat("yyyyMMdd");
		} else if (sStr.length() == 14) {
			formatter = new SimpleDateFormat("yyyyMMddHHmmss");
		} else {
			formatter = new SimpleDateFormat("yyyyMMddHHmmss");
		}
		ParsePosition pos = new ParsePosition(0);
		return formatter.parse(sStr, pos);
	}

	/**
	 * 
	 * Description : 获取当前系统时间
	 * 
	 * @param fromFormat : yyyy-MM-dd HH:mm:ss
	 * @return
	 * 
	 */
	public static String getNowTime(String fromFormatStr) {
		String now = "";
		if (fromFormatStr == null || "".equals(fromFormatStr)) {
			return "";
		}
		Pattern pattern = Pattern.compile("^(y{4})(-{0,1})(MM)(-{0,1})(dd)( {0,1})(H{0,2})(:{0,1})(m{0,2})(:{0,1})(s{0,2})$");
		Matcher match = pattern.matcher(fromFormatStr);
		if (match.find()) {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat(fromFormatStr);
			now = simpleDateFormat.format(getNow());
		}
		return now;
	}

	/**
	 * 得到指定日期的第一天
	 * 
	 * @return
	 */
	public static Date getMonthFirstDay(Calendar c) {
		c.set(Calendar.DATE, 1);
		c.set(Calendar.HOUR_OF_DAY, 0);
		c.set(Calendar.MINUTE, 0);
		c.set(Calendar.SECOND, 0);
		return c.getTime();
	}

	/**
	 * 得到指定日期的最后一天
	 * 
	 * @return
	 */
	public static Date getMonthLastDay(Calendar c) {
		c.set(Calendar.DATE, 1);
		c.add(Calendar.MONTH, 1);
		c.add(Calendar.DATE, -1);
		c.set(Calendar.HOUR_OF_DAY, 23);
		c.set(Calendar.MINUTE, 59);
		c.set(Calendar.SECOND, 59);
		return c.getTime();
	}

	/**
	 * 得到指定日期的第一天
	 * 
	 * @return
	 */
	public static Date getMonthFirstDay(Date d) {
		Calendar c = Calendar.getInstance();
		c.setTime(d);
		return getMonthFirstDay(c);
	}

	/**
	 * 得到指定日期的最后一天
	 * 
	 * @return
	 */
	public static Date getMonthLastDay(Date d) {
		Calendar c = Calendar.getInstance();
		c.setTime(d);
		return getMonthLastDay(c);
	}

	/**
	 * 
	 * Description : Calendar转换成时间字符串
	 * 
	 * @param calendar
	 * @return
	 * 
	 */
	public static String getTimeByCalendar(Calendar calendar, String formatStr) {
		if (formatStr == null || "".equals(formatStr)) {
			formatStr = "yyyy-MM-dd HH:mm:ss";
		}
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(formatStr);
		String time = simpleDateFormat.format(calendar.getTime());
		return time;
	}

	/**
	 * 
	 * 日子转换为String 格式：yyyy-MM-dd HH:mm:ss
	 *
	 * @param date
	 * @return
	 */
	public static String dateToStr(Date date) {
		return dateToStr(date, "yyyy-MM-dd HH:mm:ss");
	}

	/**
	 * 
	 * 日子转换为String
	 *
	 * @param date
	 * @param formatStr
	 * @return
	 */
	public static String dateToStr(Date date, String formatStr) {
		String time = "";
		if (date != null) {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat(formatStr);
			time = simpleDateFormat.format(date);
		}
		return time;
	}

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
	 * 根据日期获得星期
	 * 
	 * @param date
	 * @return
	 */
	public static int getWeekOfDate(Date date) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		int intWeek = calendar.get(Calendar.DAY_OF_WEEK);
		return intWeek;
	}

	/**
	 * 字符转换成 java.sql.Date
	 */
	public static java.sql.Date getSqlDate(String str) {
		java.sql.Date d = new java.sql.Date(strToDate(str).getTime());
		return d;
	}

	/**
	 * 字符转换成 java.sql.Timestamp
	 * 
	 * @param str
	 * @return
	 */
	public static java.sql.Timestamp getTimestamp(String str) {
		java.sql.Timestamp d = new java.sql.Timestamp(strToDate(str).getTime());
		return d;
	}

	/**
	 * 
	 * 两个时间间隔多少少秒
	 *
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	public static long getSecondBetween(Date startDate, Date endDate) {
		long before = startDate.getTime();
		long after = endDate.getTime();
		long between = (after - before) / 1000;
		return between;
	}

	/**
	 * 
	 * 计算两个时间相差多少天
	 *
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	public static long getDayBetween(Date startDate, Date endDate) {
		long quot = getSecondBetween(startDate, endDate);
		return quot / 60 / 60 / 24;
	}

	public static String getTimeToStr(Long time) {
		Calendar cal = Calendar.getInstance();
		cal.setTimeInMillis(time);
		return dateToStr(cal.getTime(), "yyyy-MM-dd HH:mm:ss");
	}

	/**
	 * 取得Date型的当前日期
	 *
	 * @return
	 */

	public static Date getNow() {
		return new Date();
	}

	/**
	 * 
	 * 给时间添加秒
	 *
	 * @param date
	 * @param second
	 * @return
	 */
	public static Date addSecond(Date date, int second) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.SECOND, second);
		return cal.getTime();
	}

	/**
	 * 
	 * 给时间添加分钟
	 *
	 * @param date
	 * @param minute
	 * @return
	 */
	public static Date addMinute(Date date, int minute) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.MINUTE, minute);
		return cal.getTime();
	}

	/**
	 * 
	 * 给时间添加小时
	 *
	 * @param date
	 * @param hour 小时
	 * @return
	 */
	public static Date addHour(Date date, int hour) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.HOUR, hour);
		return cal.getTime();
	}

	/**
	 * 
	 * 给时间减去秒
	 *
	 * @param date
	 * @param second
	 * @return
	 */
	public static Date subSecond(Date date, int second) {
		return addSecond(date, 0 - second);
	}

	/**
	 * 
	 * 给时间减去分钟
	 *
	 * @param date
	 * @param minute
	 * @return
	 */
	public static Date subMinute(Date date, int minute) {
		return addMinute(date, 0 - minute);
	}

	/**
	 * 
	 * 给指定时间减去小时
	 *
	 * @param date
	 * @param hour 小时
	 * @return
	 */
	public static Date subHour(Date date, int hour) {
		return addHour(date, 0 - hour);
	}

	/**
	 * 
	 * Description : 字符串日期转换成Date
	 * 
	 * @param sStr
	 * @return
	 * 
	 */
	public static boolean checkDateForm(String dateStr, String formatStr) {
		if (StringUtils.isBlank(dateStr))
			return false;
		if (StringUtils.isBlank(formatStr))
			return false;
		SimpleDateFormat formatter = new SimpleDateFormat(formatStr);
		try {
			formatter.setLenient(false);
			formatter.parse(dateStr);
			return true;
		} catch (ParseException e) {
			return false;
		}
	}
}
