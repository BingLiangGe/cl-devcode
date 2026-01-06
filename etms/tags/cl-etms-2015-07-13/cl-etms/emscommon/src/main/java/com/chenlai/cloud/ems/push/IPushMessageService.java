/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.push;

import java.util.List;

/**
 *  消息推送Service
 * 
 * @auther piano.pi	
 */
public interface IPushMessageService {
	
	/**
	 * 
	 * 消息查询方法.
	 *
	 * @param pushMessage
	 * @return
	 */
	public List<PushMessage> queryAllPushMessage(PushMessage pushMessage);
	
	
	/**
	 * 
	 * 添加推送消息.
	 *
	 * @param pushMessage
	 */
	public void savePushMessage(List<PushMessage> pushMessages);
	
	
	/**
	 * 
	 * 标记推送消息已读状态.
	 *
	 * @param messageId
	 * @param isRead
	 */
	public void markPushMessageIsRead(Integer messageId,Integer isRead);

}

