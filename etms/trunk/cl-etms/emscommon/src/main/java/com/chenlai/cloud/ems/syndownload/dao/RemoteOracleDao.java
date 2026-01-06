/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.syndownload.dao;

import java.lang.reflect.InvocationTargetException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.chenlai.cloud.ems.basicdata.ConstantEMS;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.syndownload.entity.IncrementalVO;

/**
 * 与远程orcale交互的Dao
 * 
 * @author gavinzhou
 */
@Repository
public class RemoteOracleDao {

	@Autowired
	@Qualifier("oracle_jdbcTemplate")
	public JdbcTemplate oracle_jdbcTemplate;

	/**
	 * 
	 * 全量获取目的地/抬头信息
	 *
	 * @return
	 * @throws DataAccessException
	 */
	public List<Map<String, Object>> findFullAreaInfo() throws DataAccessException {
		String sql = "select * from v_AreaInfo";
		return oracle_jdbcTemplate.queryForList(sql);
	}

	/**
	 * 
	 * 根据AreaID获取目的地信息
	 *
	 * @param ids
	 * @return
	 * @throws DataAccessException
	 */
	public List<Map<String, Object>> findAreaInfoByIds(String[] ids) throws DataAccessException {
		StringBuffer sql = new StringBuffer("select * from v_AreaInfo");
		if (ids != null && ids.length > 0) {
			sql.append(" where AreaID in (");
			for (int i = 0, j = ids.length; i < j; i++) {
				if (i < j - 1) {
					sql.append(ids[i] + ",");
				} else {
					sql.append(ids[i]);
				}
			}
			sql.append(")");
		}
		return oracle_jdbcTemplate.queryForList(sql.toString());
	}

	/**
	 * 
	 * 全量获取客户信息
	 *
	 * @return
	 */
	public List<Map<String, Object>> findFullCustomerInfo() throws DataAccessException {
		String sql = "select CUSTID, CUSTNAME, ALLNAME, SITEID from v_customerinfo";
		return oracle_jdbcTemplate.queryForList(sql);
	}

	/**
	 * 
	 * 根据CUSTID获取客户信息
	 *
	 * @param ids
	 * @return
	 * @throws DataAccessException
	 */
	public List<Map<String, Object>> findCustomerInfoByIds(String[] ids) throws DataAccessException {
		StringBuffer sql = new StringBuffer("select CUSTID, CUSTNAME, ALLNAME, SITEID from v_customerinfo");
		if (ids != null && ids.length > 0) {
			sql.append(" where CUSTID in (");
			for (int i = 0, j = ids.length; i < j; i++) {
				if (i < j - 1) {
					sql.append(ids[i] + ",");
				} else {
					sql.append(ids[i]);
				}
			}
			sql.append(")");
		}
		return oracle_jdbcTemplate.queryForList(sql.toString());
	}

	/**
	 * 
	 * 全量获取字典信息
	 *
	 * @return
	 * @throws DataAccessException
	 */
	public List<Map<String, Object>> findFullDictInfo() throws DataAccessException {
		String sql = "select TYPEID, DICTID, DICTNAME, ENTERUSER, ENTERDATE, FLAG, CHECKUSER, CHECKDATE, USEFLAG, MEMO, WBCODE, PYCODE, AUTODOWN, PARENTTYPEID, SITEFLAG, CENTERFLAG, MEMO as MAINTYPE from TS_DICT";
		return oracle_jdbcTemplate.queryForList(sql);
	}

	/**
	 * 
	 * 全量获取区域信息
	 *
	 * @return
	 * @throws DataAccessException
	 */
	public List<Map<String, Object>> findFullDstareaInfo() throws DataAccessException {
		String sql = "select * from v_DSTAREA";
		return oracle_jdbcTemplate.queryForList(sql);
	}

	/**
	 * 
	 * 根据fldIDD获取区域信息
	 *
	 * @param ids
	 * @return
	 * @throws DataAccessException
	 */
	public List<Map<String, Object>> findDstareaInfoByIds(String[] ids) throws DataAccessException {
		StringBuffer sql = new StringBuffer("select * from v_DSTAREA");
		if (ids != null && ids.length > 0) {
			sql.append(" where fldIDD in (");
			for (int i = 0, j = ids.length; i < j; i++) {
				if (i < j - 1) {
					sql.append(ids[i] + ",");
				} else {
					sql.append(ids[i]);
				}
			}
			sql.append(")");
		}
		return oracle_jdbcTemplate.queryForList(sql.toString());
	}

