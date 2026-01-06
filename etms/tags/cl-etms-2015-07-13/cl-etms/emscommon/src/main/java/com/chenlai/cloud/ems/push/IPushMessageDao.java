/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.push;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 *  消息推送DAO
 * 
 * @auther piano.pi	
 */

public interface IPushMessageDao extends IMybatisDao {

	/**
	 * 
	 * 推送消息查询.
	 *
	 * @param pushMessage
	 * @return
	 */
	public List<PushMessage> queryAllPushMessage(PushMessage pushMessage);
	
	
	/**
	 * 
	 * 添加一条推送消息.
	 *
	 * @param pushMessage
	 */
	public void insertPushMessage(PushMessage pushMessage);
	
	
	/**
	 * 
	 * 消息已读标记.
	 *
	 * @param messageId
	 * @param isRead
	 */
	public void updateReadMark(@Param("messageId")Integer messageId,@Param("isRead")Integer isRead);
}

