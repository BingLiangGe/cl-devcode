/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.cachemanager.cacheimpl.util;

import redis.clients.jedis.Jedis;

/**
 * Jedis 杩炴帴姹犲疄鐜�
 * 
 * @auther Bill Xu
 */
public class JedisUtil {

	/**
	 * 
	 * 鐢熸垚涓�釜Jedis瀹炰緥
	 *
	 * @param host 涓绘満IP
	 * @param port 绔彛鍙�
	 * @return
	 */
	public static Jedis createJedis(String host, int port) {
		Jedis jedis = new Jedis(host, port);

		return jedis;
	}

	/**
	 * 
	 * 鐢熸垚涓�釜Jedis瀹炰緥
	 *
	 * @param host 涓绘満IP
	 * @param port 绔彛鍙�
	 * @param passwrod 瀵嗙爜
	 * @return
	 */
	public static Jedis createJedis(String host, int port, String passwrod) {
		Jedis jedis = new Jedis(host, port);

		if (!(passwrod == null || "".equals(passwrod))) {
			jedis.auth(passwrod);
		}
		return jedis;
	}
}
