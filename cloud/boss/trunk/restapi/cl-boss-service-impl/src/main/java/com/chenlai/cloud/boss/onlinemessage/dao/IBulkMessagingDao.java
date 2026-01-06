/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.onlinemessage.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.boss.IBossMarker;
import com.chenlai.cloud.boss.onlinemessage.entity.CustomInfoMsgpublish;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 消息群发dao
 * 
 * @author abin.ge
 */
public interface IBulkMessagingDao extends IBossMarker {

	/**
	 * 消息群发,保存发布的消息
	 *
	 * @param customInfoMsgpublish
	 */
	public void insertBulkMessaging(CustomInfoMsgpublish customInfoMsgpublish);

	/**
	 * 保存明细信息
	 *
	 * @param customInfoMsgpublish
	 */
	public void insertBulkMessagingDetail(CustomInfoMsgpublish customInfoMsgpublish);

	/**
	 * 查询已发布的消息明细信息
	 *
	 * @param params
	 * @return
	 */
	public List<IDynamicEntity> getBulkMessagingDetail(Map<String, Object> params);

	/**
	 * 
	 * 查询已发布的消息
	 *
	 * @param params
	 * @return
	 */
	public List<IDynamicEntity> getMsgPublishInfo(Map<String, Object> params);

	/**
	 * 
	 * 查询已发布的消息明细信息
	 *
	 * @param msgId
	 * @return
	 */
	public List<CustomInfoMsgpublish> getBulkMessagingDetail(@Param("msgId") Integer msgId);

}
