/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.db;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.rule.Rule;
import com.chenlai.cloud.ems.site.Site;
import com.chenlai.cloud.ems.user.User;

/**
 * 信丰存储过程调用接口
 * 
 * @author swing.luo
 */
@Service("XFCallProc")
public class XFCallProc {

	/**
	 * 把枪用户id
	 */
	private final static String COLUMN_BARUSERID = "BARUSERID";

	/**
	 * 把枪用户名称
	 */
	private final static String COLUMN_BARUSERNAME = "BARUSERNAME";

	/**
	 * 把枪用户密码
	 */
	private final static String COLUMN_BARPASSWORD = "BARPASSWORD";

	/**
	 * 把枪类型 ：值 1为中心标识, 2为网点标识,3为车线标识
	 */
	private final static String COLUMN_CENTERFLAG = "CENTERFLAG";

	/**
	 * 获取上一站，下一站网点的存储过程
	 */
	private final static String CALL_PROC_ZD = "{call GPRS_GetZdData( ?,?,?,?) }";

	/**
	 * 用户验证的存储过程
	 */
	private final static String CALL_PROC_USER = "{call GPRS_GetUserData( ?,?,?,?) }";

	/**
	 * 单号规则存储过程
	 */
	private final static String CALL_PROC_RULE = "{call GPRS_GetBarExp( ?,?,?,?) }";

	/**
	 * 信丰 运单类型为 2 代签货单（回单）
	 */
	private final static Integer TYPE_HD = 2;

	/**
	 * 辰来的回单 为 7
	 */
	private final static Integer CL_TYPE_HD = 7;

	/**
	 * 成功的编号
	 */
	private final static Integer CODE_OK = 0;

	/**
	 * 单号起始字符
	 */
	private final static String COLUMN_HEADSTR = "HEADSTR";

	/**
	 * 单号总长度
	 */
	private final static String COLUMN_LENGTH = "LENGTH";

	/**
	 * 单号类型 0主单，1子单，2代签货单
	 */
	private final static String COLUMN_TYPE = "TYPE";

	/**
	 * 生效状态 0无效，1有效；
	 */
	private final static String COLUMN_STATUS = "STATUS";

	/**
	 * 14位长的单号截成12位标识；0：不截断，1：要载断
	 */
	private final static String COLUMN_TRUNCFLAG = "TRUNCFLAG";

	/**
	 * 成功的状态
	 */
	private final static Integer STATUS_OK = 1;

	/**
	 * 14位单号需要截取为12位标识
	 */
	private final static Integer TRUNCFLAG_YES = 1;

	@Autowired
	@Qualifier("oracle_jdbcTemplate")
	private JdbcTemplate oracle_jdbcTemplates;

	/**
	 * 
	 * 获取上一站下一站网点数据
	 *
	 * @param siteCode 站点编号
	 * @return 下一站网点数据
	 */
	public List<Site> getZDList(final String siteCode) {
		return oracle_jdbcTemplates.execute(CALL_PROC_ZD, new CallableStatementCallback<List<Site>>() {
			@Override
			public List<Site> doInCallableStatement(CallableStatement callstatment) throws SQLException, DataAccessException {
				callstatment.setString(1, siteCode);
				callstatment.registerOutParameter(2, java.sql.Types.INTEGER);
				callstatment.registerOutParameter(3, java.sql.Types.VARCHAR);
				callstatment.registerOutParameter(4, oracle.jdbc.OracleTypes.CURSOR);
				callstatment.execute();
				Integer retCode = callstatment.getInt(2);
				String errMsg = callstatment.getString(3);
				// 查询异常处理
				if (!CODE_OK.equals(retCode)) {
					throw new ChenLaiException(errMsg);
				}
				Site site = null;
				List<Site> resultSiteList = new ArrayList<Site>();
				ResultSet result = (ResultSet) callstatment.getObject(4);
				while (result.next()) {
					site = new Site();
					site.setSiteCode(result.getString("BARSITE"));
					site.setSiteName(result.getString("BARSITENAME"));
					resultSiteList.add(site);
				}
				return resultSiteList;
			}
		});
	}