	/**
	 * 
	 * 全量获取用户表信息
	 *
	 * @return
	 * @throws InvocationTargetException
	 * @throws IllegalAccessException
	 */
	public List<Map<String, Object>> findFullEmployeeInfo() throws DataAccessException {
		String sql = "select empid,empname,barpwd,isbaruser,siteid,status,modifytime,centerflag from v_employeeinfo";
		return oracle_jdbcTemplate.queryForList(sql);
	}

	/**
	 * 
	 * 获取用户表最近修改时间
	 *
	 * @return
	 */
	public String getEmployLastUpTiem() {
		String sql = "select max(modifytime) as modifytime from v_employeeinfo";
		return oracle_jdbcTemplate.queryForObject(sql, String.class);
	}

	/**
	 * 
	 * 获取用户数据条数
	 *
	 * @return
	 */
	public Integer getEmployLastAllCount() {
		String sql = "select count(empid) as count from v_employeeinfo";
		return oracle_jdbcTemplate.queryForObject(sql, Integer.class);
	}

	/**
	 * 
	 * 全量获取站点信息
	 *
	 * @return
	 * @throws InvocationTargetException
	 * @throws IllegalAccessException
	 */
	public List<Map<String, Object>> findFullSiteInfo() throws DataAccessException {
		String sql = "select siteid,sitename,province,typeid,paycenter,status,modifytime,enableflag from v_SiteInfo";
		return oracle_jdbcTemplate.queryForList(sql);
	}

	/**
	 * 
	 * 获取最后修改时间
	 *
	 * @return
	 */
	public String getSiteLastUpTime() {
		String sql = "select max(modifytime) as modifytime from v_SiteInfo";
		return oracle_jdbcTemplate.queryForObject(sql, String.class);
	}

	/**
	 * 
	 * 获取站点信息表的总条数
	 *
	 * @return
	 */
	public Integer getSiteAllCount() {
		String sql = "select count(siteid) as count from v_SiteInfo";
		return oracle_jdbcTemplate.queryForObject(sql, Integer.class);
	}

	/**
	 * 
	 * 调用存储过程，增量查询数据
	 *
	 * @param siteId 所属网点
	 * @param upDate 查询时间
	 * @param callName 存储过程名称
	 * @return
	 * @throws DataAccessException
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public List<IncrementalVO> callByName(final String siteId, final Date upDate, final String callName) throws DataAccessException {
		List<IncrementalVO> incrementalVOs = (List<IncrementalVO>) oracle_jdbcTemplate.execute(new CallableStatementCreator() {

			public CallableStatement createCallableStatement(Connection con) throws SQLException {
				String storeProName = "{call " + callName + " (?,?,?,?,?)}";// 调用的存储过程
				CallableStatement cs = con.prepareCall(storeProName);
				cs.setString(1, siteId);
				cs.setTimestamp(2, new Timestamp(upDate.getTime()));
				// 注册输出参数的类型
				cs.registerOutParameter(3, java.sql.Types.INTEGER);
				cs.registerOutParameter(4, java.sql.Types.VARCHAR);
				cs.registerOutParameter(5, oracle.jdbc.OracleTypes.CURSOR);
				return cs;
			}

		}, new CallableStatementCallback() {

			public Object doInCallableStatement(CallableStatement cs) throws SQLException, DataAccessException {
				cs.execute();
				// 校验是否执行成功
				int returnFlag = cs.getInt(3);
				if (returnFlag != 0) {
					String errMsg = cs.getString(4);
					throw new ChenLaiException(errMsg);
				}
				ResultSet result = (ResultSet) cs.getObject(5);
				List<IncrementalVO> list = new ArrayList<IncrementalVO>();
				while (result.next()) {
					IncrementalVO incrementalVO = new IncrementalVO();
					if (ConstantEMS.CUST_STORED_PROCEDURE_NAME.equals(callName)) {
						incrementalVO.setId(result.getInt("CID"));
					} else {
						incrementalVO.setId(result.getInt("SID"));
					}
					incrementalVO.setDate(result.getDate("DDATE"));
					incrementalVO.setiFlag(result.getInt("IFlAG"));
					list.add(incrementalVO);
				}
				return list;
			}

		});
		return incrementalVOs;
	}
}
