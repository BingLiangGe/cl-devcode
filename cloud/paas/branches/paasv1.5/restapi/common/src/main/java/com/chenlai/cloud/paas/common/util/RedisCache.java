/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;

import redis.clients.jedis.Jedis;

/**
 * redis缓存操作类
 *
 * @author jerry.chen
 */
public class RedisCache {

	private static Jedis jedis;

	// @@check 严重：不能写死产品代码 - Tony
	public static final String REDIS_BASE_KEY = "TMS";

	static {
		jedis = new Jedis("192.168.1.248", 6379);
	}

	public static void hmset(String key, Map<byte[], byte[]> value) {
		jedis.hmset(key.getBytes(), value);
	}

	public static List<byte[]> hmget(String key) {
		return jedis.hmget(key.getBytes());
	}

	public static void setCacheValue(String boCode, Object value) {
		if (StringUtils.isNotBlank(boCode) && value != null) {
			jedis.set(getKey(boCode).getBytes(), serialize(value));
		}
	}

	public static Object getCacheValue(String boCode) {
		if (StringUtils.isNotBlank(boCode)) {
			byte[] value = jedis.get(getKey(boCode).getBytes());
			if (value != null) {
				return unserialize(value);
			}
		}
		return null;
	}

	public static void delCache(String boCode) {
		if (StringUtils.isNotBlank(boCode)) {
			jedis.del(getKey(boCode).getBytes());
		}
	}

	/**
	 * 根据表达式查找Redis key
	 *
	 * @param exp - 表达式
	 *
	 * @return List<String>
	 */
	public static List<String> getKeys(String exp) {
		List<String> reKeys = new ArrayList<String>();
		Set<byte[]> keys = jedis.keys(exp.getBytes());
		Iterator<byte[]> it = keys.iterator();
		while (it.hasNext()) {
			reKeys.add(it.next().toString());
		}
		return reKeys;
	}

	private static String getKey(String boCode) {
		String key = REDIS_BASE_KEY + boCode;
		System.out.println("Redis key: " + key);
		return key;
	}

	public static byte[] serialize(Object object) {
		ObjectOutputStream oos = null;
		ByteArrayOutputStream baos = null;
		try {
			// 序列化
			baos = new ByteArrayOutputStream();
			oos = new ObjectOutputStream(baos);
			oos.writeObject(object);
			byte[] bytes = baos.toByteArray();
			return bytes;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static Object unserialize(byte[] bytes) {
		ByteArrayInputStream bais = null;
		try {
			// 反序列化
			bais = new ByteArrayInputStream(bytes);
			ObjectInputStream ois = new ObjectInputStream(bais);
			return ois.readObject();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	// @Autowired
	// private RedisTemplate<String, Object> redisTemplate;
	// List<Stock> list = (List<Stock>) SerializeUtil.unserialize(CacheUtil.cacheServer.getBytesByKey("st_stock"));
	// if (list == null) {
	// list = stockDao.findStock(stock);
	// CacheUtil.cacheServer.putObjectByKey("st_stock", SerializeUtil.serialize(list), 0);
	// }
}
