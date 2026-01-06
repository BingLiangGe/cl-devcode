/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.pushmessage.service;

import java.util.List;
import java.util.Map;

import com.baidu.yun.push.exception.PushClientException;
import com.baidu.yun.push.exception.PushServerException;
import com.baidu.yun.push.model.MsgSendInfo;
import com.chenlai.cloud.paas.pushmessage.baidu.entity.DeviceType;
import com.chenlai.cloud.paas.pushmessage.entity.Message;
import com.chenlai.cloud.paas.pushmessage.entity.QueryMessage;
import com.chenlai.cloud.paas.pushmessage.mqtt.entity.MqttServer;

/**
 * 消息推送接口
 * 
 * @author Terry.Zhong
 */
public interface IMessageService {
	/**
	 * 向单一用户推送消息
	 * 
	 * @param tenantId 租户ID
	 * @param fromUserId 发送方用户ID
	 * @param fromUserName 发送方用户名称
	 * @param toUserId 接收方用户ID
	 * @param title 消息标题
	 * @param content 消息内容
	 * @param keyword 关键词，由用户自定义，用于标识消息的类型
	 * @return 消息ID
	 */
	public String pushMessage(Integer tenantId, String fromUserId, String fromUserName, String toUserId, String title, String content, String keyword);

	/**
	 * 向多个用户推送消息
	 * 
	 * @param tenantId 租户ID
	 * @param fromUserId 发送方用户ID
	 * @param fromUserName 发送方用户名称
	 * @param toUserIds 接收方用户ID列表
	 * @param title 消息标题
	 * @param content 消息内容
	 * @param keyword 关键词，由用户自定义，用于标识消息的类型
	 * @return map对象， key为目标用户ID，value为消息ID
	 */
	public Map<String, String> pushMessage(Integer tenantId, String fromUserId, String fromUserName, List<String> toUserIds, String title,
			String content, String keyword);

	/**
	 * 向某一租户的所有用户推送消息
	 * 
	 * @param tenantId 租户ID
	 * @param fromUserId 发送方用户ID
	 * @param fromUserName 发送方用户名称
	 * @param title 消息标题
	 * @param content 消息内容
	 * @param keyword 关键词，由用户自定义，用于标识消息的类型
	 * @return map对象， key为目标用户ID，value为消息ID
	 */
	public Map<String, String> pushMessage(Integer tenantId, String fromUserId, String fromUserName, String title, String content, String keyword);

	/**
	 * 更新消息
	 * 
	 * @param message 消息实体类
	 */
	public void updateMessage(Message message);

	/**
	 * 更新消息状态为已读
	 * 
	 * @param tenantId 租户ID
	 * @param messageId 消息ID
	 */
	public void updateMessage(Integer tenantId, String messageId);

	/**
	 * 更新用户的消息状态为已读
	 *
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @param messageId 消息ID
	 */
	public void updateMessage(Integer tenantId, String userId, String messageId);

	/**
	 * 查询推送消息列表，返回JSON格式的字符串
	 * 
	 * @param message 查询条件
	 * @return
	 */
	public String queryMessage(QueryMessage message);

	/**
	 * 查询推送消息列表
	 *
	 * @param message 查询条件
	 * @return 返回实体对象
	 */
	public List<Message> queryMessageList(QueryMessage message);

	/**
	 * 根据消息ID获取消息推送结果
	 * 
	 * @param productCode 产品编码
	 * @param msgIds 消息ID，支持多个查询
	 * @param deviceType 设备类型
	 * @throws PushClientException
	 * @return List<MsgSendInfo> 查询结果
	 * @exception
	 */
	public List<MsgSendInfo> queryMessageStatus(String productCode, String[] msgIds, DeviceType deviceType) throws PushClientException,
			PushServerException;

	/**
	 * 查询MQTT服务器配置
	 *
	 * @return 返回实体对象
	 */
	public MqttServer queryMqttServer();
}
