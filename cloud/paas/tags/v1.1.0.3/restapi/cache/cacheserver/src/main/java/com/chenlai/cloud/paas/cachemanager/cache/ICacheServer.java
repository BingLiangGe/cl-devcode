/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.cachemanager.cache;

/**
 * 全局缓存接口，用于存储对象到缓存或者从缓存读取对象
 * 
 * @auther Bill XU
 */
public interface ICacheServer {

	/**
	 * 设置某个键值的存活时间
	 * @param key
	 * @param expireTime
	 */
	public void setExpireTime(String key, int expireTime);
	/**
	 * 
	 * 存放键值对，值只能是String
	 *
	 * @param key
	 * @param value
	 * @param expireTime 过期时间，以秒为单位
	 */
	public void putValueByKey(String key, String value, int seconds);

	/**
	 * 
	 * 通过键来得到值.
	 *
	 * @param key
	 * @return
	 */
	public String getValueByKey(String key);

	/**
	 * 
	 * 通过键存储对象，对象可以是List，Map等序列化后.
	 *
	 * @param key
	 * @param ojb
	 * @param seconds 对象在缓存中的存放时间，以秒为单位，0代表永远不过期
	 */
	public void putObjectByKey(final String key, final byte[] bytes, final int seconds);

	/**
	 * 
	 * 通过键和子健来存储对象，对象可以是List，Map等序列化后.
	 *
	 * @param key
	 * @param ojb
	 * @param seconds 对象在缓存中的存放时间，以秒为单位，0代表永远不过期
	 */
	public void putObjectByKey(final String key, final String subKey, final byte[] bytes, final int seconds);

	/**
	 * 通过键获得对象，调用该方法后需要cast成自己需要的对象类型
	 *
	 * @param key
	 * @return
	 */
	public byte[] getBytesByKey(String key);

	/**
	 * 
	 * 通过键值删除相应的对象.
	 *
	 * @param key
	 */
	public void removeByKey(String key);

	/**
	 * 释放资源
	 *
	 */
	public void destroy();
}
