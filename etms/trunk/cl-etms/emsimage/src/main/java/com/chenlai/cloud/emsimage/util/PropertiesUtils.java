/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.emsimage.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * 获取resource.properties的工具类
 * 
 * @author demo
 */
public class PropertiesUtils {

	private static Properties properties;

	/**
	 * 加载resource.properties资源文件
	 */
	protected static Properties loadConfig() {
		properties = new Properties();
		try {
//			properties.load(PropertiesUtils.class.getClassLoader().getResourceAsStream("emsImage.properties"));
			 InputStream input = new FileInputStream("/data/ems/conf/emsImage.properties");
			 properties.load(input);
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
