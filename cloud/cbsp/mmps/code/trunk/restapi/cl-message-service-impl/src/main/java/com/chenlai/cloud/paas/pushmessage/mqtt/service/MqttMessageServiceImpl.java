/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage.mqtt.service;

import java.util.List;
import java.util.UUID;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSONObject;
import com.chenlai.cloud.paas.pushmessage.dao.IMessageDao;

/**
 * 消息发送实现类
 *
 * @author Terry.Zhong
 */
@Service("mqttMessageService")
public class MqttMessageServiceImpl implements IMqttMessageService {

	@Autowired
	private IMessageDao messageDao;

	@Value("#{properties['mqtt.domain.name']}")
	private String domainName;

	@Value("#{properties['mqtt.tcp.port']}")
	private Integer tcpPort;

	/**
	 * 日志读写器
	 */
	private org.slf4j.Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public String sendMessage(Integer tenantId, String userId, String title, String content, String keyword) {
		// 生成消息ID
		String messageId = this.createMessageId();

		// 启动线程发送消息
		this.sendMessage(tenantId, userId, null, messageId, title, content, keyword);

		return messageId;
	}

	@Override
	public String sendMessage(Integer tenantId, List<String> userIds, String title, String content, String keyword) {
		// 生成消息ID
		String messageId = this.createMessageId();

		// 启动线程发送消息
		this.sendMessage(tenantId, null, userIds, messageId, title, content, keyword);

		return messageId;
	}

	/**
	 * 生成消息ID
	 *
	 * @return 消息ID
	 */
	private String createMessageId() {
		return UUID.randomUUID().toString();
	}

	/**
	 * 启动线程发送消息
	 *
	 * @param tenantId 租户ID
	 * @param userId 用户账户
	 * @param userIds 用户账户列表
	 * @param messageId 消息ID
	 * @param title 消息标题
	 * @param content 消息内容
	 * @param keyword 关键词，由用户自定义，用于标识消息的类型
	 */
	private void sendMessage(Integer tenantId, String userId, List<String> userIds, String messageId, String title, String content, String keyword) {
		// 启动线程发送消息
		Thread thread = new Thread(new MessageSenderThread(tenantId, userId, userIds, messageId, title, content, keyword));
		thread.start();
	}

	/**
	 * 消息发送线程
	 * 
	 * @author Terry.Zhong
	 */
	class MessageSenderThread implements Runnable {
		/**
		 * 租户ID
		 */
		private Integer tenantId;

		/**
		 * 用户ID
		 */
		private String userId;

		/**
		 * 用户ID集合
		 */
		private List<String> userIds;

		/**
		 * 消息ID
		 */
		private String messageId;

		/**
		 * 消息标题
		 */
		private String title;

		/**
		 * 消息内容
		 */
		private String content;

		/**
		 * 关键词，由用户自定义，用于标识消息的类型
		 */
		private String keyword;

		/**
		 * 客户ID
		 */
		private final static String CLIENT_ID = "c_00000000";

		/**
		 * 编码格式
		 */
		private final static String CHARSETNAME = "UTF-8";

		/**
		 * 构造函数
		 *
		 * @param tenantId 租户ID
		 * @param userId 用户ID
		 * @param userIds 用户ID列表
		 * @param title 消息标题
		 * @param content 消息内容
		 * @param keyword 关键词
		 */
		public MessageSenderThread(Integer tenantId, String userId, List<String> userIds, String messageId, String title, String content,
				String keyword) {
			this.tenantId = tenantId;
			this.userId = userId;
			this.userIds = userIds;
			this.messageId = messageId;
			this.title = title;

			this.content = content;
			this.keyword = keyword;
		}

		@Override
		public void run() {
			try {
				// 服务器地址
				String broker = "tcp://%s:%d";
				broker = String.format(broker, domainName, tcpPort);

				// 连接服务器
				MemoryPersistence persistence = new MemoryPersistence();
				MqttClient mqttClient = new MqttClient(broker, CLIENT_ID, persistence);

				MqttConnectOptions connOpts = new MqttConnectOptions();
				connOpts.setCleanSession(false);
				mqttClient.connect(connOpts);

				// 消息对象
				JSONObject jsonObject = new JSONObject();
				jsonObject.put("messageId", messageId);
				jsonObject.put("title", title);
				jsonObject.put("content", content);
				jsonObject.put("args", keyword);

				// 消息实体
				MqttMessage mqttMessage = new MqttMessage(jsonObject.toJSONString().getBytes(CHARSETNAME));
				mqttMessage.setQos(1);

				// 订阅号主题
				String topic = null;
				if (userId != null) {
					topic = tenantId + "_" + userId;
					mqttClient.publish(topic, mqttMessage);
				}

				if (userIds != null && userIds.size() > 0) {
					for (String string : userIds) {
						topic = tenantId + "_" + string;
						mqttClient.publish(topic, mqttMessage);
					}
				}
				mqttClient.disconnect();
			} catch (Exception e) {
				logger.error(String.format("用户消息发送失败, tenantId = %d, userId = %s, msg = %s", tenantId, userId, e.getMessage()));

				e.printStackTrace();
			}
		}
	}
}
