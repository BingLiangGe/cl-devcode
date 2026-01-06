/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.pushmanager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;

import com.baidu.yun.channel.auth.ChannelKeyPair;
import com.baidu.yun.channel.client.BaiduChannelClient;
import com.baidu.yun.channel.exception.ChannelClientException;
import com.baidu.yun.channel.exception.ChannelServerException;
import com.baidu.yun.channel.model.PushBroadcastMessageRequest;
import com.baidu.yun.channel.model.PushUnicastMessageRequest;
import com.baidu.yun.core.log.YunLogEvent;
import com.baidu.yun.core.log.YunLogHandler;

//import com.chenlai.cloud.ems.util.PropertiesUtils;

/**
 * 百度推送类
 * 
 * @auther piano.pi
 */
public abstract class AbstractPushManager implements IPushManager {

	protected static String appId;

	protected static String pushApiKey;

	protected static String pushSecretKey;

	protected static BaiduChannelClient channelClient;

	@Value("#{properties['app.id']}")
	private static String APP_ID;

	@Value("#{properties['push.api.key']}")
	private static String PUSH_API_KEY;

	@Value("#{properties['push.secret.key']}")
	private static String PUSH_SECRET_KEY;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	static {
		// appId = PropertiesUtils.getStringValue(APP_ID);

		appId = APP_ID;

		// 1. 设置developer平台的ApiKey/SecretKey
		// pushApiKey = PropertiesUtils.getStringValue(PUSH_API_KEY);
		// pushSecretKey = PropertiesUtils.getStringValue(PUSH_SECRET_KEY);

		pushApiKey = PUSH_API_KEY;
		pushSecretKey = PUSH_SECRET_KEY;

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

	public void pushSingleMessage(Integer deviceType, String message, Integer messageType, String userId) {
		try {
			// 4. 创建请求类对象
			PushUnicastMessageRequest request = new PushUnicastMessageRequest();
			request.setDeviceType(deviceType);
			request.setUserId(userId);

			request.setMessageType(messageType);
			request.setMessage(message);

			// 5. 调用pushMessage接口
			channelClient.pushUnicastMessage(request);

		} catch (ChannelClientException e) {
			// 处理客户端错误异常
			log.error("百度发送失败:客户端错误", e);
		} catch (ChannelServerException e) {
			// 处理服务端错误异常
			log.error("百度发送失败:服务端错误", e);
		} catch (Exception e) {
			log.error("百度发送失败:系统错误", e);
		}

	}

	public void pushMessage(Integer deviceType, String message, Integer messageType) {
		try {
			// 4. 创建请求类对象
			PushBroadcastMessageRequest request = new PushBroadcastMessageRequest();
			request.setDeviceType(deviceType);
			request.setMessageType(messageType);
			request.setMessage(message);

			// 5. 调用pushMessage接口
			channelClient.pushBroadcastMessage(request);

		} catch (ChannelClientException e) {
			// 处理客户端错误异常
			log.error("百度发送失败:客户端错误", e);
		} catch (ChannelServerException e) {
			// 处理服务端错误异常
			log.error("百度发送失败:服务端错误", e);
		} catch (Exception e) {
			log.error("百度发送失败:系统错误", e);
		}
	}

}
