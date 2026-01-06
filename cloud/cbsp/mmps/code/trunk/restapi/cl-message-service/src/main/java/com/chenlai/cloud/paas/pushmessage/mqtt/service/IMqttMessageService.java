/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage.mqtt.service;

import java.util.List;

/**
 * MQTT消息发送接口
 *
 * @author Terry.Zhong
 */
public interface IMqttMessageService {
	/**
	 * 给用户发送消息
	 *
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @param title 消息标题
	 * @param content 消息内容
	 * @param keyword 关键词，由用户自定义，用于标识消息的类型
	 * @return 消息ID
	 */
	String sendMessage(Integer tenantId, String userId, String title, String content, String keyword);

	/**
	 * 给用户组发送消息
	 *
	 * @param tenantId 租户ID
	 * @param userIds 用户ID列表
	 * @param title 消息标题
	 * @param content 消息内容
	 * @param keyword 关键词，由用户自定义，用于标识消息的类型
	 * @return 消息ID
	 */
	String sendMessage(Integer tenantId, List<String> userIds, String title, String content, String keyword);
}
