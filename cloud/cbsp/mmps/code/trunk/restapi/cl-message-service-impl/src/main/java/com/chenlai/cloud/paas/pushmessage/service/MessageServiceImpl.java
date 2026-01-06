/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.pushmessage.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baidu.yun.push.exception.PushClientException;
import com.baidu.yun.push.exception.PushServerException;
import com.baidu.yun.push.model.MsgSendInfo;
import com.chenlai.cloud.paas.pushmessage.baidu.entity.DeviceType;
import com.chenlai.cloud.paas.pushmessage.baidu.entity.MessageType;
import com.chenlai.cloud.paas.pushmessage.baidu.service.IBaiduMessageService;
import com.chenlai.cloud.paas.pushmessage.cache.RedisCacheLoaderWrapper;
import com.chenlai.cloud.paas.pushmessage.dao.IMessageDao;
import com.chenlai.cloud.paas.pushmessage.entity.Message;
import com.chenlai.cloud.paas.pushmessage.entity.QueryMessage;
import com.chenlai.cloud.paas.pushmessage.mqtt.entity.MqttServer;
import com.chenlai.cloud.paas.pushmessage.mqtt.service.IMqttMessageService;
import com.chenlai.cloud.paas.pushmessage.util.CommonUtil;
import com.chenlai.cloud.paas.pushmessage.util.OnlineUserUtil;

/**
 * 消息推送接口实现
 * 
 * @author Terry.Zhong
 */
@Service("messageService")
public class MessageServiceImpl implements IMessageService {

	@Autowired
	private IBaiduMessageService baiduMessageService;

	@Autowired
	private IMqttMessageService mqttMessageService;

	@Autowired
	private IMessageDao messageDao;

	@Value("#{properties['mqtt.domain.name']}")
	private String domainName;

	@Value("#{properties['mqtt.tcp.port']}")
	private Integer tcpPort;

	@Value("#{properties['mqtt.http.port']}")
	private Integer httpPort;

	/**
	 * 日志读写器
	 */
	private org.slf4j.Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public String pushMessage(Integer tenantId, String fromUserId, String fromUserName, String toUserId, String title, String content, String keyword) {
		// 消息ID
		String messageId = null;

		// 取得用户的最近登录信息
		List<JSONObject> jsonObjects = OnlineUserUtil.getOnlineUser(tenantId, toUserId);
		if (jsonObjects == null || jsonObjects.isEmpty()) {
			// 创建消息
			Message message = createMessage(tenantId, fromUserId, fromUserName, toUserId, title, content, keyword);

			// 保存消息
			messageDao.addMessage(message);

			logger.error(String.format("用户登录信息查询失败, tenantId = %d, userId = %s", tenantId, toUserId));
			return messageId;
		}

		// 遍历列表
		String clientType = null;
		String pushAccount = null;
		for (JSONObject jsonObject : jsonObjects) {
			// 设备类型
			clientType = jsonObject.getString("deviceType");

			// 往浏览器推送消息
			if (CommonUtil.CLIENT_TYPE_B.equals(clientType)) {
				// 使用MQTT推送
				messageId = mqttMessageService.sendMessage(tenantId, toUserId, title, content, keyword);

				// 构造消息实体
				Message message = createMqttMessage(tenantId, fromUserId, fromUserName, toUserId, title, content, keyword, jsonObject, messageId);

				// 保存消息
				messageDao.addMessage(message);
			} else if (CommonUtil.CLIENT_TYPE_MI.equals(clientType) || CommonUtil.CLIENT_TYPE_MA.equals(clientType)) {
				// APP推送账号
				pushAccount = jsonObject.getString("pushAccount");
				if (pushAccount == null) {
					logger.error(String.format("用户的APP云推送账号为空, tenantId = %d, userId = %s", tenantId, toUserId));
					return messageId;
				}

				// 构造消息实体
				Message message = createBaiduMessage(tenantId, fromUserId, fromUserName, toUserId, title, content, keyword, jsonObject);

				// 取得设备类型
				DeviceType deviceType = DeviceType.ANDROID;
				if (CommonUtil.CLIENT_TYPE_MI.equals(clientType)) {
					deviceType = DeviceType.IOS;
				}

				// 调用服务发送消息
				try {
					messageId = baiduMessageService.pushMessageToSingle(message, pushAccount, deviceType);
					message.setMessageId(messageId);
				} catch (Exception e) {
					message.setIsSuccess(0);
					message.setMessageId(CommonUtil.MESSAGE_ID);

					logger.error(String.format("给用户发送消息失败, tenantId = %d, userId = %s", tenantId, toUserId));
					e.printStackTrace();
				}

				// 保存消息到本地库
				messageDao.addMessage(message);
			} else {
				logger.error(String.format("用户未知的登录类型, tenantId = %d, userId = %s, clientType = %s", tenantId, toUserId, clientType));
			}
		}

		return messageId;
	}

	/**
	 * 创建离线消息实体
	 *
	 * @param tenantId 租户ID
	 * @param fromUserId 发送方用户ID
	 * @param fromUserName 发送方用户名称
	 * @param toUserId 接收方用户ID
	 * @param title 消息标题
	 * @param content 消息内容
	 * @param keyword 关键词，由用户自定义，用于标识消息的类型
	 * @return
	 */
	private Message createMessage(Integer tenantId, String fromUserId, String fromUserName, String toUserId, String title, String content,
			String keyword) {
		// 保存消息到本地库
		Message message = new Message();
		message.setTenantId(tenantId);
		message.setBranchCode(null);
		message.setProductCode(null);
		message.setSenderId(fromUserId);
		message.setSenderName(fromUserName);

		message.setReceiverId(toUserId);
		message.setReceiverName(null);
		message.setMessageId(CommonUtil.MESSAGE_ID);
		message.setMessageType(null);
		message.setMessageSource(null);

		message.setKeyword(keyword);
		message.setTitle(title);
		message.setMessageContent(content);
		message.setIsSuccess(-1);
		message.setSendTime(new Date());

		message.setRead(false);
		message.setReadTime(null);
		return message;
	}

