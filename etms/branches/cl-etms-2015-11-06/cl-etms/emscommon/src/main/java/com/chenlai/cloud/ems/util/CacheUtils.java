/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util;

import java.util.concurrent.TimeUnit;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import com.chenlai.cloud.ems.basicdata.SessionUser;

/**
 * 
 * Cookie 工具类
 *
 */
@Component
public final class CacheUtils {

//	@Autowired
	private static RedisTemplate<String, Object> redisTemplate;
	
	
	  @Autowired
	 public CacheUtils(RedisTemplate<String, Object> redisTemplate) {
		  CacheUtils.redisTemplate = redisTemplate;
	
	 }

	/**
	 * 日志
	 */
	protected static Logger logger = LoggerFactory.getLogger(CacheUtils.class);

	/**
	 * 设置redisCache的值
	 * 
	 * @param request
	 * @param key
	 * @param value
	 */
	public static void setAttr(String key, int interval, String value) {

		redisTemplate.opsForValue().set(key, value);
		redisTemplate.expire(key, interval, TimeUnit.SECONDS);
	}

	/**
	 * 获取redisCache的值
	 * 
	 * @param request
	 * @param key
	 * @param value
	 */
	public static Object getAttr(String key) {
		return redisTemplate.opsForValue().get(key);
	}

	/**
	 * 删除Session值
	 * 
	 * @param request
	 * @param key
	 */
	public static void removeAttr(String key) {
		redisTemplate.delete(key);
	}

	/**
	 * 从redisCache中删除用户信息
	 * 
	 * @param request
	 * @return SysUser
	 */
	public static void removeUser(HttpServletRequest request) {
		removeAttr(CommonContains.ETMS + "B:" + request.getSession().getId());
	}

	/**
	 * 设置用户信息到redisCache中
	 * 
	 * @param request
	 * @return SysUser
	 */
	public static void setUser(HttpServletRequest request, SessionUser user, int interval) {
		String key = CommonContains.ETMS + "B:" + request.getSession().getId();
		redisTemplate.opsForValue().set(key, (user));
		redisTemplate.expire(key, interval, TimeUnit.MILLISECONDS);
	}

	/**
	 * 从redisCache中获取用户信息
	 * 
	 * @param request
	 * @return SysUser
	 */
	public static SessionUser getUser(HttpServletRequest request) {
		String key = CommonContains.ETMS + "B:" + request.getSession().getId();
		SessionUser sessionUser = (SessionUser) redisTemplate.opsForValue().get(key);
		return sessionUser;
	}

	/**
	 * 从redisCache中获取租户ID
	 * 
	 * @param request
	 * @return 租户ID
	 */
	public static Integer getTenantId(HttpServletRequest request) {
		SessionUser user = getUser(request);
		if (user != null) {
			return user.getTenantId();
		}
		return null;
	}

	/**
	 * 设置验证码 到redisCache
	 * 
	 * @param request
	 * @param user
	 */
	public static void setValidateCode(HttpServletRequest request, String validateCode, int interval) {
		setAttr(CommonContains.ETMS + CommonContains.SESSION_VALIDATECODE + request.getSession().getId(), interval, validateCode);
	}

	/**
	 * 从redisCache中获取验证码
	 * 
	 * @param request
	 * @return SysUser
	 */
	public static String getValidateCode(HttpServletRequest request) {
		return (String) getAttr(CommonContains.ETMS + CommonContains.SESSION_VALIDATECODE + request.getSession().getId());
	}

	/**
	 * 从redisCache中获删除验证码
	 * 
	 * @param request
	 * @return SysUser
	 */
	public static void removeValidateCode(HttpServletRequest request) {
		removeAttr(CommonContains.SESSION_VALIDATECODE + request.getSession().getId());
	}

}