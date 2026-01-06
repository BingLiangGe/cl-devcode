/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.cachemanager.cacheimpl.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * 获取resource.properties的工具类
 * 
 * @author Bill Xu
 */
public class PropertiesUtils {

	private static Properties properties;

	/**
	 * 加载resource.properties资源文件
	 */
	public static Properties loadConfig() {
		properties = new Properties();
		try {
			InputStream input = new FileInputStream("/data/service/conf/redis.properties");
			properties.load(input);
//			 properties.load(PropertiesUtils.class.getClassLoader().getResourceAsStream("redis.properties"));

		} catch (IOException e) {
			e.printStackTrace();
		}

		return properties;
	}

	/**
	 * 根据key获取value
	 */
	public static String getStringValue(String key) {
		return properties.getProperty(key);
	}
}
