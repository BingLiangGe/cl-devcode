/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.data;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import redis.clients.jedis.JedisSentinelPool;

/**
 * 订阅Redis内部的事件或者通知
 * 
 * @author Terry.Zhong
 *
 */
public class OnLineUsersBean implements InitializingBean {

	@Autowired
	private JedisSentinelPool jedisSentinelPool;

	@Override
	public void afterPropertiesSet() throws Exception {
		new Thread(new Runnable() {
			@Override
			public void run() {
				OnLineUsersSubscribe subscribe = new OnLineUsersSubscribe();
				jedisSentinelPool.getResource().psubscribe(subscribe, new String[] { "*" });
			}
		}).start();
	}
}
