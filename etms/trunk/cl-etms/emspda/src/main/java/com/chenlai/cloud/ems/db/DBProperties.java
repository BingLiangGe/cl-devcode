/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.db;

import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;

/**
 * 获取数据的配置
 * 
 * @author swing.luo
 */
public class DBProperties {

	public final static String PROP_DRIVERCLASSNAME = "driverClassName";

	public final static String PROP_URL = "url";

	public final static String PROP_USERNAME = "username";

	public final static String PROP_PASSWORD = "password";

	public final static String PROP_MAXIDLE = "maxIdle";

	public final static String PROP_MAXWAIT = "maxWait";

	public final static String PROP_MAXACTIVE = "maxActive";

	/**
	 * 日志
	 */
	private static Logger logger = Logger.getLogger(DBProperties.class);

	private static Properties properties = null;

	private static Object obj = new Object();

	/**
	 * 静态加载
	 */
	static {
		synchronized (obj) {
			if (properties == null) {
				try {
					properties = new Properties();
					properties.load(DBProperties.class.getClassLoader().getResourceAsStream("jdbc.properties"));
					// InputStream inputStream = new FileInputStream("/data/ems/conf/jdbc.properties");
					// properties.load(inputStream);
					logger.info("加载配置文件成功，路径：jdbc.properties");
				} catch (IOException e) {
					logger.error("获取 jdbc.properties" + "配置参数出错：", e);
				}
			}
		}
	}

	/**
	 * 
	 * 获取mysql的配置
	 *
	 * @return
	 */
	public static Properties getMySqlProperties() {
		Properties prop = new Properties();
		prop.setProperty(DBConstant.PROP_DRIVERCLASSNAME, properties.getProperty(DBConstant.MYSQL_DRIVERCLASSNAME));
		prop.setProperty(DBConstant.PROP_URL, properties.getProperty(DBConstant.MYSQL_URL));
		prop.setProperty(DBConstant.PROP_USERNAME, properties.getProperty(DBConstant.MYSQL_USERNAME));
		prop.setProperty(DBConstant.PROP_PASSWORD, properties.getProperty(DBConstant.MYSQL_PASSWORD));
		prop.setProperty(DBConstant.PROP_MAXACTIVE, properties.getProperty(DBConstant.MYSQL_MAXACTIVE));
		prop.setProperty(DBConstant.PROP_MAXIDLE, properties.getProperty(DBConstant.MYSQL_MAXIDLE));
		prop.setProperty(DBConstant.PROP_MAXWAIT, properties.getProperty(DBConstant.MYSQL_MAXWAIT));
		return prop;
	}

	/**
	 * 
	 * 获取oracle的配置
	 *
	 * @return
	 */
	public static Properties getOracleProperties() {
		Properties prop = new Properties();
		prop.setProperty(DBConstant.PROP_DRIVERCLASSNAME, properties.getProperty(DBConstant.ORACLE_DRIVERCLASSNAME));
		prop.setProperty(DBConstant.PROP_URL, properties.getProperty(DBConstant.ORACLE_URL));
		prop.setProperty(DBConstant.PROP_USERNAME, properties.getProperty(DBConstant.ORACLE_USERNAME));
		prop.setProperty(DBConstant.PROP_PASSWORD, properties.getProperty(DBConstant.ORACLE_PASSWORD));
		prop.setProperty(DBConstant.PROP_MAXACTIVE, properties.getProperty(DBConstant.ORACLE_MAXACTIVE));
		prop.setProperty(DBConstant.PROP_MAXIDLE, properties.getProperty(DBConstant.ORACLE_MAXIDLE));
		prop.setProperty(DBConstant.PROP_MAXWAIT, properties.getProperty(DBConstant.ORACLE_MAXWAIT));
		return prop;
	}

}