	/**
	 * 构造MQTT消息实体对象
	 *
	 * @param tenantId 租户ID
	 * @param fromUserId 发送方用户ID
	 * @param fromUserName 发送方用户名称
	 * @param toUserId 接收方用户ID
	 * @param title 消息标题
	 * @param content 消息内容
	 * @param keyword 关键词，由用户自定义，用于标识消息的类型
	 * @param jsonObject 在线用户信息
	 * @param messageId 消息ID
	 * @return message 消息实体对象
	 */
	private Message createMqttMessage(Integer tenantId, String fromUserId, String fromUserName, String toUserId, String title, String content,
			String keyword, JSONObject jsonObject, String messageId) {
		// 保存消息到本地库
		Message message = new Message();
		message.setTenantId(tenantId);
		message.setBranchCode(jsonObject.getString("branchCode"));
		message.setProductCode(jsonObject.getString("productCodes"));
		message.setSenderId(fromUserId);
		message.setSenderName(fromUserName);

		message.setReceiverId(toUserId);
		message.setReceiverName(jsonObject.getString("userName"));
		message.setMessageId(messageId);
		message.setMessageType(null);
		message.setMessageSource(2);

		message.setKeyword(keyword);
		message.setTitle(title);
		message.setMessageContent(content);
		message.setIsSuccess(1);
		message.setSendTime(new Date());

		message.setRead(false);
		message.setReadTime(null);

		return message;
	}

	/**
	 * 生成百度推送的消息实体对象
	 *
	 * @param tenantId 租户ID
	 * @param fromUserId 发送方用户ID
	 * @param fromUserName 发送方用户名称
	 * @param toUserId 接收方用户ID
	 * @param title 消息标题
	 * @param content 消息内容
	 * @param keyword 关键词，由用户自定义，用于标识消息的类型
	 * @param jsonObject 在线用户信息
	 * @return message 消息实体对象
	 */
	private Message createBaiduMessage(Integer tenantId, String fromUserId, String fromUserName, String toUserId, String title, String content,
			String keyword, JSONObject jsonObject) {
		Message message = new Message();
		message.setTenantId(tenantId);
		message.setBranchCode(jsonObject.getString("branchCode"));
		message.setProductCode(jsonObject.getString("productCode"));
		message.setSenderId(fromUserId);
		message.setSenderName(fromUserName);

		message.setReceiverId(toUserId);
		message.setReceiverName(jsonObject.getString("userName"));
		message.setMessageId(CommonUtil.MESSAGE_ID);
		message.setMessageType(MessageType.NOTIFICATION.getValue());
		message.setMessageSource(1);

		message.setKeyword(keyword);
		message.setTitle(title);
		message.setMessageContent(content);
		message.setIsSuccess(1);
		message.setSendTime(new Date());

		message.setRead(false);
		message.setReadTime(null);

		return message;
	}

	@Override
	public Map<String, String> pushMessage(Integer tenantId, String fromUserId, String fromUserName, List<String> toUserIds, String title,
			String content, String keyword) {
		if (toUserIds == null || toUserIds.size() == 0) {
			return null;
		}

		// 保存结果
		Map<String, String> map = new HashMap<String, String>();
		String messageId = null;

		// 循环发送消息
		for (String string : toUserIds) {
			messageId = this.pushMessage(tenantId, fromUserId, fromUserName, string, title, content, keyword);
			map.put(string, messageId);
		}

		return map;
	}

	@Override
	public Map<String, String> pushMessage(Integer tenantId, String fromUserId, String fromUserName, String title, String content, String keyword) {
		// 查询租户下的所有用户
		List<JSONObject> list = RedisCacheLoaderWrapper.getOnLineUsers(tenantId);
		if (list == null || list.size() == 0) {
			return null;
		}

		// 保存结果
		Map<String, String> map = new HashMap<String, String>();
		String messageId = null;

		// 发送消息
		String userId = null;
		for (JSONObject jsonObject : list) {
			userId = jsonObject.getString("userId");
			messageId = this.pushMessage(tenantId, fromUserId, fromUserName, userId, title, content, keyword);
			map.put(userId, messageId);
		}

		return map;
	}

	@Override
	public void updateMessage(Integer tenantId, String messageId) {
		messageDao.updateState(tenantId, null, messageId);
	}

	@Override
	public void updateMessage(Integer tenantId, String userId, String messageId) {
		messageDao.updateState(tenantId, userId, messageId);
	}

	@Override
	public String queryMessage(QueryMessage message) {
		List<Message> list = messageDao.queryMessageList(message);
		return JSON.toJSONString(list, true);
	}

	@Override
	public List<Message> queryMessageList(QueryMessage message) {
		return messageDao.queryMessageList(message);
	}

	@Override
	public List<MsgSendInfo> queryMessageStatus(String productCode, String[] msgIds, DeviceType deviceType) throws PushClientException,
			PushServerException {
		return baiduMessageService.queryMessageStatus(productCode, msgIds, deviceType);
	}

	@Override
	public MqttServer queryMqttServer() {
		MqttServer server = new MqttServer();
		server.setDomainName(domainName);
		server.setTcpPort(tcpPort);
		server.setHttpPort(httpPort);

		return server;
	}

	@Override
	public void updateMessage(Message message) {
		messageDao.updateMessage(message);
	}
}
