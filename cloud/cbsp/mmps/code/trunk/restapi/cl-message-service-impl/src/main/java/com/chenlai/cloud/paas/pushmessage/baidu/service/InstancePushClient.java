/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage.baidu.service;

import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.baidu.yun.core.log.YunLogEvent;
import com.baidu.yun.core.log.YunLogHandler;
import com.baidu.yun.push.auth.PushKeyPair;
import com.baidu.yun.push.client.BaiduPushClient;
import com.baidu.yun.push.constants.BaiduPushConstants;
import com.chenlai.cloud.paas.pushmessage.dao.IMessageDao;

/**
 * 实例化消息推送客户端对象
 * 
 */
@Component
public class InstancePushClient {
	/**
	 * 日志读写器
	 */
	private org.slf4j.Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IMessageDao messageDao;

	/**
	 * 根据产品编码查询密钥信息
	 *
	 * @param productCode 产品编码
	 * @return
	 * @throws DataAccessException
	 */
	public BaiduPushClient getPushClientByProductCode(String productCode) throws DataAccessException {
		BaiduPushClient pushClient = null;
		PushKeyPair pair = null;
		if (!StringUtils.isEmpty(productCode)) {
			try {
				Map<String, Object> resultkey = messageDao.findBaiduKeyByProductCode(productCode);
				pair = new PushKeyPair(resultkey.get("apikey").toString(), resultkey.get("secretkey").toString());
				pushClient = new BaiduPushClient(pair, BaiduPushConstants.CHANNEL_REST_URL);

				// 注册YunLogHandler，获取本次请求的交互信息
				pushClient.setChannelLogHandler(new YunLogHandler() {
					@Override
					public void onHandle(YunLogEvent event) {
						System.out.println(event.getMessage());
					}
				});
			} catch (DataAccessException e) {
				logger.error("数据查询异常", e);
				throw e;
			}
		}

		return pushClient;
	}
}
