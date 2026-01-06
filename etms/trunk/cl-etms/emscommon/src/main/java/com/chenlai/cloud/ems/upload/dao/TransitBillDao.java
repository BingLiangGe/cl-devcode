/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.upload.dao;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;

import com.chenlai.cloud.ems.upload.utils.SequenceRuleFactory;

/**
 * 扫描数据上传Dao层
 * 
 * @author infi.wang
 */
@Repository
public class TransitBillDao {
	@Autowired
	@Qualifier("oracle_jdbcTemplate")
	private JdbcTemplate oracle_jdbcTemplates;

	@Autowired
	@Qualifier("emsMysql_jdbcTemplate")
	private JdbcTemplate emsMysql_jdbcTemplates;

	/**
	 * 2. 新增信丰扫描表sql
	 */
	private final static String xfTaBarScanDataInsertSql = "INSERT INTO tabarscandata(entersite, scanman, scantime, memotext, scantype, siteid, orderid, weight, seqid, "
			+ "sendman, entertime, enteruser, iselect, eweight, lctype) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	/**
	 * 3. 新增ems扫描表sql（把临时表的数据写入正式表）
	 */
	private final static String emsTransitBillHistoryInsertSql = "INSERT INTO transitbill_history (transitbillid, tenantid, operationdate, sitecode, siteoperator, "
			+ "scandate, deviceno, scantype, preornextstation, billcode, transitmode, classtype, destinationcode, weight, quantity, goodstype, emstype, agencyfund, orderreceipt, comments, photograph, "
			+ "status, sendman, entertime, enteruser, iselect, centerid, eweight, lctype, seqid) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	/**
	 * 扫描类型，收件
	 */
	public final static String SCANTYPE_SHOUJIAN = "01";

	/**
	 * 扫描类型，派件
	 */
	public final static String SCANTYPE_PAIJIAN = "04";

	/**
	 * 扫描类型，留仓
	 */
	public final static String SCANTYPE_LIUCANG = "08";

	/**
	 * 
	 * 查询扫描临时表数据
	 *
	 * @return 扫描临时表数据
	 * @throws SQLException sql异常抛出
	 */
	public List<Map<String, Object>> findAllByEMS() throws Exception {
		// 1. 查询ems扫描临时表sql
		String emsTransitBillQuerySql = "SELECT transitbillid, tenantid, operationdate, sitecode, siteoperator, scandate, deviceno, scantype, preornextstation, "
				+ "billcode, transitmode, classtype, destinationcode, weight, quantity, goodstype, emstype, agencyfund, orderreceipt, comments, photograph, "
				+ "status, sendman, entertime, enteruser, iselect, centerid, eweight, lctype, seqid FROM transitbill";
		return emsMysql_jdbcTemplates.queryForList(emsTransitBillQuerySql);
	}

	/**
	 * 
	 * 新增信丰扫描数据
	 *
	 * @param transitBillData ems扫描表数据
	 * @throws SQLException sql异常抛出
	 */
	public void addTaBarScanForXF(final List<Map<String, Object>> transitBillData) throws Exception {
		oracle_jdbcTemplates.batchUpdate(xfTaBarScanDataInsertSql, new BatchPreparedStatementSetter() {
			public void setValues(PreparedStatement xfps, int i) throws SQLException {
				Map<String, Object> rowMap = transitBillData.get(i);
				setPreaparedStatementByTaBarScanForXF(xfps, rowMap);
			}

			public int getBatchSize() {
				return transitBillData.size();
			}
		});
	}

	/**
	 * 
	 * 新增ems扫描正式版数据
	 *
	 * @param transitBillData ems扫描表数据
	 * @param status 状态
	 * @throws SQLException sql异常抛出
	 */
	public void addTransitBillHistoryForEMS(final List<Map<String, Object>> transitBillData, final Integer status) throws Exception {
		emsMysql_jdbcTemplates.batchUpdate(emsTransitBillHistoryInsertSql, new BatchPreparedStatementSetter() {
			public void setValues(PreparedStatement emsps, int i) throws SQLException {
				Map<String, Object> rowMap = transitBillData.get(i);
				setPreaparedStatementByTransitBillForEMS(emsps, rowMap, status);
			}

			public int getBatchSize() {
				return transitBillData.size();
			}
		});
	}

