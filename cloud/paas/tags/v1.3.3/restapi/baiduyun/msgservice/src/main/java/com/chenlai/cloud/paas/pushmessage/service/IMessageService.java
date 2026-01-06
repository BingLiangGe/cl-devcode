/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.pushmessage.service;

import java.util.List;

import com.baidu.yun.push.exception.PushClientException;
import com.baidu.yun.push.exception.PushServerException;
import com.baidu.yun.push.model.MsgSendInfo;
import com.chenlai.cloud.paas.pushmessage.bean.PushMessage;

/**
 * 
 * 消息推送接口
 * 
 * @author gavinzhou
 */
public interface IMessageService {
	/**
	 * 
	 * 向单个设备推送消息
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年8月31日-下午4:45:16
	 * @param pushMessage 消息对象
	 * @param channelId 唯一设备编号
	 * @param deviceType 设备类型，1 for web, 2 for pc, 3 for android, 4 for ios, 5 for wp.
	 * @return String 百度消息ID
	 * @exception java.lang.Exception
	 */
	public String pushMessageToSingle(PushMessage pushMessage, String channelId, Integer deviceType) throws Exception;

	/**
	 * 
	 * 向多个设备推送消息
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年8月31日-下午6:08:10
	 * @param pushMessage 消息对象
	 * @param deviceType 设备类型，1 for web, 2 for pc, 3 for android, 4 for ios, 5 for wp.
	 * @throws Exception
	 * @return String 百度消息ID
	 * @exception java.lang.Exception
	 */
	public String pushMessageToAll(PushMessage pushMessage, Integer deviceType) throws Exception;

	/**
	 * 更新消息
	 * 
	 * @param messageId 消息id
	 * @param isRead 是否已读 0：未读 1：已读
	 */
	public void updateMarkPushMessage(Integer tenantId, String messageId, boolean isRead);

	/**
	 * 
	 * 查询消息列表
	 *
	 * @param pushMessage 查询条件
	 * @return
	 */
	public String queryMessageList(PushMessage pushMessage);

	/**
	 * 
	 * 根据消息ID获取消息推送结果
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月7日-下午6:07:37
	 * @param productCode 产品编码
	 * @param msgIds 消息ID，支持多个查询
	 * @param deviceType 设备编号
	 * @throws PushClientException
	 * @return List<MsgSendInfo> 查询结果
	 * @exception
	 */
	public List<MsgSendInfo> queryMsgStatus(String productCode, String[] msgIds, Integer deviceType) throws PushClientException, PushServerException;
}
