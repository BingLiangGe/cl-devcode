/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.data;

import redis.clients.jedis.JedisPubSub;

import com.chenlai.cloud.paas.common.cache.RedisCacheLoaderWrapper;

/**
 * 接收session过期的订阅号
 * 
 * @author Terry.Zhong
 */
public class OnLineUsersSubscribe extends JedisPubSub {
	@Override
	public void onPMessage(String pattern, String channel, String message) {
		super.onPMessage(pattern, channel, message);
		if (channel.contains("expired") && (message.startsWith("s:") || message.startsWith("app:"))) {
			// 移除令牌的前缀
			String token = message.replaceAll("s:", "");
			token = message.replaceAll("app:", "");
			RedisCacheLoaderWrapper.removeOnLineUsers(token);
		}
	}
}
