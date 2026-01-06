/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.cachemanager.cacheimpl.util;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

/**
 * Jedis 杩炴帴姹�
 * 
 * @auther Bill Xu
 */
public class JedisPoolUtils {
	private static JedisPool pool;

	/**
	 * 鐢熸垚Jedis杩炴帴姹�
	 * 
	 */
	private static void createJedisPool() {

		JedisPoolConfig config = new JedisPoolConfig();

		config.setMaxTotal(Integer.parseInt(PropertiesUtils.getStringValue("redis.maxConnection")));
		config.setMaxIdle(Integer.parseInt(PropertiesUtils.getStringValue("redis.maxIdle")));
		pool = new JedisPool(config, PropertiesUtils.getStringValue("redis.host"), Integer.valueOf(PropertiesUtils.getStringValue("redis.port")),
				Integer.valueOf(PropertiesUtils.getStringValue("redis.pool.maxWait")));

	}

	/**
	 * 杩炴帴姹犲垵濮嬪寲
	 */
	private static synchronized void poolInit() {
		if (pool == null)
			createJedisPool();
	}

	/**
	 * 鑾峰緱涓�釜杩炴帴
	 * 
	 * @return
	 */
	public static Jedis getJedis() {
		if (pool == null) {
			poolInit();
		}
		return pool.getResource();
	}

	/**
	 * 鍥炴敹杩炴帴
	 * 
	 * @param jedis
	 */
	public static void returnRes(Jedis jedis) {
		pool.returnResource(jedis);
	}

	public static void destroy() {
		pool.destroy();
	}
}
