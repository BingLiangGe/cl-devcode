/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.pushmessage.baidu.service;

import java.util.List;

import com.baidu.yun.push.exception.PushClientException;
import com.baidu.yun.push.exception.PushServerException;
import com.baidu.yun.push.model.MsgSendInfo;
import com.chenlai.cloud.paas.pushmessage.baidu.entity.DeviceType;
import com.chenlai.cloud.paas.pushmessage.entity.Message;

/**
 * 消息推送接口
 * 
 * @author gavinzhou
 */
public interface IBaiduMessageService {
	/**
	 * 向单个设备推送消息
	 * 
	 * @param message 消息对象
	 * @param channelId 唯一设备编号
	 * @param deviceType 设备类型
	 * @return 消息ID
	 * @exception java.lang.Exception
	 */
	public String pushMessageToSingle(Message message, String channelId, DeviceType deviceType) throws Exception;

	/**
	 * 向多个设备推送消息
	 * 
	 * @param message 消息对象
	 * @param deviceType 设备类型
	 * @return 消息ID
	 * @exception java.lang.Exception
	 */
	public String pushMessageToAll(Message message, DeviceType deviceType) throws Exception;

	/**
	 * 根据消息ID获取消息推送结果
	 * 
	 * @param productCode 产品编码
	 * @param msgIds 消息ID，支持多个查询
	 * @param deviceType 设备编号
	 * @throws PushClientException
	 * @return List<MsgSendInfo> 查询结果
	 */
	public List<MsgSendInfo> queryMessageStatus(String productCode, String[] msgIds, DeviceType deviceType) throws PushClientException,
			PushServerException;
}
