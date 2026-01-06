/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.db;

/**
 * DBCP数据库配置属性
 * 
 * @author swing.luo
 */
public class DBConstant {

	public final static String PROP_DRIVERCLASSNAME = "driverClassName";

	public final static String PROP_URL = "url";

	public final static String PROP_USERNAME = "username";

	public final static String PROP_PASSWORD = "password";

	public final static String PROP_MAXIDLE = "maxIdle";

	public final static String PROP_MAXWAIT = "maxWait";

	public final static String PROP_MAXACTIVE = "maxActive";

	// #JDBC Config ----mysql
	public static String MYSQL_DRIVERCLASSNAME = "jdbc.driverClassName";

	public static String MYSQL_URL = "jdbc.url";

	public static String MYSQL_USERNAME = "jdbc.username";

	public static String MYSQL_PASSWORD = "jdbc.password";

	public static String MYSQL_MAXACTIVE = "jdbc.maxActive";

	public static String MYSQL_MAXIDLE = "jdbc.maxIdle";

	public static String MYSQL_MAXWAIT = "jdbc.maxWait";

	// #JDBC Config ----ORACLE
	public static String ORACLE_DRIVERCLASSNAME = "jdbc.oracle.driverClassName";

	public static String ORACLE_URL = "jdbc.oracle.url";

	public static String ORACLE_USERNAME = "jdbc.oracle.username";

	public static String ORACLE_PASSWORD = "jdbc.oracle.password";

	public static String ORACLE_MAXACTIVE = "jdbc.oracle.maxActive";

	public static String ORACLE_MAXIDLE = "jdbc.oracle.maxIdle";

	public static String ORACLE_MAXWAIT = "jdbc.oracle.maxWait";

}
