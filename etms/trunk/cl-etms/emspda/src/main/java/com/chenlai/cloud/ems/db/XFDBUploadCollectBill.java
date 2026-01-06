/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.db;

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
 * 信丰数据上传：揽件表（collectbill）
 * 
 * @author infi.wang
 */
@Service("XFDBUploadCollectBill")
public class XFDBUploadCollectBill {
	@Autowired
	@Qualifier("oracle_jdbcTemplate")
	private JdbcTemplate oracle_jdbcTemplates;

	@Autowired
	@Qualifier("emsMysql_jdbcTemplate")
	private JdbcTemplate emsMysql_jdbcTemplates;

	/**
	 * 
	 * 上传揽件表 ems：collectbill 对应 信丰：taorderinfo
	 *
	 */
	public void uploadCollectBillService() {

		// 1. 查询ems扫描临时表sql
		String emsCollectBillQuerySql = "SELECT collectbillid,tenantid,billcode,operationdate,sitecode,staffcode,collectdate,deviceno,"
				+ "destinationcode,customercode,weight,quantity,paymentterm,paymenttype,freight,agencyfund,emstype,goodstype,servicemode,"
				+ "returnno,assessment,insurancefee,messagenotice,photograph,status,comments,customertel,seqid,tranchannel,goodsmtype FROM collectbill";
		// 2. 新增信丰揽件表sql
		String xfTaorderInfoInsertSql = "INSERT INTO taorderinfo(orderid,sendsite,senddate,goodsid,recearea,exptype,tranchannel,matttype,"
				+ "servingid,getman,packnum,weight,readweight,moneyvalue,paymentid,paymenttype,money,goodsmoney,goodsmtype,entersite,"
				+ "enteruser,entertime,memotext,smrectel,insurancefee,recesite,sendpaysite,sendpaycenter,recepaysite,recepaycenter,sendarea) "
				+ "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		// 3. 新增ems揽件表sql（把临时表的数据写入正式表）
		String emsCollectBillHistoryInsertSql = "INSERT INTO collectbill_history (collectbillid,tenantid,billcode,operationdate,sitecode,"
				+ "staffcode,collectdate,deviceno,destinationcode,customercode,weight,quantity,paymentterm,paymenttype,freight,agencyfund,"
				+ "emstype,goodstype,servicemode,returnno,assessment,insurancefee,messagenotice,photograph,status,comments,customertel,seqid,"
				+ "tranchannel,goodsmtype) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		// 4. 删除ems扫描临时表sql
		String emsCollectBillDeleteSql = "DELETE FROM collectbill WHERE collectbillid = ?";

		// 5. 通过目的地查询目的网点
		String xfQueryRecesite = "SELECT ofsite from v_areainfo WHERE areaid = ? ";
		// 6. 通过目的网点或者寄件网点查询【财务中心】和【财务网点】
		String xfQueryPayCenter = "SELECT paycenter from v_siteinfo where siteid = ?";

		List<Map<String, Object>> rowData = emsMysql_jdbcTemplates.queryForList(emsCollectBillQuerySql);
		try {
			addTaorderInfoForXF(xfTaorderInfoInsertSql, rowData, xfQueryRecesite, xfQueryPayCenter);
			addCollectBillHistoryForEMS(emsCollectBillHistoryInsertSql, rowData);
			deleteCollectBillForEMS(emsCollectBillDeleteSql, rowData);
		} catch (SQLException e) {
			e.printStackTrace();

		}
	}

