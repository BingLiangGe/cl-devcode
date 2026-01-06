/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.onlinemessage.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.boss.onlinemessage.entity.CustomInfoMsgpublish;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;

/**
 * 群发消息service
 * 
 * @author abin.ge
 */
public interface IBulkMessagingService {

	/**
	 * 消息群发,保存已发消息
	 *
	 * @param insertRows 消息记录
	 * @param tenantId 租户ID
	 * @param publisher 消息发布者
	 */
	public void insertBulkMessaging(List<CustomInfoMsgpublish> insertRows, Integer tenantId, int publisher);

	/**
	 * 逐行保存每条消息明细
	 *
	 * @param insertRows 消息记录
	 * @param userName
	 */
	public void insertBulkMessagingDetail(List<CustomInfoMsgpublish> insertRows, String userName);

	/**
	 * 查询已发布的消息明细信息
	 *
	 * @param params
	 * @return
	 */
	public DynamicExchangeEntity getBulkMessagingDetail(Map<String, Object> params);

	/**
	 * 
	 * 查询已发布的消息
	 *
	 * @param params
	 * @return
	 */
	public DynamicExchangeEntity getMsgPublishInfo(Map<String, Object> params);

	/**
	 * 
	 * 查询已发布的消息明细
	 * 
	 * @param tenantId 租户ID
	 * @param msgId 消息ID
	 * @return
	 */
	public List<CustomInfoMsgpublish> getBulkMessagingDetail(Integer msgId);

}
