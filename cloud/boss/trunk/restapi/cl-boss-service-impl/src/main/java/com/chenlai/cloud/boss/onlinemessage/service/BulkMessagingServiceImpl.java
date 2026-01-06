/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.onlinemessage.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.boss.onlinemessage.dao.IBulkMessagingDao;
import com.chenlai.cloud.boss.onlinemessage.entity.CustomInfoMsgpublish;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 群发消息实现类
 * 
 * @author abin.ge
 */
@Service("BulkMessagingService")
public class BulkMessagingServiceImpl implements IBulkMessagingService {

	private static Logger log = LoggerFactory.getLogger(BulkMessagingServiceImpl.class);

	@Autowired
	private IBulkMessagingDao bulkMessagingDao;

	@Override
	public void insertBulkMessaging(List<CustomInfoMsgpublish> insertRows, Integer tenantId, int publisher) {

		for (CustomInfoMsgpublish customInfoMsgpublish : insertRows) {
			customInfoMsgpublish.setTenantId(tenantId);
			customInfoMsgpublish.setPublisher(publisher);
			customInfoMsgpublish.setPublishTime(new Date());
			bulkMessagingDao.insertBulkMessaging(customInfoMsgpublish);
		}
	}

	@Override
	public void insertBulkMessagingDetail(List<CustomInfoMsgpublish> insertRows, String userName) {
		for (CustomInfoMsgpublish customInfoMsgpublish : insertRows) {
			List<Integer> receiverIds = customInfoMsgpublish.getReceiverIds();
			for (Integer i = 0; i < receiverIds.size(); i++) {
				customInfoMsgpublish.setMsgId(customInfoMsgpublish.getMsgId());
				customInfoMsgpublish.setReceiverType(customInfoMsgpublish.getReceiverType());
				customInfoMsgpublish.setReceiverId(receiverIds.get(i));
				customInfoMsgpublish.setUserName(userName);
				customInfoMsgpublish.setSendTime(new Date());
				bulkMessagingDao.insertBulkMessagingDetail(customInfoMsgpublish);
				if (log.isInfoEnabled()) {
					log.info("发送消息：【" + customInfoMsgpublish.getMsgTitle() + "】 成功！");
				}
			}
		}
	}

	@Override
	public DynamicExchangeEntity getBulkMessagingDetail(Map<String, Object> params) {

		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		List<IDynamicEntity> result = bulkMessagingDao.getBulkMessagingDetail(params);
		entity.setMain(result);
		return entity;
	}

	@Override
	public DynamicExchangeEntity getMsgPublishInfo(Map<String, Object> params) {
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		List<IDynamicEntity> result = bulkMessagingDao.getMsgPublishInfo(params);
		entity.setMain(result);
		return entity;
	}

	@Override
	public List<CustomInfoMsgpublish> getBulkMessagingDetail(Integer msgId) {
		return bulkMessagingDao.getBulkMessagingDetail(msgId);
	}
}
