/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.upload.dao;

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
 * 揽件数据上传Dao层
 * 
 * @author infi.wang
 */
@Repository
public class CollectBillDao {
	@Autowired
	@Qualifier("oracle_jdbcTemplate")
	private JdbcTemplate oracle_jdbcTemplates;

	@Autowired
	@Qualifier("emsMysql_jdbcTemplate")
	private JdbcTemplate emsMysql_jdbcTemplates;

	/**
	 * 2. 新增信丰揽件表sql
	 */
	private final static String xfTaorderInfoInsertSql = "INSERT INTO taorderinfo(orderid,sendsite,senddate,goodsid,recearea,exptype,tranchannel,matttype,"
			+ "servingid,getman,packnum,weight,readweight,moneyvalue,paymentid,paymenttype,money,goodstmoney,goodsmtype,entersite,"
			+ "enteruser,entertime,memotext,smrectel,insurancefee) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	/**
	 * 3. 新增ems揽件表sql（把临时表的数据写入正式表）
	 */
	private final static String emsCollectBillHistoryInsertSql = "INSERT INTO collectbill_history (collectbillid,tenantid,billcode,operationdate,sitecode,"
			+ "staffcode,collectdate,deviceno,destinationcode,customercode,weight,quantity,paymentterm,paymenttype,freight,agencyfund,"
			+ "emstype,goodstype,servicemode,returnno,assessment,insurancefee,messagenotice,photograph,status,comments,customertel,"
			+ "tranchannel,goodsmtype,goodsname) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	/**
	 *
	 * 查询ems揽件临时表
	 *
	 * @return 揽件数据
	 * @throws SQLException sql异常排除
	 */
	public List<Map<String, Object>> findAllByEMS() throws SQLException {
		// 1. 查询ems揽件临时表sql
		String emsCollectBillQuerySql = "SELECT collectbillid,tenantid,billcode,operationdate,sitecode,staffcode,collectdate,deviceno,"
				+ "destinationcode,customercode,weight,quantity,paymentterm,paymenttype,freight,agencyfund,emstype,goodstype,servicemode,"
				+ "returnno,assessment,insurancefee,messagenotice,photograph,status,comments,customertel,tranchannel,goodsmtype,goodsname FROM collectbill";
		return emsMysql_jdbcTemplates.queryForList(emsCollectBillQuerySql);
	}

	/**
	 * 
	 * 新增信丰揽件表到信丰的库
	 *
	 * @param collectBillData 揽件临时表数据
	 * @throws SQLException sql异常排除
	 */
	public void addTaorderInfoForXF(final List<Map<String, Object>> collectBillData) throws Exception {
		oracle_jdbcTemplates.batchUpdate(xfTaorderInfoInsertSql, new BatchPreparedStatementSetter() {
			public void setValues(PreparedStatement xfps, int i) throws SQLException {
				Map<String, Object> rowMap = collectBillData.get(i);
				setPreaparedStatementByTaorderInfoForXF(xfps, rowMap);
			}

			public int getBatchSize() {
				return collectBillData.size();
			}
		});

	}

	/**
	 * 
	 * 新增ems揽件表数据
	 *
	 * @param collectBillData ems揽件临时表数据
	 * @param status 状态
	 * @throws SQLException sql异常排除
	 */
	public void addCollectBillHistory(final List<Map<String, Object>> collectBillData, final Integer status) {
		emsMysql_jdbcTemplates.batchUpdate(emsCollectBillHistoryInsertSql, new BatchPreparedStatementSetter() {
			public void setValues(PreparedStatement emsps, int i) throws SQLException {
				Map<String, Object> rowMap = collectBillData.get(i);
				setPreaparedStatementByCollectBillForEMS(emsps, rowMap, status);
			}

			public int getBatchSize() {
				return collectBillData.size();
			}
		});
	}

	/**
	 * 
	 * 删除ems揽件临时表数据
	 *
	 * @param collectBillData 揽件临时表数据
	 * @throws SQLException sql异常排除
	 */
	public void deleteCollectBill(final List<Map<String, Object>> collectBillData) {
		// 4. 删除ems揽件临时表sql
		String emsCollectBillDeleteSql = "DELETE FROM collectbill WHERE collectbillid = ?";
		emsMysql_jdbcTemplates.batchUpdate(emsCollectBillDeleteSql, new BatchPreparedStatementSetter() {
			public void setValues(PreparedStatement emsps, int i) throws SQLException {
				emsps.setInt(1, (Integer) collectBillData.get(i).get("collectbillid"));
			}

			public int getBatchSize() {
				return collectBillData.size();
			}
		});
	}

	/**
	 * 
	 * 逐条新增运单,信丰数据表
	 *
	 * @param billMap 揽件数据
	 * 
	 */
	public void addTaorderInfoForXFBySingle(final Map<String, Object> billMap) throws Exception {
		oracle_jdbcTemplates.update(xfTaorderInfoInsertSql, new PreparedStatementSetter() {
			public void setValues(PreparedStatement ps) throws SQLException {
				setPreaparedStatementByTaorderInfoForXF(ps, billMap);
			}
		});
	}

	/**
	 * 
	 * 逐条新增揽件数据到揽件历史记录表
	 *
	 * @param billMap 揽件数据
	 * @param status 状态
	 */
	public void addCollectBillForEMSBySingle(final Map<String, Object> billMap, final Integer status) {
		emsMysql_jdbcTemplates.update(emsCollectBillHistoryInsertSql, new PreparedStatementSetter() {
			public void setValues(PreparedStatement ps) throws SQLException {
				setPreaparedStatementByCollectBillForEMS(ps, billMap, status);
			}
		});
	}

