/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSessionFactory;

/**
 * JDBC数据库操作类
 * 
 * @auther piano.pi
 */
public class BizDao {

	/**
	 * 
	 */
	private SqlSessionFactory sqlSessionFactory;

	public BizDao(SqlSessionFactory sqlSessionFactory) {
		super();
		this.sqlSessionFactory = sqlSessionFactory;
	}

	/**
	 * 
	 * 根据输入SQL,条件参数list, 返回查询结果集
	 *
	 * @param sql
	 * @param list
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String, Object>> findBySQL(String sql, List<Object> list) throws SQLException {
		PreparedStatement ps = executeSQL(sql, list);
		ResultSet rs = ps.executeQuery();
		List<Map<String, Object>> reList = new ArrayList<Map<String, Object>>();
		while (rs.next()) {
			Map<String, Object> map = new HashMap<String, Object>();
			ResultSetMetaData rsmt = rs.getMetaData();
			int j = 1;
			while (j < rsmt.getColumnCount() + 1) {
				Object o = rs.getObject(j);
				map.put(rsmt.getColumnLabel(j), o);
				j++;
			}
			reList.add(map);
		}
		return reList;
	}

	/**
	 * 
	 * 执行方法,传入SQL,参数list.返回PreparedStatement
	 *
	 * @param sql
	 * @param list
	 * @return
	 * @throws SQLException
	 */
	private PreparedStatement executeSQL(String sql, List<Object> list) throws SQLException {
		PreparedStatement ps = sqlSessionFactory.openSession().getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
		int i = 1;
		for (Object object : list) {
			ps.setObject(i++, object);
		}
		return ps;
	}

	/**
	 * 
	 * 根据输入SQL,条件参数list, 执行更新操作.
	 *
	 * @param sql
	 * @param queryList
	 * @throws SQLException
	 */
	public void updateBySQL(String sql, List<Object> queryList) throws SQLException {
		PreparedStatement ps = executeSQL(sql, queryList);
		ps.executeUpdate();
	}

	/**
	 * 
	 * 根据输入SQL,条件参数list, 执行插入操作.
	 *
	 * @param sql
	 * @param queryList
	 * @throws SQLException
	 */
	public Integer insertBySQL(String sql, List<Object> queryList) throws SQLException {
		PreparedStatement ps = executeSQL(sql, queryList);
		ps.executeUpdate();
		ResultSet rs = ps.getGeneratedKeys();
		while (rs.next()) {
			return rs.getInt(1);
		}
		return 0;
	}

	/**
	 * 
	 * 根据输入SQL,条件参数list, 执行删除操作.
	 *
	 * @param sql
	 * @param queryList
	 * @throws SQLException
	 */
	public void deleteBySQL(String sql, List<Object> queryList) throws SQLException {
		PreparedStatement ps = executeSQL(sql, queryList);
		ps.executeUpdate();
	}

}
