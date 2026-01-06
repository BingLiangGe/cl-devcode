/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.redis;

import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

/**
 * 读取Redis缓存帮助类
 * 
 * @auther Bill Xu
 */
@Service
public class RedisCacheBase {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private RedisTemplate<String, String> template;

	public RedisCacheBase() {
	}

	/**
	 * 读取缓存
	 * 
	 * @param key
	 * @return 要读取的对象
	 */
	public Object readCache(final String key, int hashValue) {
		if (log.isInfoEnabled()) {
			log.info("read data by key:" + key);
		}

		return template.opsForHash().get(key, String.valueOf(hashValue));
	}

	/**
	 * 
	 * 保存对象到Redis.
	 *
	 * @param key 键值
	 * @param value 要保存的对象
	 * @return
	 */
	public void saveCache(final String key, final int interval, final Object value) {
		if (log.isInfoEnabled()) {
			log.info("put data by key:" + key);
		}
		template.opsForHash().put(key, String.valueOf(key.hashCode()), value);
		template.expire(key, interval, TimeUnit.MINUTES);
	}

	public void removeAttribute(String key) {
		if (log.isInfoEnabled()) {
			log.info("put data by key:" + key);
		}
		template.opsForHash().delete(key, String.valueOf(key.hashCode()));
	}
}
