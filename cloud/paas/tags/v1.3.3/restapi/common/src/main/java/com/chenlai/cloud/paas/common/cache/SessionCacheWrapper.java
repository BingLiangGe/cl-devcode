/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.cache;

import java.util.concurrent.TimeUnit;

import junit.framework.Assert;

import org.springframework.cache.Cache.ValueWrapper;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.core.RedisTemplate;

import com.chenlai.cloud.paas.common.session.UserSession;

/**
 * Session缓存的包装类
 *
 * @author Tony.Tong
 */
public class SessionCacheWrapper {
	private final static String CACHENAME = "s";

	private static RedisCacheManager sessionCacheManager;

	private static RedisTemplate<String, Object> redisTemplate;

	private static Long expiredTime;

	/**
	 * 设置CacheManager，通过Spring注入.
	 *
	 * @param sessionCacheManager 专用于Session的CacheManager.
	 */
	public static final void setSessionCacheManager(RedisCacheManager sessionCacheManager) {
		SessionCacheWrapper.sessionCacheManager = sessionCacheManager;
	}

	/**
	 * 设置RedisTemplate, 用于刷新过期时间.
	 *
	 * @param redisTemplate RedisTemplate对象
	 */
	public static final void setRedisTemplate(RedisTemplate<String, Object> redisTemplate) {
		SessionCacheWrapper.redisTemplate = redisTemplate;
	}

	/**
	 * 设置Session过期时间，通过Spring注入.
	 *
	 * @param sessionTimeout Session过期时间
	 */
	public static final void setExpiredTime(Long expiredTime) {
		SessionCacheWrapper.expiredTime = expiredTime;
	}

	/**
	 * 从缓存读取Session Id，如果缓存没有，则返回null.
	 *
	 * @param sessionId Session Id.
	 * @return 返回UserSession.
	 */
	public static UserSession get(String sessionId) {
		Assert.assertNotNull(sessionId, "Session Id不得为空！");
		if (sessionId == null) {
			return null;
		}

		ValueWrapper value = sessionCacheManager.getCache(CACHENAME).get(sessionId);
		UserSession session = null;
		if (value != null) {
			session = (UserSession) value.get();
			touch(session);
		}
		return session;
	}

	/**
	 * 从缓存读取Session Id，如果缓存没有，则返回null.
	 *
	 * @param sessionId Session Id.
	 * @return 返回UserSession.
	 */
	public static UserSession getWithoutTouch(String sessionId) {
		Assert.assertNotNull(sessionId, "Session Id不得为空！");
		if (sessionId == null) {
			return null;
		}

		ValueWrapper value = sessionCacheManager.getCache(CACHENAME).get(sessionId);
		UserSession session = null;
		if (value != null) {
			session = (UserSession) value.get();
		}
		return session;
	}

	/**
	 * 将Session Id放入缓存中.
	 *
	 * @param sessionId Session Id.
	 */
	public static void put(String sessionId, UserSession session) {
		Assert.assertNotNull(sessionId, "Session Id不得为空！");
		sessionCacheManager.getCache(CACHENAME).put(sessionId, session);
	}

	/**
	 * 将Session Id从缓存中去除.
	 *
	 * @param sessionId Session Id.
	 */
	public static void evict(String sessionId) {
		Assert.assertNotNull(sessionId, "Session ID不得为空！");
		sessionCacheManager.getCache(CACHENAME).evict(sessionId);
	}

	public static void touch(UserSession userSession) {
		String redisKey = CACHENAME + ":" + userSession.getSessionId();
		redisTemplate.expire(redisKey, expiredTime, TimeUnit.SECONDS);
	}
}
