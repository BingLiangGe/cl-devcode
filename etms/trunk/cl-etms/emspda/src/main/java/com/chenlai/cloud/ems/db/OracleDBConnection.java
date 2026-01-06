/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.db;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Service;

/**
 * 数据库连接工具类
 * 
 * @author swing.luo
 */
@Service
public class OracleDBConnection {
	@Autowired
	@Qualifier("oracle_jdbcTemplate")
	private static JdbcTemplate oracle_jdbcTemplate;

	/**
	 * Logger
	 */
	private static Logger log = Logger.getLogger(OracleDBConnection.class);

	/**
	 * 
	 * 获取信丰连接
	 *
	 * @return
	 * @throws SQLException
	 */
	public static Connection getConnection() throws SQLException {
		return DataSourceUtils.getConnection(oracle_jdbcTemplate.getDataSource());
	}

	/**
	 * 
	 * 释放资源
	 *
	 * @param ps
	 * @param result
	 */
	public static void release(Connection con) {
		DataSourceUtils.releaseConnection(con, oracle_jdbcTemplate.getDataSource());
	}

	/**
	 * 
	 * 关闭数据库连接
	 *
	 * @param conn
	 */
	public static void close(Connection conn) {
		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} catch (SQLException e) {
			log.error("关闭时数据库连接异常..", e);
		}
	}

}
