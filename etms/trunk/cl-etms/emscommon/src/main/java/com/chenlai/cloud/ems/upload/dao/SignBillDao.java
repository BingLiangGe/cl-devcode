/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.upload.dao;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;

import com.chenlai.cloud.ems.upload.utils.SequenceRuleFactory;

/**
 * 签收件数据上传Dao层
 * 
 * @author infi.wang
 */
@Repository
public class SignBillDao {

	@Autowired
	@Qualifier("oracle_jdbcTemplate")
	private JdbcTemplate oracle_jdbcTemplates;

	@Autowired
	@Qualifier("emsMysql_jdbcTemplate")
	private JdbcTemplate emsMysql_jdbcTemplates;

	/**
	 * 2. 新增信丰签收表sql
	 */
	private final static String xfSignBillDataInsertSql = "INSERT INTO tabackorder(orderid,custname,recesite,sendman,recedate,updevice,status,"
			+ "lastflag,qsttype,entersite,enteruser,reason) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

	/**
	 * 3. 新增ems签收表sql（把临时表的数据写入正式表）
	 */
	private final static String emsSignBillHistoryInsertSql = "INSERT INTO signbill_history (signbillid,tenantid,billcode,signname,sitecode,staffcode,createdate,deviceno,"
			+ "photograph,status,comments,seqid,reason,lastflag,centerid,qsttype,statusxf) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	/**
	 * 
	 * 查询ems库中的签收表数据
	 * 
	 * @return 签收件数据
	 * @throws SQLException 抛出sql异常
	 */
	public List<Map<String, Object>> findAllByEMS() throws Exception {
		// 1. 查询ems签收临时表sql
		String emsSignBillQuerySql = "SELECT signbillid,tenantid,billcode,signname,sitecode,staffcode,createdate,deviceno,photograph,status,comments,"
				+ "seqid,reason,lastflag,centerid,qsttype,statusxf FROM signbill";
		return emsMysql_jdbcTemplates.queryForList(emsSignBillQuerySql);
	}

	/**
	 * 
	 * 新增信丰签收数据
	 *
	 * @param signBillData ems扫描表数据
	 * @throws SQLException sql异常抛出
	 */
	public void addTabackOrderForXF(final List<Map<String, Object>> signBillData) throws Exception {
		oracle_jdbcTemplates.batchUpdate(xfSignBillDataInsertSql, new BatchPreparedStatementSetter() {
			public void setValues(PreparedStatement xfps, int i) throws SQLException {
				Map<String, Object> billMap = signBillData.get(i);
				setPreaparedStatementByTabackOrderForXF(xfps, billMap);
			}

			public int getBatchSize() {
				return signBillData.size();
			}
		});
	}

	/**
	 * 
	 * 新增ems签收正式版数据
	 *
	 * @param signBillData ems签收表数据
	 * @param status 状态
	 * @throws SQLException sql异常抛出
	 */
	public void addSignBillHistoryForEMS(final List<Map<String, Object>> signBillData, final Integer status) throws Exception {
		emsMysql_jdbcTemplates.batchUpdate(emsSignBillHistoryInsertSql, new BatchPreparedStatementSetter() {

			public void setValues(PreparedStatement emsps, int i) throws SQLException {
				Map<String, Object> rowMap = signBillData.get(i);
				setPreaparedStatementBySignBillForEMS(emsps, rowMap, status);
			}

			public int getBatchSize() {
				return signBillData.size();
			}
		});
	}

	/**
	 * 
	 * 删除ems签收临时表数据
	 *
	 * @param signBillData 签收件数据
	 * @throws SQLException sql异常抛出
	 */
	public void deleteSignBillForEMS(final List<Map<String, Object>> signBillData) {
		// 4. 删除ems扫描临时表sql
		String emsSignBillDeleteSql = "DELETE FROM signbill WHERE signbillid = ?";

		emsMysql_jdbcTemplates.batchUpdate(emsSignBillDeleteSql, new BatchPreparedStatementSetter() {

			public void setValues(PreparedStatement emsps, int i) throws SQLException {
				emsps.setInt(1, (Integer) signBillData.get(i).get("signbillid"));
			}

			public int getBatchSize() {
				return signBillData.size();
			}
		});
	}

