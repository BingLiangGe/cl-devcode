/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.pushmessage;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.StringUtils;
import com.alibaba.fastjson.JSON;
import com.baidu.yun.channel.auth.ChannelKeyPair;
import com.baidu.yun.channel.client.BaiduChannelClient;
import com.baidu.yun.channel.exception.ChannelClientException;
import com.baidu.yun.channel.exception.ChannelServerException;
import com.baidu.yun.channel.model.PushBroadcastMessageRequest;
import com.baidu.yun.channel.model.PushBroadcastMessageResponse;
import com.baidu.yun.channel.model.PushUnicastMessageRequest;
import com.baidu.yun.channel.model.PushUnicastMessageResponse;
import com.baidu.yun.core.log.YunLogEvent;
import com.baidu.yun.core.log.YunLogHandler;
import com.chenlai.cloud.paas.pushmessage.bean.PushMessage;
import com.chenlai.cloud.paas.pushmessage.dao.PushMessageDao;
import com.chenlai.cloud.paas.pushmessage.service.IMessageService;

/**
 * 
 * 消息推送接口实现
 * 
 * @author gavinzhou
 */
@Service("messageService")
public class MessageServiceImpl implements IMessageService {

	@Autowired
	private PushMessageDao pushMessageDao;

	private static BaiduChannelClient channelClient;

	protected static String appId;

	protected static String pushApiKey;

	protected static String pushSecretKey;

	private static final String APP_ID = "app.id";

	private static final String PUSH_API_KEY = "push.api.key";

	private static final String PUSH_SECRET_KEY = "push.secret.key";

	private org.slf4j.Logger log = LoggerFactory.getLogger(this.getClass());
	static {
		// 1. 设置developer平台的appId/ApiKey/SecretKey
		appId = PropertiesUtils.getStringValue(APP_ID);
		pushApiKey = PropertiesUtils.getStringValue(PUSH_API_KEY);
		pushSecretKey = PropertiesUtils.getStringValue(PUSH_SECRET_KEY);
		ChannelKeyPair pair = new ChannelKeyPair(pushApiKey, pushSecretKey);
		// 2. 创建BaiduChannelClient对象实例
		channelClient = new BaiduChannelClient(pair);
		// 3. 若要了解交互细节，请注册YunLogHandler类
		channelClient.setChannelLogHandler(new YunLogHandler() {

			public void onHandle(YunLogEvent event) {
				System.out.println(event.getMessage());
			}
		});
	}

	public void updateMarkPushMessage(Integer tenantId, String messageId, boolean isRead) {
		if (!StringUtils.isEmpty(messageId)) {
			pushMessageDao.updateReadMark(Integer.parseInt(messageId), isRead, tenantId);
		}

	}

	/**
	 * 推送单播消息
	 * 
	 * @param deviceType 1: web 2: pc 3:android
	 * @param message 消息内容
	 * @param messageType 消息类型 0：公告 1：重要通知
	 * @param userId 百度推送userId
	 * @throws Exception
	 */
	private int pushMessageByUserId(Integer deviceType, String message, Integer messageType, String userId) throws Exception {
		PushUnicastMessageResponse response = new PushUnicastMessageResponse();
		try {
			// 4. 创建请求类对象
			PushUnicastMessageRequest request = new PushUnicastMessageRequest();
			request.setDeviceType(deviceType);
			request.setUserId(userId);
			// request.setMessageType(messageType);
			request.setMessage(message);
			// 5. 调用pushMessage接口
			response = channelClient.pushUnicastMessage(request);
		} catch (ChannelClientException e) {
			throw e;
		} catch (ChannelServerException e) {
			throw e;
		} catch (Exception e) {
			throw e;
		}
		return response.getSuccessAmount();
	}

	/**
	 * 推送广播消息
	 * 
	 * @param deviceType 1: web 2: pc 3:android
	 * @param message 消息内容 0：公告 1：重要通知
	 * @param messageType 消息类型 0：公告 1：重要通知
	 * @throws Exception
	 */
	@SuppressWarnings("unused")
	private int pushMessageToAll(Integer deviceType, String message, Integer messageType) throws Exception {
		PushBroadcastMessageResponse response = new PushBroadcastMessageResponse();
		try {
			// 4. 创建请求类对象
			PushBroadcastMessageRequest request = new PushBroadcastMessageRequest();
			request.setDeviceType(deviceType);
			request.setMessageType(messageType);
			request.setMessage(message);
			// 5. 调用pushMessage接口
			response = channelClient.pushBroadcastMessage(request);

		} catch (ChannelClientException e) {
			throw e;
		} catch (ChannelServerException e) {
			throw e;
		} catch (Exception e) {
			throw e;
		}
		return response.getSuccessAmount();
	}

	/**
	 * 拼接消息内容
	 * 
	 * @param message
	 * @return
	 */
	private String createMessageContex(PushMessage message) {
		StringBuffer text = new StringBuffer();
		text.append("{\"title\":\"");
		if (message.getMessageType().intValue() == 1) {
			text.append(message.getSourceName());
		} else {
			text.append(message.getMessageContent());
		}
		text.append("\",\"description\":\"");
		text.append(message.getMessageContent());
		text.append("\",\"custom_content\":{");
		text.append("\"sourceName\":");
		text.append("\"" + message.getSourceName() + "\",");
		text.append("\"messageContent\":");
		text.append("\"" + message.getMessageContent() + "\",");
		text.append("\"messageId\":");
		text.append("\"" + message.getMessageId() + "\"");
		text.append("}}");
		return text.toString();
	}

	public int pushMessage2Single(PushMessage pushMessage, String baiduPushUserId) {
		int pushResult = 1;// 推送结果
		// 封装消息对象
		pushMessage.setRead(false);
		if (!StringUtils.isEmpty(baiduPushUserId)) {
			pushMessage.setSuccess(true);
			Integer messageId = pushMessageDao.insertPushMessage(pushMessage);
			try {
				pushMessage.setMessageId(messageId);
				pushResult = pushMessageByUserId(3, createMessageContex(pushMessage), pushMessage.getMessageType(), baiduPushUserId);
				if (pushResult != 1) {
					log.info("消息推送失败！");
					// 消息推送失败
					pushMessageDao.updateSuccess(messageId, 0, pushMessage.getTenantId());
				} else {
					log.info("消息推送成功！");
				}
			} catch (Exception e) {
				log.error("百度云消息推送异常！", e);
				// 消息推送异常
				pushMessageDao.updateSuccess(messageId, 0, pushMessage.getTenantId());
			}
		} else {
			log.info("用户[" + pushMessage.getTargetName() + "]没有维护百度推送userId!");
			pushMessage.setSuccess(false);
			pushMessageDao.insertPushMessage(pushMessage);
		}
		return pushResult;
	}

	public String queryMessageList(PushMessage pushMessage) {
		List<PushMessage> list = new ArrayList<PushMessage>();
		if (null != pushMessage) {
			list = pushMessageDao.queryMessageList(pushMessage);
		}
		String jsonStr = JSON.toJSONString(list, true);
		return jsonStr;
	}
}
