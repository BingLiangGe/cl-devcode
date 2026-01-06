/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.db;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * 信丰数据上传：揽件表（collectbill），签收扫描表(signbill),扫描表(transitbill)
 * 
 * @author infi.wang
 */
@Service("XFDBUpload")
public class XFDBUpload {
	@Autowired
	@Qualifier("oracle_jdbcTemplate")
	private JdbcTemplate oracle_jdbcTemplates;

	@Autowired
	@Qualifier("emsMysql_jdbcTemplate")
	private JdbcTemplate emsMysql_jdbcTemplates;

	/**
	 * 
	 * 上传扫描表 ems：transitbill 对应 信丰：TaBarScanData
	 *
	 */
	public void uploadTransitBillService() {

		// 1. 查询ems扫描临时表sql
		String emsTransitBillQuerySql = "SELECT transitbillid, tenantid, operationdate, sitecode, siteoperator, scandate, deviceno, scantype, preornextstation, "
				+ "billcode, transitmode, classtype, destinationcode, weight, quantity, goodstype, emstype, agencyfund, orderreceipt, comments, photograph, "
				+ "status, sendman, entertime, enteruser, iselect, centerid, eweight, lctype, seqid FROM transitbill";
		// 2. 新增信丰扫描表sql
		String xfTaBarScanDataInsertSql = "INSERT INTO tabarscandata(entersite, scanman, scantime, memotext, scantype, siteid, orderid, weight, seqid, "
				+ "sendman, entertime, enteruser, iselect, centerid, eweight, lctype) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		// 3. 新增ems扫描表sql（把临时表的数据写入正式表）
		String emsTransitBillHistoryInsertSql = "INSERT INTO transitbill_history (transitbillid, tenantid, operationdate, sitecode, siteoperator, scandate, deviceno, scantype, preornextstation, "
				+ "billcode, transitmode, classtype, destinationcode, weight, quantity, goodstype, emstype, agencyfund, orderreceipt, comments, photograph, "
				+ "status, sendman, entertime, enteruser, iselect, centerid, eweight, lctype, seqid) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		// 4. 删除ems扫描临时表sql
		String emsTransitBillDeleteSql = "DELETE FROM transitbill WHERE transitbillid = ?";

		List<Map<String, Object>> rowData = emsMysql_jdbcTemplates.queryForList(emsTransitBillQuerySql);
		try {
			addTaBarScanDataForXF(xfTaBarScanDataInsertSql, rowData);
			addTransitBillHistoryForEMS(emsTransitBillHistoryInsertSql, rowData);
			deleteTransitBillForEMS(emsTransitBillDeleteSql, rowData);
		} catch (SQLException e) {
			e.printStackTrace();

		}
	}