	/**
	 * 
	 * 判断验证用户信息
	 *
	 * @param siteCode
	 * @param userCode
	 * @return
	 */
	public User getUserInfo(final String siteCode, final String userCode) {
		return oracle_jdbcTemplates.execute(CALL_PROC_USER, new CallableStatementCallback<User>() {
			@Override
			public User doInCallableStatement(CallableStatement callstatment) throws SQLException, DataAccessException {
				callstatment.setString(1, siteCode);
				callstatment.registerOutParameter(2, java.sql.Types.INTEGER);
				callstatment.registerOutParameter(3, java.sql.Types.VARCHAR);
				callstatment.registerOutParameter(4, oracle.jdbc.OracleTypes.CURSOR);
				callstatment.execute();
				Integer retCode = callstatment.getInt(2);
				String errMsg = callstatment.getString(3);
				// 查询异常处理
				if (!CODE_OK.equals(retCode)) {
					throw new ChenLaiException(errMsg);
				}

				String barUserId = null;
				String barUsername = null;
				String barPassword = null;
				String centerFlag = null;
				User user = null;
				ResultSet result = (ResultSet) callstatment.getObject(4);
				while (result.next()) {
					barUserId = result.getString(COLUMN_BARUSERID);
					barUsername = result.getString(COLUMN_BARUSERNAME);
					barPassword = result.getString(COLUMN_BARPASSWORD);
					centerFlag = result.getString(COLUMN_CENTERFLAG);
					if (userCode.equals(barUserId)) {
						user = new User();
						user.setUserCode(userCode);
						user.setUserName(barUsername);
						user.setPassword(barPassword);
						user.setRoleName(centerFlag);
						break;
					}
				}
				return user;
			}
		});
	}

	/**
	 * 
	 * 获取单号规则
	 *
	 * @param siteCode
	 * @return
	 */
	public List<Rule> getRuleExp(final String siteCode) {
		return oracle_jdbcTemplates.execute(CALL_PROC_RULE, new CallableStatementCallback<List<Rule>>() {
			@Override
			public List<Rule> doInCallableStatement(CallableStatement callstatment) throws SQLException, DataAccessException {
				callstatment.setString(1, siteCode);
				callstatment.registerOutParameter(2, java.sql.Types.INTEGER);
				callstatment.registerOutParameter(3, java.sql.Types.VARCHAR);
				callstatment.registerOutParameter(4, oracle.jdbc.OracleTypes.CURSOR);
				callstatment.execute();
				Integer retCode = callstatment.getInt(2);
				String errMsg = callstatment.getString(3);
				// 查询异常处理
				if (!CODE_OK.equals(retCode)) {
					throw new ChenLaiException(errMsg);
				}
				List<Rule> rules = null;
				Rule rule = null;
				String prefix = null;
				Integer length = null;
				Integer maxLength = null;
				Integer ruleType = null;
				Integer status = null;
				Integer truncFlag = null;
				ResultSet result = (ResultSet) callstatment.getObject(4);
				rules = new ArrayList<Rule>();
				while (result.next()) {
					// 停用状态直接返回，不添加
					status = result.getInt(COLUMN_STATUS);
					if (!STATUS_OK.equals(status)) {
						continue;
					}

					rule = new Rule();
					prefix = result.getString(COLUMN_HEADSTR);
					length = result.getInt(COLUMN_LENGTH);
					truncFlag = result.getInt(COLUMN_TRUNCFLAG);
					// 单号规则为2，代签单直接返回，不添加。。只添加主单，子弹规则
					ruleType = result.getInt(COLUMN_TYPE);
					if (TYPE_HD.equals(ruleType)) {
						ruleType = CL_TYPE_HD;
					}
					if (TRUNCFLAG_YES.equals(truncFlag)) {
						maxLength = 14;
					} else {
						maxLength = length;
					}
					rule.setPrefix(prefix);
					rule.setRuleType(ruleType);
					rule.setMaxLen(maxLength);
					rule.setMinLen(length);
					rule.setTruncFlag(truncFlag);
					rules.add(rule);
				}
				return rules;
			}
		});
	}
}