	/**
	 * 
	 * 逐条新增运单
	 *
	 * @param billMap 揽件数据
	 * 
	 */
	public void addTabackOrderForXFBySingle(final Map<String, Object> billMap) throws Exception {
		oracle_jdbcTemplates.update(xfSignBillDataInsertSql, new PreparedStatementSetter() {
			public void setValues(PreparedStatement ps) throws SQLException {
				setPreaparedStatementByTabackOrderForXF(ps, billMap);
			}
		});
	}

	public void addSignBillForEMSBySingle(final Map<String, Object> billMap, final Integer status) {
		emsMysql_jdbcTemplates.update(emsSignBillHistoryInsertSql, new PreparedStatementSetter() {
			public void setValues(PreparedStatement ps) throws SQLException {
				setPreaparedStatementBySignBillForEMS(ps, billMap, status);
			}
		});
	}

	/**
	 * 
	 * 信丰签收表上传，设置sql脚本参数
	 *
	 * @param ps 预编译sql脚本
	 * @param billMap 揽件数据
	 * @throws SQLException 抛出sql异常
	 */
	private void setPreaparedStatementByTabackOrderForXF(PreparedStatement ps, Map<String, Object> billMap) throws SQLException {
		String billCode = (String) billMap.get("billcode");
		ps.setString(1, billCode);
		ps.setString(2, (String) billMap.get("signname"));
		ps.setString(3, (String) billMap.get("sitecode"));
		ps.setString(4, (String) billMap.get("staffcode"));

		ps.setTimestamp(5, (Timestamp) billMap.get("createdate"));
		String deviceno = SequenceRuleFactory.getFormatBarText((String) billMap.get("deviceno"));
		ps.setString(6, deviceno);
		ps.setString(7, (String) billMap.get("statusxf"));

		Boolean lastflag = (Boolean) billMap.get("lastflag");
		Integer lastFlagInt = lastflag ? 1 : 0;
		ps.setInt(8, lastFlagInt);
		ps.setString(9, (String) billMap.get("qsttype"));
		ps.setString(10, (String) billMap.get("sitecode"));
		ps.setString(11, (String) billMap.get("staffcode"));
		// 由于PDA将问题件原因值存到了comments字段，所以问题原因从comments字段获取。
		ps.setString(12, (String) billMap.get("comments"));
	}

	/**
	 * 
	 * EMS签收表历史表写入数据，设置sql脚本参数
	 *
	 * @param ps 预编译sql脚本
	 * @param billMap 揽件数据
	 * @param status 状态
	 * @throws SQLException 抛出sql异常
	 */
	private void setPreaparedStatementBySignBillForEMS(PreparedStatement ps, Map<String, Object> billMap, Integer status) throws SQLException {
		ps.setInt(1, (Integer) billMap.get("signbillid"));
		ps.setInt(2, (Integer) billMap.get("tenantid"));
		ps.setString(3, (String) billMap.get("billcode"));
		ps.setString(4, (String) billMap.get("signname"));
		ps.setString(5, (String) billMap.get("sitecode"));
		ps.setString(6, (String) billMap.get("staffcode"));
		ps.setTimestamp(7, (Timestamp) billMap.get("createdate"));
		ps.setString(8, (String) billMap.get("deviceno"));
		ps.setString(9, (String) billMap.get("photograph"));

		ps.setInt(10, status);

		ps.setString(11, (String) billMap.get("comments"));
		String seqid = SequenceRuleFactory.getSequenceForFixedStartAndLength("YP", String.valueOf(billMap.get("signbillid")), 14);
		ps.setString(12, seqid);
		ps.setString(13, (String) billMap.get("reason"));
		ps.setBoolean(14, (Boolean) billMap.get("lastflag"));
		ps.setString(15, (String) billMap.get("centerid"));
		ps.setString(16, (String) billMap.get("qsttype"));
		ps.setString(17, (String) billMap.get("statusxf"));
	}
}