	/**
	 * 
	 * 新增信丰扫描数据
	 *
	 * @param xfTaorderInfoInsertSql 信丰新增揽件表的sql
	 * @param rowData ems揽件表数据
	 * @param xfQueryRecesite 通过目的地查询目的网点
	 * @param xfQueryPayCenter 通过目的网点或者寄件网点查询【财务中心】和【财务网点】
	 * @throws SQLException sql异常抛出
	 */
	private void addTaorderInfoForXF(String xfTaorderInfoInsertSql, final List<Map<String, Object>> rowData, final String xfQueryRecesite,
			final String xfQueryPayCenter) throws SQLException {
		oracle_jdbcTemplates.batchUpdate(xfTaorderInfoInsertSql, new BatchPreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement xfps, int i) throws SQLException {

				Map<String, Object> rowdata = rowData.get(i);
				xfps.setString(1, (String) rowdata.get("billcode"));
				// 寄件网点
				String sitecode = (String) rowdata.get("sitecode");
				xfps.setString(2, sitecode);
				xfps.setTimestamp(3, (Timestamp) rowdata.get("collectdate"));
				xfps.setString(4, (String) rowdata.get("returnno"));
				// 目的地编号
				String destinationcode = (String) rowdata.get("destinationcode");
				xfps.setString(5, destinationcode);
				xfps.setString(6, (String) rowdata.get("emstype"));
				xfps.setString(7, (String) rowdata.get("tranchannel"));
				xfps.setString(8, (String) rowdata.get("goodstype"));
				xfps.setString(9, (String) rowdata.get("servicemode"));
				xfps.setString(10, (String) rowdata.get("staffcode"));
				Double quantityBig = (Double) rowdata.get("quantity");

				xfps.setInt(11, quantityBig.intValue());
				xfps.setDouble(12, (Double) rowdata.get("weight"));
				xfps.setDouble(13, (Double) rowdata.get("weight"));
				xfps.setString(14, ((Double) rowdata.get("assessment")).toString());
				xfps.setString(15, (String) rowdata.get("paymentterm"));
				xfps.setString(16, (String) rowdata.get("paymenttype"));
				xfps.setDouble(17, (Double) rowdata.get("freight"));
				xfps.setDouble(18, (Double) rowdata.get("agencyfund"));
				xfps.setString(19, (String) rowdata.get("goodsmtype"));
				xfps.setString(20, (String) rowdata.get("sitecode"));
				xfps.setString(21, (String) rowdata.get("staffcode"));
				xfps.setTimestamp(22, (Timestamp) rowdata.get("collectdate"));// operationdate在ems库中是字符类型
				xfps.setString(23, (String) rowdata.get("comments"));
				xfps.setString(24, (String) rowdata.get("messagenotice"));
				xfps.setDouble(25, (Double) rowdata.get("insurancefee"));

				// 目的地网点
				List<Map<String, Object>> recesiteData = oracle_jdbcTemplates.queryForList(xfQueryRecesite, destinationcode);
				String recesite = (String) recesiteData.get(0).get("ofsite");
				xfps.setString(26, recesite);

				// 寄件财务中心
				List<Map<String, Object>> sendPayData = oracle_jdbcTemplates.queryForList(xfQueryPayCenter, sitecode);
				String paySite = (String) sendPayData.get(0).get("paycenter");
				xfps.setString(27, paySite);
				xfps.setString(28, paySite);
				// 目的地财务中心
				List<Map<String, Object>> recePayData = oracle_jdbcTemplates.queryForList(xfQueryPayCenter, recesite);
				String recepaySite = (String) recePayData.get(0).get("paycenter");
				xfps.setString(29, recepaySite);
				xfps.setString(30, recepaySite);
				xfps.setString(31, (String) rowdata.get("sitecode"));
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
	 * @param emsTransitBillHistoryInsertSql ms新增揽件表sql语句
	 * @param rowData ems揽件表数据
	 * @throws SQLException sql异常抛出
	 */
	private void addCollectBillHistoryForEMS(String emsCollectBillHistoryInsertSql, final List<Map<String, Object>> rowData) throws SQLException {
		emsMysql_jdbcTemplates.batchUpdate(emsCollectBillHistoryInsertSql, new BatchPreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement emsps, int i) throws SQLException {
				Map<String, Object> rowMap = rowData.get(i);
				emsps.setInt(1, (Integer) rowMap.get("collectbillid"));
				emsps.setInt(2, (Integer) rowMap.get("tenantid"));
				emsps.setString(3, (String) rowMap.get("billcode"));
				emsps.setTimestamp(4, (Timestamp) rowMap.get("operationdate"));
				emsps.setString(5, (String) rowMap.get("sitecode"));
				emsps.setString(6, (String) rowMap.get("staffcode"));
				emsps.setTimestamp(7, (Timestamp) rowMap.get("collectdate"));
				emsps.setString(8, (String) rowMap.get("deviceno"));
				emsps.setString(9, (String) rowMap.get("destinationcode"));
				emsps.setString(10, (String) rowMap.get("customercode"));
				emsps.setDouble(11, (Double) rowMap.get("weight"));
				emsps.setDouble(12, (Double) rowMap.get("quantity"));
				emsps.setString(13, (String) rowMap.get("paymentterm"));
				emsps.setString(14, (String) rowMap.get("paymenttype"));
				emsps.setDouble(15, (Double) rowMap.get("freight"));
				emsps.setDouble(16, (Double) rowMap.get("agencyfund"));
				emsps.setString(17, (String) rowMap.get("emstype"));
				emsps.setString(18, (String) rowMap.get("goodstype"));
				emsps.setString(19, (String) rowMap.get("servicemode"));
				emsps.setString(20, (String) rowMap.get("returnno"));
				emsps.setDouble(21, (Double) rowMap.get("assessment"));
				emsps.setDouble(22, (Double) rowMap.get("insurancefee"));
				emsps.setString(23, (String) rowMap.get("messagenotice"));
				emsps.setInt(24, (Integer) rowMap.get("photograph"));
				emsps.setInt(25, (Integer) rowMap.get("status"));
				emsps.setString(26, (String) rowMap.get("comments"));
				emsps.setString(27, (String) rowMap.get("customertel"));
				emsps.setString(28, (String) rowMap.get("seqid"));
				emsps.setString(29, (String) rowMap.get("tranchannel"));
				emsps.setString(30, (String) rowMap.get("goodsmtype"));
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
	private void deleteCollectBillForEMS(String emsCollectBillDeleteSql, final List<Map<String, Object>> rowData) throws SQLException {
		emsMysql_jdbcTemplates.batchUpdate(emsCollectBillDeleteSql, new BatchPreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement emsps, int i) throws SQLException {
				emsps.setInt(1, (Integer) rowData.get(i).get("collectbillid"));
			}

			@Override
			public int getBatchSize() {
				return rowData.size();
			}
		});
	}

}
