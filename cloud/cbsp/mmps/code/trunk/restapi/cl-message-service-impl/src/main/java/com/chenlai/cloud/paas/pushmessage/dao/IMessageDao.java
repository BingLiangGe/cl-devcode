/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.pushmessage.IMessageMarker;
import com.chenlai.cloud.paas.pushmessage.entity.Message;
import com.chenlai.cloud.paas.pushmessage.entity.QueryMessage;

/**
 * DAO层
 * 
 * @author Terry.Zhong
 */
public interface IMessageDao extends IMessageMarker {
	/**
	 * 添加一条推送消息.
	 *
	 * @param message
	 */
	public void addMessage(Message message);

	/**
	 * 更新一条推送消息.
	 *
	 * @param message
	 */
	public void updateMessage(Message message);

	/**
	 * 更新消息的状态为已读
	 *
	 * @param tenantId 租户ID
	 * @param userId 用户ID，可留空
	 * @param messageId 消息ID
	 */
	public void updateState(@Param(value = "tenantId") Integer tenantId, @Param(value = "userId") String userId,
			@Param(value = "messageId") String messageId);

	/**
	 * 更新消息推送结果标识
	 * 
	 * @param tenantId 租户ID
	 * @param userId 用户ID，可留空
	 * @param messageId 消息ID
	 * @param isSuccess 0：失败 1：成功
	 */
	public void updateSuccess(@Param(value = "tenantId") Integer tenantId, @Param(value = "userId") String userId,
			@Param(value = "messageId") String messageId, @Param(value = "isSuccess") Integer isSuccess);

	/**
	 * 查询消息
	 * 
	 * @param param 参数条件
	 * @return
	 */
	public List<Message> queryMessageList(QueryMessage query);

	/**
	 * 根据产品编码查询对应的百度key
	 * 
	 * @param productCode 产品编码
	 * @return Map<String,String>
	 * @exception
	 */
	public Map<String, Object> findBaiduKeyByProductCode(@Param(value = "productCode") String productCode);
}