	/**
	 * 
	 * 新增信丰扫描数据
	 *
	 * @param xfTaBarScanDataInsertSql 信丰新增扫描表的sql
	 * @param rowData ems扫描表数据
	 * @throws SQLException sql异常抛出
	 */
	private void addTaBarScanDataForXF(String xfTaBarScanDataInsertSql, final List<Map<String, Object>> rowData) throws SQLException {
		oracle_jdbcTemplates.batchUpdate(xfTaBarScanDataInsertSql, new BatchPreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement xfps, int i) throws SQLException {
				xfps.setString(1, (String) rowData.get(i).get("sitecode"));
				xfps.setString(2, (String) rowData.get(i).get("siteoperator"));
				xfps.setTimestamp(3, (Timestamp) rowData.get(i).get("scandate"));
				xfps.setString(4, (String) rowData.get(i).get("deviceno"));
				xfps.setString(5, (String) rowData.get(i).get("scantype"));
				xfps.setString(6, (String) rowData.get(i).get("preornextstation"));
				xfps.setString(7, (String) rowData.get(i).get("billcode"));
				xfps.setDouble(8, (double) rowData.get(i).get("weight"));
				String seqid = SequenceRuleFactory.getSequenceForFixedStartAndLength("YP", String.valueOf(rowData.get(i).get("transitbillid")), 14);
				xfps.setString(9, seqid);
				xfps.setString(10, (String) rowData.get(i).get("sendman"));

				Timestamp enterTime = new Timestamp(System.currentTimeMillis());
				xfps.setTimestamp(11, enterTime);
				xfps.setString(12, (String) rowData.get(i).get("enteruser"));
				xfps.setInt(13, (Integer) rowData.get(i).get("iselect"));
				xfps.setString(14, (String) rowData.get(i).get("centerid"));
				xfps.setBigDecimal(15, (BigDecimal) rowData.get(i).get("eweight"));
				xfps.setString(16, (String) rowData.get(i).get("lctype")); // 添加与执行sql
			}

			@Override
			public int getBatchSize() {
				return rowData.size();
			}
		});
	}

	/**
	 * 
	 * 新增ems扫描正式版数据
	 *
	 * @param emsTransitBillHistoryInsertSql ms新增扫描表sql语句
	 * @param rowData ems扫描表数据
	 * @throws SQLException sql异常抛出
	 */
	private void addTransitBillHistoryForEMS(String emsTransitBillHistoryInsertSql, final List<Map<String, Object>> rowData) throws SQLException {
		emsMysql_jdbcTemplates.batchUpdate(emsTransitBillHistoryInsertSql, new BatchPreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement emsps, int i) throws SQLException {
				emsps.setInt(1, (Integer) rowData.get(i).get("transitbillid"));
				emsps.setInt(2, (Integer) rowData.get(i).get("tenantid"));
				emsps.setTimestamp(3, (Timestamp) rowData.get(i).get("operationdate"));
				emsps.setString(4, (String) rowData.get(i).get("sitecode"));
				emsps.setString(5, (String) rowData.get(i).get("siteoperator"));
				emsps.setTimestamp(6, (Timestamp) rowData.get(i).get("scandate"));
				emsps.setString(7, (String) rowData.get(i).get("deviceno"));
				emsps.setString(8, (String) rowData.get(i).get("scantype"));
				emsps.setString(9, (String) rowData.get(i).get("preornextstation"));
				emsps.setString(10, (String) rowData.get(i).get("billcode"));
				emsps.setDouble(11, (double) rowData.get(i).get("transitmode"));
				emsps.setString(12, (String) rowData.get(i).get("classtype"));
				emsps.setString(13, (String) rowData.get(i).get("destinationcode"));
				emsps.setDouble(14, (double) rowData.get(i).get("weight"));
				emsps.setDouble(15, (double) rowData.get(i).get("quantity"));
				emsps.setString(16, (String) rowData.get(i).get("goodstype"));
				emsps.setString(17, (String) rowData.get(i).get("emstype"));
				emsps.setString(18, (String) rowData.get(i).get("agencyfund"));
				emsps.setString(19, (String) rowData.get(i).get("orderreceipt"));
				emsps.setString(20, (String) rowData.get(i).get("comments"));
				emsps.setInt(21, (Integer) rowData.get(i).get("photograph"));
				emsps.setInt(22, (Integer) rowData.get(i).get("status"));
				emsps.setString(23, (String) rowData.get(i).get("sendman"));
				emsps.setTimestamp(24, (Timestamp) rowData.get(i).get("entertime"));
				emsps.setString(25, (String) rowData.get(i).get("enteruser"));
				emsps.setInt(26, (Integer) rowData.get(i).get("iselect"));
				emsps.setString(27, (String) rowData.get(i).get("centerid"));
				emsps.setBigDecimal(28, (BigDecimal) rowData.get(i).get("eweight"));
				emsps.setString(29, (String) rowData.get(i).get("lctype"));
				emsps.setString(30, (String) rowData.get(i).get("seqid"));
			}

			@Override
			public int getBatchSize() {
				return rowData.size();
			}
		});
	}

	/**
	 * 
	 * 删除ems扫描临时表数据
	 *
	 * @param emsTransitBillDeleteSql ems删除扫描临时表sql语句
	 * @throws SQLException sql异常抛出
	 */
	private void deleteTransitBillForEMS(String emsTransitBillDeleteSql, final List<Map<String, Object>> rowData) throws SQLException {
		emsMysql_jdbcTemplates.batchUpdate(emsTransitBillDeleteSql, new BatchPreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement emsps, int i) throws SQLException {
				emsps.setInt(1, (Integer) rowData.get(i).get("transitbillid"));
			}

			@Override
			public int getBatchSize() {
				return rowData.size();
			}
		});
	}

}
