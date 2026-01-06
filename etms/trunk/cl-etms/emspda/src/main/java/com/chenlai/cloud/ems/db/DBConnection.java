/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.apache.commons.dbcp.BasicDataSourceFactory;
import org.apache.log4j.Logger;
import org.springframework.jdbc.datasource.DataSourceUtils;

/**
 * 获取数据库链接工具类
 * 
 * @author swing.luo
 */
public class DBConnection {
	/**
	 * Logger
	 */
	private static Logger log = Logger.getLogger(DBConnection.class);

	/**
	 * 在java中，编写数据库连接池需实现java.sql.DataSource接口，每一种数据库连接池都是DataSource接口的实现 DBCP连接池就是java.sql.DataSource接口的一个具体实现
	 */
	private static DataSource mysqlDataSource = null;

	private static DataSource oracleDataSource = null;

	static {
		try {
			mysqlDataSource = BasicDataSourceFactory.createDataSource(DBProperties.getMySqlProperties());
			oracleDataSource = BasicDataSourceFactory.createDataSource(DBProperties.getOracleProperties());
		} catch (Exception e) {
			log.error("初始化数据库配置异常..", e);
		}
	}

	/**
	 * 
	 * 获取Mysql连接
	 *
	 * @return
	 * @throws SQLException
	 */
	public static Connection getMysqlConnection() throws SQLException {
		return DataSourceUtils.getConnection(mysqlDataSource);
	}

	/**
	 * 
	 * 获取Orcle连接
	 *
	 * @return
	 * @throws SQLException
	 */
	public static Connection getOracleConnection() throws SQLException {
		return DataSourceUtils.getConnection(oracleDataSource);
	}

	/**
	 * 
	 * 释放资源
	 *
	 * @param ps
	 * @param result
	 */
	public static void release(PreparedStatement ps, ResultSet result) {
		try {
			if (ps != null && !ps.isClosed()) {
				ps.close();
			}
			if (result != null && !result.isClosed()) {
				result.close();
			}
		} catch (SQLException e) {
			log.error("释放数据库资源异常..", e);
		}
	}

	/**
	 * 
	 * 释放mysql资源
	 *
	 * @param ps
	 * @param result
	 */
	public static void releaseMySqlConn(Connection mysqlConn) {
		DataSourceUtils.releaseConnection(mysqlConn, mysqlDataSource);
	}

	/**
	 * 
	 * 释放oracle连接池
	 *
	 * @param oracleConn
	 */
	public static void releaseOracleConn(Connection oracleConn) {
		DataSourceUtils.releaseConnection(oracleConn, oracleDataSource);
	}
}
