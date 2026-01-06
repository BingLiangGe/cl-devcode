/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.cache;

import java.util.concurrent.TimeUnit;

import junit.framework.Assert;

import org.springframework.cache.Cache.ValueWrapper;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.core.RedisTemplate;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.paas.common.session.UserSession;

/**
 * Session缓存的包装类
 *
 * @author Tony.Tong
 */
@SuppressWarnings("deprecation")
public class SessionCacheWrapper {

	private final static String CACHENAME = "s";

	private final static String CACHENAME_APP = "app";

	/**
	 * 移动端
	 */
	private final static String APP_CLIENTTYPE = "M";

	private static RedisCacheManager sessionCacheManager;

	private static RedisTemplate<String, Object> redisTemplate;

	private static Long expiredTime;

	private static Long appExpiredTime;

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
	 * 设置移动端Session过期时间，通过Spring注入.
	 *
	 * @param sessionTimeout Session过期时间
	 */
	public static final void setAppExpiredTime(Long expiredTime) {
		SessionCacheWrapper.appExpiredTime = expiredTime;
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
		UserSession session = null;
		ValueWrapper value = sessionCacheManager.getCache(CACHENAME).get(sessionId);
		if (value == null) {
			value = sessionCacheManager.getCache(CACHENAME_APP).get(sessionId);
		}
		if (value != null) {
			session = JSON.parseObject((String) value.get(), UserSession.class);
			touch(session);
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
	 * 
	 * 以json格式式存放session
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年11月6日-下午3:54:20
	 * @param sessionId
	 * @param session
	 * @return void
	 * @exception
	 */
	public static void putSessionJson(String sessionId, String session, String clientType) {
		Assert.assertNotNull(sessionId, "Session Id不得为空！");
		if (APP_CLIENTTYPE.equals(clientType)) {
			sessionCacheManager.setDefaultExpiration(appExpiredTime);
			sessionCacheManager.getCache(CACHENAME_APP).put(sessionId, session);
		} else {
			sessionCacheManager.setDefaultExpiration(expiredTime);
			sessionCacheManager.getCache(CACHENAME).put(sessionId, session);
		}
	}

	/**
	 * 将Session Id从缓存中去除.
	 *
	 * @param sessionId Session Id.
	 */
	public static void evict(String sessionId, String clientType) {
		Assert.assertNotNull(sessionId, "Session ID不得为空！");
		if (APP_CLIENTTYPE.equals(clientType)) {
			sessionCacheManager.getCache(CACHENAME_APP).evict(sessionId);
		} else {
			sessionCacheManager.getCache(CACHENAME).evict(sessionId);
		}
	}

	public static void touch(UserSession userSession) {
		if (APP_CLIENTTYPE.equals(userSession.getClientType())) {
			String redisKey = CACHENAME_APP + ":" + userSession.getSessionId();
			redisTemplate.expire(redisKey, appExpiredTime, TimeUnit.SECONDS);
		} else {
			String redisKey = CACHENAME + ":" + userSession.getSessionId();
			redisTemplate.expire(redisKey, expiredTime, TimeUnit.SECONDS);
		}
	}
}
