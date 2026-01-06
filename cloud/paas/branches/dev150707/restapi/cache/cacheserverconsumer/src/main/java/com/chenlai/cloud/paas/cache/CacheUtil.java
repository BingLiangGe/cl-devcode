/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.cache;

import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Spring加载配置文件
 * 
 * @author Bill Xu
 */
public class CacheUtil {

	public static ICacheServer cacheServer;

	public static ClassPathXmlApplicationContext context = null;
	static {
		String configLocation = "classpath:consumer.xml";
		context = new ClassPathXmlApplicationContext((new String[] { configLocation }));
		cacheServer = (ICacheServer) context.getBean("cacheService");
	}

	public void setStringByKey(String key, String value, int expireTime) {
		cacheServer.putValueByKey(key, value, expireTime);
	}

	public static void destroy() {
		context.close();
	}
}
