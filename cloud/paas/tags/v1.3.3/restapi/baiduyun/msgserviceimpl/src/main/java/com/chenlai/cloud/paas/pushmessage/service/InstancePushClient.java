/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage.service;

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
import com.chenlai.cloud.paas.pushmessage.dao.PushMessageDao;

/**
 * 
 * 实例化消息推送客户端对象
 * 
 * @author gavinzhou
 * @version 1.0.0
 * @date：2015年8月31日-下午3:12:50
 */
@Component
public class InstancePushClient {
	private org.slf4j.Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private PushMessageDao pushMessageDao;

	public BaiduPushClient getPushClientByProductCode(String productCode) throws DataAccessException {
		BaiduPushClient pushClient = null;
		PushKeyPair pair = null;
		if (!StringUtils.isEmpty(productCode)) {
			try {
				Map<String, Object> resultkey = pushMessageDao.findBaiduKeyByProductcode(productCode);
				pair = new PushKeyPair(resultkey.get("apikey").toString(), resultkey.get("secretkey").toString());
				pushClient = new BaiduPushClient(pair, BaiduPushConstants.CHANNEL_REST_URL);
				// 3. 注册YunLogHandler，获取本次请求的交互信息
				pushClient.setChannelLogHandler(new YunLogHandler() {
					public void onHandle(YunLogEvent event) {
						System.out.println(event.getMessage());
					}
				});
			} catch (DataAccessException e) {
				log.error("数据查询异常", e);
				throw e;
			}
		}
		return pushClient;
	}
}
