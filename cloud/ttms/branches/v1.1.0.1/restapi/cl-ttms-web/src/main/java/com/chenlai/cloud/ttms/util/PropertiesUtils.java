/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 获取resource.properties的工具类
 *
 * @auther swing.luo
 */
public class PropertiesUtils {

	/**
	 * 日志
	 */
	private static Logger logger = LoggerFactory.getLogger(PropertiesUtils.class);

	private static Properties properties = null;

	private static Object obj = new Object();

	/**
	 * 静态加载
	 */
	static {
		synchronized (obj) {
			if (properties == null) {
				try {
					properties = loadConfig();
					logger.info("加载配置文件成功，路径：resource-holder.properties");
				} catch (IOException e) {
					logger.error("获取 resource-holder.properties" + "配置参数出错：", e);
				}
			}
		}

	}

	/**
	 *
	 * 加载resource.properties资源文件
	 *
	 * @return
	 * @throws IOException
	 */
	private static Properties loadConfig() throws IOException {
		Properties properties = new Properties();
//		properties.load(PropertiesUtils.class.getClassLoader().getResourceAsStream("resource-holder.properties"));

		 InputStream inputStream = new FileInputStream("/data/tms/conf/resource-holder.properties");
		 properties.load(inputStream);

		return properties;
	}

	/**
	 * 根据key获取value
	 *
	 * @param key
	 * @return
	 */
	public static String getStringValue(String key) {
		return properties.getProperty(key);
	}

	/**
	 * 根据key获取value 返回Integer类型数据
	 *
	 * @param key
	 * @return
	 */
	public static Integer getIntegerValue(String key) {
		String value = properties.getProperty(key);
		if (value == null) {
			return null;
		}
		return NumberUtils.toInt(value);
	}

	/**
	 *
	 * 获取int类型数据 ，如果非数字这返回默认值
	 *
	 * @param key
	 * @param defVal 默认值
	 * @return
	 */
	public static Integer getIntegerValue(String key, Integer defVal) {
		String value = properties.getProperty(key);
		return NumberUtils.toInt(value, defVal);
	}

	/**
	 *
	 * 获取Long类型数据
	 *
	 * @param key
	 * @return
	 */
	public static Long getLongValue(String key) {
		String value = properties.getProperty(key);
		if (value == null) {
			return null;
		}
		return Long.parseLong(value);
	}

	/**
	 *
	 * 根据特定字符转换为数组
	 *
	 * @param key
	 * @param regex 分隔符号
	 * @return
	 */
	public static String[] getStrArr(String key, String regex) {
		String value = properties.getProperty(key);
		if (value == null) {
			return null;
		}
		return value.split(regex);
	}

	/**
	 *
	 * 根据特定字符转换为Int数组
	 *
	 * @param key
	 * @param regex 分隔符号
	 * @return
	 */
	public static int[] getIntegrArr(String key, String regex) {
		String[] values = getStrArr(key, regex);
		if (values == null) {
			return null;
		}
		int length = values.length;
		int[] arr = new int[length];
		for (int i = 0; i < length; i++) {
			arr[i] = Integer.parseInt(values[i]);
		}
		return arr;
	}
}
