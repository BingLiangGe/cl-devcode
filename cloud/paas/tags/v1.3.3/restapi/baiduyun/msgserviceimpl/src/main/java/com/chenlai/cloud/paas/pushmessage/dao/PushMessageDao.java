/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import com.alibaba.dubbo.common.utils.StringUtils;
import com.chenlai.cloud.paas.pushmessage.bean.PushMessage;
import com.mysql.jdbc.Statement;

/**
 * 消息推送DAO
 * 
 * @author gavinzhou
 */
@Component("pushMessageDao")
public class PushMessageDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private static SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");// 设置日期格式

	/**
	 * 
	 * 添加一条推送消息.
	 *
	 * @param pushMessage
	 */
	public Integer insertPushMessage(final PushMessage pushMessage) {
		final String sql = " INSERT INTO pub_message(targetcode,messagecontent,isread,sendtime,messagetype,issuccess,sourcename,targetname,productcode,tenantid,branchcode)"
				+ "values(?,?,?,?,?,?,?,?,?,?,?)";
		KeyHolder keyHolder = new GeneratedKeyHolder();
		jdbcTemplate.update(new PreparedStatementCreator() {

			public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
				PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
				ps.setString(1, pushMessage.getTargetCode());
				ps.setString(2, pushMessage.getMessageContent());
				ps.setBoolean(3, pushMessage.isRead());
				Date sqlDate = new Date(pushMessage.getSendTime().getTime());
				ps.setDate(4, sqlDate);
				ps.setInt(5, pushMessage.getMessageType());
				ps.setBoolean(6, pushMessage.isSuccess());
				ps.setString(7, pushMessage.getSourceName());
				ps.setString(8, pushMessage.getTargetName());
				ps.setString(9, pushMessage.getProductCode());
				ps.setInt(10, pushMessage.getTenantId());
				ps.setString(11, pushMessage.getBranchCode());
				return ps;
			}
		}, keyHolder);
		Integer generatedId = keyHolder.getKey().intValue();
		return generatedId;
	}

	/**
	 * 
	 * 消息已读标记.
	 *
	 * @param messageId
	 * @param isRead
	 */
	public void updateReadMark(final Integer messageId, final Boolean isRead, final Integer tenantid) {
		String sql = "UPDATE pub_message SET isread =? WHERE messageid = ? and tenantid=?";
		jdbcTemplate.update(sql, new PreparedStatementSetter() {

			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setBoolean(1, isRead);
				ps.setInt(2, messageId);
				ps.setInt(3, tenantid);
			}
		});
	}

	/**
	 * 更新消息推送结果标识
	 * 
	 * @param messageId 消息id
	 * @param isSuccess 0：失败 1：成功
	 */
	public void updateSuccess(final Integer messageId, final Integer isSuccess, final Integer tenantid) {
		String sql = "UPDATE pub_message SET issuccess = ? WHERE messageid = ? and tenantid=?";
		jdbcTemplate.update(sql, new PreparedStatementSetter() {

			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setInt(1, isSuccess);
				ps.setInt(2, messageId);
				ps.setInt(3, tenantid);
			}
		});
	}

	/**
	 * 
	 * 查询消息
	 * 
	 * @param param 参数条件
	 * @return
	 */
	public List<PushMessage> queryMessageList(PushMessage pushMessage) {
		StringBuffer sbsql = new StringBuffer("SELECT m.* FROM pub_message m where m.tenantid=" + pushMessage.getTenantId() + "");
		if (!StringUtils.isEmpty(pushMessage.getBranchCode())) {
			sbsql.append(" AND m.branchcode = '" + pushMessage.getBranchCode() + "'");
		}
		if (!StringUtils.isEmpty(pushMessage.getTargetCode())) {
			sbsql.append(" AND m.targetcode = '" + pushMessage.getTargetCode() + "'");
		}
		if (pushMessage.isRead()) {
			sbsql.append(" AND m.isread = 1");
		} else {
			sbsql.append(" AND m.isread = 0");
		}
		if (pushMessage.getSendTime() != null) {
			String strSendTime = df.format(pushMessage.getSendTime());
			sbsql.append(" AND m.sendtime <= '" + strSendTime + "'");
		}
		if (null != pushMessage.getMessageType()) {
			sbsql.append(" AND m.messagetype = " + pushMessage.getMessageType() + "");
		}
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(sbsql.toString());
		List<PushMessage> resultList = new ArrayList<PushMessage>();
		if (rows != null && rows.size() > 0) {
			for (int i = 0; i < rows.size(); i++) {
				PushMessage message = new PushMessage();
				Map<String, Object> pushMessageMap = rows.get(i);
				message.setMessageId((Integer) pushMessageMap.get("messageid"));
				message.setTargetCode((String) pushMessageMap.get("targetcode"));
				message.setMessageContent((String) pushMessageMap.get("messagecontent"));
				try {
					message.setSendTime(df.parse(pushMessageMap.get("sendtime").toString()));
				} catch (ParseException e) {
					e.printStackTrace();
				}
				message.setMessageType((Integer) pushMessageMap.get("messagetype"));
				message.setTenantId(Integer.valueOf(pushMessageMap.get("tenantid").toString()));
				message.setSuccess((Boolean) pushMessageMap.get("issuccess"));
				message.setTargetName((String) pushMessageMap.get("targetname"));
				message.setSourceName((String) pushMessageMap.get("sourcename"));
				message.setProductCode((String) pushMessageMap.get("productcode"));
				message.setBranchCode((String) pushMessageMap.get("branchcode"));
				resultList.add(message);
			}
		}
		return resultList;
	}

	/**
	 * 
	 * 根据产品编码查询对应的百度key
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月6日-上午11:42:00
	 * @param productCode 产品编码
	 * @return Map<String,String>
	 * @exception
	 */
	public Map<String, Object> findBaiduKeyByProductcode(String productCode) {
		Map<String, Object> resultmap = new HashMap<String, Object>();
		String sql = "select apikey,secretkey from pub_message_config where productcode='" + productCode + "'";
		resultmap = jdbcTemplate.queryForMap(sql);
		return resultmap;
	}
}
