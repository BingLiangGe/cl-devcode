/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.pushmessage.service;

import com.chenlai.cloud.paas.pushmessage.bean.PushMessage;

/**
 * 
 * 消息推送接口
 * 
 * @author gavinzhou
 */
public interface IMessageService {
	/**
	 * 推送单播消息
	 * 
	 * @param pushMessage 消息体
	 * @param baiduPushUserId 百度推送云服务唯一userId
	 * @return 返回非1表示推送失败
	 * @author gavinzhou
	 */
	public int pushMessage2Single(PushMessage pushMessage, String baiduPushUserId);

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
}
