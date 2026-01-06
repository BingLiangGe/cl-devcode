/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage.job;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.alibaba.fastjson.JSONObject;
import com.chenlai.cloud.paas.pushmessage.baidu.entity.DeviceType;
import com.chenlai.cloud.paas.pushmessage.baidu.service.IBaiduMessageService;
import com.chenlai.cloud.paas.pushmessage.dao.IMessageDao;
import com.chenlai.cloud.paas.pushmessage.entity.Message;
import com.chenlai.cloud.paas.pushmessage.entity.QueryMessage;
import com.chenlai.cloud.paas.pushmessage.mqtt.service.IMqttMessageService;
import com.chenlai.cloud.paas.pushmessage.util.CommonUtil;
import com.chenlai.cloud.paas.pushmessage.util.OnlineUserUtil;

/**
 * 发送离线消息的线程
 *
 * @author Terry.Zhong
 */
public class SendOfflineMessageJob {
	private static Logger logger = LoggerFactory.getLogger(SendOfflineMessageJob.class);

	/**
	 * 检查多少天以内的离线消息配置项
	 */
	private int overdueDays;

	/**
	 * 一次查询的消息条数
	 */
	private int fetchSize;

	@Autowired
	private IBaiduMessageService baiduMessageService;

	@Autowired
	private IMqttMessageService mqttMessageService;

	@Autowired
	private IMessageDao messageDao;

	/**
	 * 设置检查多少天以内的离线消息配置项
	 * 
	 * @param overdueDays 检查多少天以内的离线消息配置项
	 */
	public void setOverdueDays(int overdueDays) {
		this.overdueDays = overdueDays;
	}

	/**
	 * 设置一次查询的消息条数
	 * 
	 * @param fetchSize 一次查询的消息条数
	 */
	public void setFetchSize(int fetchSize) {
		this.fetchSize = fetchSize;
	}

	/**
	 * 执行
	 */
	public void excute() {
		// 查询时间间隔
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
		Calendar calender = Calendar.getInstance();
		calender.add(Calendar.DATE, -overdueDays);

		// 取得离线消息
		QueryMessage query = new QueryMessage();
		query.setSuccess(-1);
		query.setStartSendTime(simpleDateFormat.format(calender.getTime()));
		query.setFetchSize(fetchSize);
		List<Message> list = messageDao.queryMessageList(query);
		if (list == null || list.isEmpty()) {
			return;
		}

		// 遍历数据列表
		String clientType = null;
		String pushAccount = null;
		String messageId = null;
		for (Message message : list) {
			// 取得用户的最近登录信息
			List<JSONObject> jsonObjects = OnlineUserUtil.getOnlineUser(message.getTenantId(), message.getReceiverId());
			if (jsonObjects == null || jsonObjects.isEmpty()) {
				logger.error(String.format("用户登录信息查询失败, tenantId = %d, userId = %s", message.getTenantId(), message.getReceiverId()));
				continue;
			}

			// 发送消息
			JSONObject jsonObject = jsonObjects.get(0);

			// 设备类型
			clientType = jsonObject.getString("deviceType");

			// 往浏览器推送消息
			if (CommonUtil.CLIENT_TYPE_B.equals(clientType)) {
				// 使用MQTT推送
				messageId = mqttMessageService.sendMessage(message.getTenantId(), message.getReceiverId(), message.getTitle(),
						message.getMessageContent(), message.getKeyword());

				// 补充字段
				message.setBranchCode(jsonObject.getString("branchCode"));
				message.setProductCode(jsonObject.getString("productCodes"));
				message.setReceiverName(jsonObject.getString("userName"));
				message.setMessageId(messageId);
				message.setMessageSource(2);
				message.setIsSuccess(1);
				message.setSendTime(new Date());

				// 更新消息
				messageDao.updateMessage(message);
			}

			if (CommonUtil.CLIENT_TYPE_MI.equals(clientType) || CommonUtil.CLIENT_TYPE_MA.equals(clientType)) {
				// 推送账号
				pushAccount = jsonObject.getString("pushAccount");
				if (pushAccount == null) {
					logger.error(String.format("用户的APP云推送账号为空, tenantId = %d, userId = %s", message.getTenantId(), message.getReceiverId()));

					// 补充字段
					message.setIsSuccess(0);
					message.setSendTime(new Date());

					// 更新消息
					messageDao.updateMessage(message);
				}

				// 取得设备类型
				DeviceType deviceType = DeviceType.ANDROID;
				if (CommonUtil.CLIENT_TYPE_MI.equals(clientType)) {
					deviceType = DeviceType.IOS;
				}

				try {
					// 调用服务发送消息
					messageId = baiduMessageService.pushMessageToSingle(message, pushAccount, deviceType);

					// 补充字段
					message.setBranchCode(jsonObject.getString("branchCode"));
					message.setProductCode(jsonObject.getString("productCodes"));
					message.setReceiverName(jsonObject.getString("userName"));
					message.setMessageId(messageId);
					message.setMessageSource(2);

					message.setIsSuccess(1);
					message.setSendTime(new Date());
				} catch (Exception e) {
					message.setIsSuccess(0);
					message.setSendTime(new Date());

					logger.error(String.format("给用户发送消息失败, tenantId = %d, userId = %s, msg = %s", message.getTenantId(), message.getReceiverId(),
							e.getMessage()));
					e.printStackTrace();
				}

				// 更新消息
				messageDao.updateMessage(message);
			}
		}
	}
}