	/**
	 * 
	 * 删除ems扫描临时表数据
	 *
	 * @param transitBillData 扫描表数据
	 * @throws SQLException sql异常抛出
	 */
	public void deleteTransitBillForEMS(final List<Map<String, Object>> transitBillData) {
		// 4. 删除ems扫描临时表sql
		String emsTransitBillDeleteSql = "DELETE FROM transitbill WHERE transitbillid = ?";
		emsMysql_jdbcTemplates.batchUpdate(emsTransitBillDeleteSql, new BatchPreparedStatementSetter() {
			public void setValues(PreparedStatement emsps, int i) throws SQLException {
				emsps.setInt(1, (Integer) transitBillData.get(i).get("transitbillid"));
			}

			public int getBatchSize() {
				return transitBillData.size();
			}
		});
	}

	/**
	 * 
	 * 逐条新增扫描数据,信丰数据表
	 *
	 * @param billMap 揽件数据
	 * 
	 */
	public void addTaBarScanForXFBySingle(final Map<String, Object> billMap) throws Exception {
		oracle_jdbcTemplates.update(xfTaBarScanDataInsertSql, new PreparedStatementSetter() {
			public void setValues(PreparedStatement ps) throws SQLException {
				setPreaparedStatementByTaBarScanForXF(ps, billMap);
			}
		});
	}

	/**
	 * 
	 * 逐条新增扫描数据到扫描历史记录表
	 *
	 * @param billMap 揽件数据
	 * @param status 状态
	 */
	public void addTransitBillForEMSBySingle(final Map<String, Object> billMap, final Integer status) {
		emsMysql_jdbcTemplates.update(emsTransitBillHistoryInsertSql, new PreparedStatementSetter() {
			public void setValues(PreparedStatement ps) throws SQLException {
				setPreaparedStatementByTransitBillForEMS(ps, billMap, status);
			}
		});
	}

	/**
	 * 
	 * 信丰扫描表上传，设置sql脚本参数
	 *
	 * @param ps 预编译sql脚本
	 * @param billMap 扫描数据
	 * @throws SQLException 抛出sql异常
	 */
	private void setPreaparedStatementByTaBarScanForXF(PreparedStatement ps, Map<String, Object> billMap) throws SQLException {
		String scanType = (String) billMap.get("scantype");
		String preornextstation = (String) billMap.get("preornextstation");
		// 信丰 01= 收件扫描 ，04=派件扫描。 在收件，派件扫描的情况下，下一站字段用来存储业务员编号
		if (SCANTYPE_SHOUJIAN.equals(scanType) || SCANTYPE_PAIJIAN.equals(scanType)) {
			ps.setString(6, null); // 站点参数
			ps.setString(10, preornextstation); // 业务员参数
		} else {
			ps.setString(6, preornextstation); // 站点参数
			ps.setString(10, (String) billMap.get("sendman"));// 业务员参数
		}
		// 信丰 08= 留仓扫描 ，留仓扫描清空下， preornextstation字段用来存储留仓原因
		ps.setString(15, (String) billMap.get("lctype")); // 留仓原因
//		if (SCANTYPE_LIUCANG.equals(scanType)) {
//			ps.setString(6, null); // 站点参数
//			ps.setString(15, preornextstation); // 留仓原因
//		} else {
//			// 其他扫描，留仓原因设置null
//			ps.setString(15, null); // 留仓原因
//		}
		ps.setString(1, (String) billMap.get("sitecode"));
		ps.setString(2, (String) billMap.get("siteoperator"));
		ps.setTimestamp(3, (Timestamp) billMap.get("scandate"));
		ps.setString(4, (String) billMap.get("deviceno"));
		ps.setString(5, scanType);
		ps.setString(6, (String) billMap.get("preornextstation"));
		ps.setString(7, (String) billMap.get("billcode"));
		double weight = 0;
		Object weightObj = billMap.get("weight");
		if (weightObj != null) {
			weight = NumberUtils.toDouble(weightObj.toString());
		}
		ps.setDouble(8, weight);
		String seqid = SequenceRuleFactory.getSequenceForFixedStartAndLength("YP", String.valueOf(billMap.get("transitbillid")), 14);
		ps.setString(9, seqid);
		Timestamp enterTime = new Timestamp(System.currentTimeMillis());
		ps.setTimestamp(11, enterTime);
		ps.setString(12, (String) billMap.get("siteoperator"));
		Integer iselect = null;
		Object iselectObj = billMap.get("iselect");
		if (iselectObj != null) {
			iselect = NumberUtils.toInt(iselectObj.toString());
		} else {
			iselect = 0;
		}
		ps.setInt(13, iselect);
		ps.setBigDecimal(14, (BigDecimal) billMap.get("eweight"));
	}