	/**
	 * 
	 * 信丰揽件表上传，设置sql脚本参数
	 *
	 * @param ps 预编译sql脚本
	 * @param billMap 揽件数据
	 * @throws SQLException 抛出sql异常
	 */
	private void setPreaparedStatementByTaorderInfoForXF(PreparedStatement ps, Map<String, Object> billMap) throws SQLException {
		ps.setString(1, (String) billMap.get("billcode"));
		// 寄件网点
		String sitecode = (String) billMap.get("sitecode");
		ps.setString(2, sitecode);
		ps.setTimestamp(3, (Timestamp) billMap.get("collectdate"));
		ps.setString(4, (String) billMap.get("returnno"));
		// 目的地编号
		String destinationcode = (String) billMap.get("destinationcode");
		ps.setString(5, destinationcode);
		ps.setString(6, (String) billMap.get("emstype"));
		ps.setString(7, (String) billMap.get("tranchannel"));
		ps.setString(8, (String) billMap.get("goodstype"));
		ps.setString(9, (String) billMap.get("servicemode"));
		ps.setString(10, (String) billMap.get("staffcode"));
		Integer quantity = 0;
		Object quantityObj = billMap.get("quantity");
		if (quantityObj != null) {
			quantity = NumberUtils.toInt(quantityObj.toString());
		}

		ps.setInt(11, quantity);
		ps.setDouble(12, (Double) billMap.get("weight"));
		ps.setDouble(13, (Double) billMap.get("weight"));
		ps.setString(14, (String) billMap.get("assessment"));
		ps.setString(15, (String) billMap.get("paymentterm"));
		ps.setString(16, (String) billMap.get("paymenttype"));
		ps.setDouble(17, (Double) billMap.get("freight"));
		ps.setDouble(18, (Double) billMap.get("agencyfund"));
		ps.setString(19, (String) billMap.get("goodsmtype"));
		ps.setString(20, (String) billMap.get("sitecode"));
		ps.setString(21, (String) billMap.get("staffcode"));
		ps.setTimestamp(22, (Timestamp) billMap.get("collectdate"));// operationdate在ems库中是字符类型
		// Memotext要写入巴枪ID， 格式为： BarCom:YP;BarId:2202061(客户提供)
		String deviceNo = SequenceRuleFactory.getFormatBarText((String) billMap.get("deviceno"));
		ps.setString(23, deviceNo);
		ps.setString(24, (String) billMap.get("messagenotice"));
		ps.setDouble(25, (Double) billMap.get("insurancefee"));
	}

	/**
	 * 
	 * EMS揽件表历史表写入数据，设置sql脚本参数
	 *
	 * @param ps 预编译sql脚本
	 * @param billMap 揽件数据
	 * @throws SQLException 抛出sql异常
	 */
	private void setPreaparedStatementByCollectBillForEMS(PreparedStatement ps, Map<String, Object> billMap, Integer status) throws SQLException {
		ps.setInt(1, (Integer) billMap.get("collectbillid"));
		ps.setInt(2, (Integer) billMap.get("tenantid"));
		ps.setString(3, (String) billMap.get("billcode"));
		ps.setTimestamp(4, (Timestamp) billMap.get("operationdate"));
		ps.setString(5, (String) billMap.get("sitecode"));
		ps.setString(6, (String) billMap.get("staffcode"));
		ps.setTimestamp(7, (Timestamp) billMap.get("collectdate"));
		ps.setString(8, (String) billMap.get("deviceno"));
		ps.setString(9, (String) billMap.get("destinationcode"));
		ps.setString(10, (String) billMap.get("customercode"));
		ps.setDouble(11, (Double) billMap.get("weight"));
		Integer quantity = 0;
		Object quantityObj = billMap.get("quantity");
		if (quantityObj != null) {
			quantity = NumberUtils.toInt(quantityObj.toString());
		}
		ps.setInt(12, quantity);
		ps.setString(13, (String) billMap.get("paymentterm"));
		ps.setString(14, (String) billMap.get("paymenttype"));
		ps.setDouble(15, (Double) billMap.get("freight"));
		ps.setDouble(16, (Double) billMap.get("agencyfund"));
		ps.setString(17, (String) billMap.get("emstype"));
		ps.setString(18, (String) billMap.get("goodstype"));
		ps.setString(19, (String) billMap.get("servicemode"));
		ps.setString(20, (String) billMap.get("returnno"));
		ps.setString(21, (String) billMap.get("assessment"));
		ps.setDouble(22, (Double) billMap.get("insurancefee"));
		ps.setString(23, (String) billMap.get("messagenotice"));
		Integer photograph = null;
		Object photographObj = billMap.get("photograph");
		if (photographObj != null) {
			photograph = NumberUtils.toInt(photographObj.toString());
		} else {
			photograph = 0;
		}

		ps.setInt(24, photograph);
		ps.setInt(25, status);
		ps.setString(26, (String) billMap.get("comments"));
		ps.setString(27, (String) billMap.get("customertel"));
		ps.setString(28, (String) billMap.get("tranchannel"));
		ps.setString(29, (String) billMap.get("goodsmtype"));
		ps.setString(30, (String) billMap.get("goodsname"));
	}

}
