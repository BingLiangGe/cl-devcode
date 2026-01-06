/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.jobschedule;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Service;

import com.taobao.pamirs.schedule.ConsoleManager;
import com.taobao.pamirs.schedule.strategy.TBScheduleManagerFactory;
import com.taobao.pamirs.schedule.zk.ZKManager;

/**
 * 配置zookeeper基础信息
 * 
 * @author gavinzhou
 */
@Service("startExecuteListener")
public class StartExecuteListener implements ApplicationListener<ContextRefreshedEvent> {
	@Value("#{properties['zk.address']}")
	private String zkConnectString;

	@Value("#{properties['zk.rootPath']}")
	private String rootPath;

	@Value("#{properties['zk.username']}")
	private String userName;

	@Value("#{properties['zk.password']}")
	private String password;

	@Value("#{properties['zk.sessionTimeout']}")
	private String zkSessionTimeout;

	@Override
	public void onApplicationEvent(ContextRefreshedEvent event) {
		// 当spring容器初始化完成后就会执行该方法
		if (event.getApplicationContext().getParent() == null) {
			// 只在root application context初始化完成后调用
			ApplicationContext springContext = event.getApplicationContext();
			// 初始化调度工厂
			TBScheduleManagerFactory scheduleManagerFactory = new TBScheduleManagerFactory();
			Properties p = new Properties();
			p.put(ZKManager.keys.zkConnectString.toString(), zkConnectString);
			p.put(ZKManager.keys.rootPath.toString(), rootPath);
			p.put(ZKManager.keys.zkSessionTimeout.toString(), zkSessionTimeout);
			p.put(ZKManager.keys.userName.toString(), userName);
			p.put(ZKManager.keys.password.toString(), password);
			p.put("isCheckParentPath", "true");
			@SuppressWarnings({ "unchecked", "rawtypes" })
			Map<String, String> map = new HashMap<String, String>((Map) p);
			scheduleManagerFactory.setZkConfig(map);
			scheduleManagerFactory.setApplicationContext(springContext);
			try {
				// zookeeper基础信息配置
				scheduleManagerFactory.init(p);
				ConsoleManager.setScheduleManagerFactory(scheduleManagerFactory);
				System.out.println("zookeeper基础信息配置成功！");
			} catch (Exception e) {
				System.out.println("zookeeper基础信息配置失败！");
			}
		}
	}
}
