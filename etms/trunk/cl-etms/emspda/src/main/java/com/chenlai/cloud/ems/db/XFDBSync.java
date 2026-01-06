package com.chenlai.cloud.ems.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

/**
 * 数据同步测试类
 * 
 * @author swing.luo
 */
public class XFDBSync {

	/**
	 * 
	 * 将信丰的用户资料全部导入到本地库
	 *
	 */
	public static void syncUser() {
		Connection xfconn = null;
		Connection emsconn = null;
		PreparedStatement emsps = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			xfconn = DBConnection.getOracleConnection();
			emsconn = DBConnection.getMysqlConnection();
			emsconn.setAutoCommit(false);// 不设置默认提交
			ps = xfconn.prepareStatement("select empid,empname,barpwd,isbaruser,siteid,status,modifytime,centerflag from v_employeeinfo");
			rs = ps.executeQuery();
			String insertSQL = "INSERT INTO user 	( tenantid, usercode, username, sitecode, status, updatetime, isbaruser,rolename,syntime) VALUES( 1, ?,?, ?,?, ?, ? , ?,?)";
			int i = 0;
			while (rs.next()) {
				emsps = emsconn.prepareStatement(insertSQL);
				emsps.setString(1, rs.getString("empid"));
				emsps.setString(2, rs.getString("empname"));
				emsps.setString(3, rs.getString("siteid"));
				emsps.setInt(4, rs.getInt("status"));
				emsps.setTimestamp(5, rs.getTimestamp("modifytime"));
				emsps.setInt(6, rs.getInt("isbaruser"));
				emsps.setString(7, rs.getString("centerflag"));
				emsps.setTimestamp(8, new Timestamp(new java.util.Date().getTime()));
				emsps.execute();
				i++;
			}
			// 提交数据
			emsconn.commit();
			System.out.println("成功同步(" + i + ")条记录。。");
		} catch (SQLException e) {
			try {
				// 事物回滚
				emsconn.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		} finally {
			DBConnection.release(ps, rs);
			DBConnection.release(emsps, null);
			// 放回连接池
			DBConnection.releaseOracleConn(xfconn);
			DBConnection.releaseMySqlConn(emsconn);
			xfconn = null;
			emsconn = null;
			emsps = null;
			ps = null;
			rs = null;
		}
	}

	/***
	 * 
	 * 将信丰的站点信息全部导入到本地库
	 *
	 */
	public static void syncSite() {
		Connection xfconn = null;
		Connection emsconn = null;
		PreparedStatement emsps = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			xfconn = DBConnection.getOracleConnection();
			emsconn = DBConnection.getMysqlConnection();
			emsconn.setAutoCommit(false);// 不设置默认提交
			ps = xfconn.prepareStatement("select siteid,sitename,province,typeid, paycenter,status,modifytime,enableflag  from v_siteinfo");
			rs = ps.executeQuery();
			String insertSQL = "INSERT INTO site (tenantid, sitecode, sitename, province,  status, updatetime, paycenter,syntime)VALUES(1 , ? , ?, ?, ? , ? , ? ,?)";
			int i = 0;
			while (rs.next()) {
				emsps = emsconn.prepareStatement(insertSQL);
				emsps.setString(1, rs.getString("siteid"));
				emsps.setString(2, rs.getString("sitename"));
				emsps.setString(3, rs.getString("province"));
				emsps.setInt(4, rs.getInt("status"));
				emsps.setTimestamp(5, rs.getTimestamp("modifytime"));
				emsps.setString(6, rs.getString("paycenter"));
				emsps.setTimestamp(7, new Timestamp(new java.util.Date().getTime()));
				emsps.execute();
				i++;
			}
			// 提交数据
			emsconn.commit();
			System.out.println("成功同步(" + i + ")条记录。。");
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// 关闭
			DBConnection.release(ps, rs);
			DBConnection.release(emsps, null);
			// 放回连接池
			DBConnection.releaseOracleConn(xfconn);
			DBConnection.releaseMySqlConn(emsconn);
			xfconn = null;
			emsconn = null;
			emsps = null;
			ps = null;
			rs = null;
		}
	}
}
