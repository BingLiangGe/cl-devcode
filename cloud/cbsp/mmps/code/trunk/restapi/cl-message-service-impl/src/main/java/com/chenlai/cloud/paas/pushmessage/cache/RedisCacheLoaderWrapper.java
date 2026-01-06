/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage.cache;

import java.util.List;

import org.springframework.cache.Cache.ValueWrapper;
import org.springframework.data.redis.cache.RedisCacheManager;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

/**
 * 在线用户缓存读取类
 *
 * @author Terry.Zhong
 */
public class RedisCacheLoaderWrapper {

	/**
	 * 缓存名称
	 */
	private final static String CACHENAME = "d";

	/**
	 * 存储在线用户缓存的key值
	 */
	private static final String ONLINE_USERS = ":onlineusers";

	/**
	 * 缓存管理实例
	 */
	private static RedisCacheManager cacheManager;

	/**
	 * 设置CacheManager，通过Spring注入
	 *
	 * @param cacheManager CacheManager
	 */
	public static final void setCacheManager(RedisCacheManager cacheManager) {
		RedisCacheLoaderWrapper.cacheManager = cacheManager;
	}

	/**
	 * 根据键值取出缓存中的在线用户列表
	 *
	 * @param tenantId 租户ID
	 * @return
	 */
	public static List<JSONObject> getOnLineUsers(Integer tenantId) {
		ValueWrapper value = cacheManager.getCache(CACHENAME).get(tenantId + ONLINE_USERS);
		if (value == null) {
			return null;
		}

		return JSON.parseArray((String) value.get(), JSONObject.class);
	}
}
