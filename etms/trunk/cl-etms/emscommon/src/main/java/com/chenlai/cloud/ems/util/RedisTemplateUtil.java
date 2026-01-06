/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util;

import java.util.concurrent.TimeUnit;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import com.chenlai.cloud.ems.basicdata.SessionUser;
import com.chenlai.cloud.paas.service.dubbserviceconsume.DubboServerUtil;
import com.chenlai.cloud.paas.service.dubbserviceconsume.SerializeUtil;

/**
 * redis操作工具类
 * 
 * @author gavinzhou
 */
@Component("redisTemplateUtil")
public class RedisTemplateUtil {
	@Autowired
	private RedisTemplate<String, Object> redisTemplate;

	/**
	 * 
	 * 往redis中写入数据
	 *
	 * @param key key值
	 * @param value 内容
	 * @param interval 保存周期
	 */
	public void setValue(String key, String value, int interval) {
		redisTemplate.delete(key);
		redisTemplate.opsForValue().set(key, value);
		redisTemplate.expire(key, interval, TimeUnit.HOURS);
	}

	/**
	 * 
	 * 从redis中获取数据
	 *
	 * @param key
	 * @return
	 */
	public Object getValueByKey(String key) {
		return redisTemplate.opsForValue().get(key);
	}

	/**
	 * 
	 * 从redis中移除数据
	 *
	 * @param key
	 */
	public void removeValueByKey(String key) {
		redisTemplate.delete(key);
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
}
