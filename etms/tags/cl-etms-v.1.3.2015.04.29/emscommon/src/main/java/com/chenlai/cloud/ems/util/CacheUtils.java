/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.chenlai.cloud.ems.basicdata.SessionUser;
import com.chenlai.cloud.paas.service.dubbserviceconsume.DubboServerUtil;
import com.chenlai.cloud.paas.service.dubbserviceconsume.SerializeUtil;

/**
 * 
 * Cookie 工具类
 *
 */
@Component
public final class CacheUtils {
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
		DubboServerUtil.cacheServer.putValueByKey(key, value, interval);
	}

	/**
	 * 获取redisCache的值
	 * 
	 * @param request
	 * @param key
	 * @param value
	 */
	public static Object getAttr(String key) {
		return DubboServerUtil.cacheServer.getValueByKey(key);
	}

	/**
	 * 删除Session值
	 * 
	 * @param request
	 * @param key
	 */
	public static void removeAttr(String key) {
		DubboServerUtil.cacheServer.removeByKey(key);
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
		DubboServerUtil.cacheServer
				.putObjectByKey(CommonContains.ETMS + "B:" + request.getSession().getId(), SerializeUtil.serialize(user), interval);
	}

	/**
	 * 从redisCache中获取用户信息
	 * 
	 * @param request
	 * @return SysUser
	 */
	public static SessionUser getUser(HttpServletRequest request) {
		SessionUser sessionUser = (SessionUser) SerializeUtil.unserialize(DubboServerUtil.cacheServer.getBytesByKey(CommonContains.ETMS + "B:"
				+ request.getSession().getId()));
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