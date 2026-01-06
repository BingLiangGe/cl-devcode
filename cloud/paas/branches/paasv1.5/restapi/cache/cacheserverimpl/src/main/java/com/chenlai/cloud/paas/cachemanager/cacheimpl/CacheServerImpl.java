/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.cachemanager.cacheimpl;

import redis.clients.jedis.Jedis;

import com.chenlai.cloud.paas.cachemanager.cache.ICacheServer;
import com.chenlai.cloud.paas.cachemanager.cacheimpl.util.JedisPoolUtils;
import com.chenlai.cloud.paas.cachemanager.cacheimpl.util.PropertiesUtils;

/**
 * 
 * 全局缓存接口实现类，用于存储对象到Redis或者从Redis读取数据
 * 
 * @author Bill XU
 */
public class CacheServerImpl implements ICacheServer {
	
	public void setExpireTime(String key, int expireTime) {
		Jedis jedis = JedisPoolUtils.getJedis();
		if (expireTime > 0) {
			jedis.expire(key, expireTime);
		}
		JedisPoolUtils.returnRes(jedis);
		
	}

	

	/**
	 * 初始化 CacheServerImpl Constructor.
	 *
	 */
	public CacheServerImpl() {
		super();
		PropertiesUtils.loadConfig();
	}

	/**
	 * 存字符串
	 */
	@Override
	public void putValueByKey(String key, String value, int seconds) {
		Jedis jedis = JedisPoolUtils.getJedis();
		jedis.set(key, value);
		if (seconds > 0) {
			jedis.expire(key, seconds);
		}
		JedisPoolUtils.returnRes(jedis);
	}

	/**
	 * 获取字符串
	 */
	@Override
	public String getValueByKey(String key) {
		Jedis jedis = JedisPoolUtils.getJedis();
		String result = jedis.get(key);
		JedisPoolUtils.returnRes(jedis);
		return result;
	}

	/**
	 * 获取对象
	 */
	@Override
	public byte[] getBytesByKey(String key) {
		Jedis jedis = JedisPoolUtils.getJedis();
		byte[] result = jedis.get(key.getBytes());
		JedisPoolUtils.returnRes(jedis);
		return result;
	}

	/**
	 * 存对象
	 */
	@Override
	public void putObjectByKey(String key, byte[] bytes, int seconds) {
		Jedis jedis = JedisPoolUtils.getJedis();
		jedis.set(key.getBytes(), bytes);
		if (seconds > 0) {
			jedis.expire(key.getBytes(), seconds);
		}
		JedisPoolUtils.returnRes(jedis);
	}

	/**
	 * 删除对象
	 */
	@Override
	public void removeByKey(String key) {
		Jedis jedis = JedisPoolUtils.getJedis();
		jedis.expire(key, 0);
		JedisPoolUtils.returnRes(jedis);
	}

	/**
	 * 存对象
	 */
	@Override
	public void putObjectByKey(String key, String subKey, byte[] bytes, int seconds) {
		Jedis jedis = JedisPoolUtils.getJedis();
		jedis.dbSize();
		byte[] realKey = (key + ":" + subKey).getBytes();
		jedis.set(realKey, bytes);
		if (seconds > 0) {
			jedis.expire(realKey, seconds);
		}
		JedisPoolUtils.returnRes(jedis);
	}

	/*
	 * 释放资源
	 * @see com.chenlai.cloud.paas.cache.ICacheServer#destroy()
	 */
	@Override
	public void destroy() {
		JedisPoolUtils.destroy();

	}

	
}