	/**
	 * 
	 * EMS扫描表历史表写入数据，设置sql脚本参数
	 *
	 * @param ps 预编译sql脚本
	 * @param billMap 扫描数据
	 * @param status 状态
	 * @throws SQLException 抛出sql异常
	 */
	private void setPreaparedStatementByTransitBillForEMS(PreparedStatement ps, Map<String, Object> billMap, Integer status) throws SQLException {
		ps.setInt(1, (Integer) billMap.get("transitbillid"));
		ps.setInt(2, (Integer) billMap.get("tenantid"));
		ps.setTimestamp(3, (Timestamp) billMap.get("operationdate"));
		ps.setString(4, (String) billMap.get("sitecode"));
		ps.setString(5, (String) billMap.get("siteoperator"));
		ps.setTimestamp(6, (Timestamp) billMap.get("scandate"));
		ps.setString(7, (String) billMap.get("deviceno"));
		ps.setString(8, (String) billMap.get("scantype"));
		ps.setString(9, (String) billMap.get("preornextstation"));
		ps.setString(10, (String) billMap.get("billcode"));
		ps.setString(11, (String) billMap.get("transitmode"));

		ps.setString(12, (String) billMap.get("classtype"));
		ps.setString(13, (String) billMap.get("destinationcode"));
		double weight = 0;
		Object weightObj = billMap.get("weight");
		if (weightObj != null) {
			weight = NumberUtils.toDouble(weightObj.toString());
		}
		Integer quantity = 0;
		Object quantityObj = billMap.get("quantity");
		if (quantityObj != null) {
			quantity = NumberUtils.toInt(quantityObj.toString());
		}
		ps.setDouble(14, weight);
		ps.setDouble(15, quantity);
		ps.setString(16, (String) billMap.get("goodstype"));
		ps.setString(17, (String) billMap.get("emstype"));
		ps.setString(18, (String) billMap.get("agencyfund"));
		ps.setString(19, (String) billMap.get("orderreceipt"));
		ps.setString(20, (String) billMap.get("comments"));
		Integer photograph = null;
		Object photographObj = billMap.get("photograph");
		if (photographObj != null) {
			photograph = NumberUtils.toInt(photographObj.toString());
		} else {
			photograph = 0;
		}
		ps.setInt(21, photograph);

		ps.setInt(22, status);
		ps.setString(23, (String) billMap.get("sendman"));
		ps.setTimestamp(24, (Timestamp) billMap.get("entertime"));
		ps.setString(25, (String) billMap.get("enteruser"));
		Integer iselect = null;
		Object iselectObj = billMap.get("iselect");
		if (iselectObj != null) {
			iselect = NumberUtils.toInt(iselectObj.toString());
		} else {
			iselect = 0;
		}
		ps.setInt(26, iselect);
		ps.setString(27, (String) billMap.get("centerid"));
		ps.setBigDecimal(28, (BigDecimal) billMap.get("eweight"));
		ps.setString(29, (String) billMap.get("lctype"));
		String seqid = SequenceRuleFactory.getSequenceForFixedStartAndLength("YP", String.valueOf(billMap.get("transitbillid")), 14);
		ps.setString(30, seqid);
	}

}
