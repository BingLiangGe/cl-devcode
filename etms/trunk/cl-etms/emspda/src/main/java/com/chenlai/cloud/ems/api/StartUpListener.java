/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.api;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import com.chenlai.cloud.ems.syndownload.service.IRemotoDownDataService;

/**
 * spring容器启动的监听类
 * 
 * @author gavinzhou
 */
@Component("startUpListener")
public class StartUpListener implements ApplicationListener<ContextRefreshedEvent> {

	@Override
	public void onApplicationEvent(ContextRefreshedEvent event) {
		// 当spring容器初始化完成后就会执行该方法
		if (event.getApplicationContext().getParent() == null) {
			// 只在root application context初始化完成后调用
			ApplicationContext springContext = event.getApplicationContext();
			IRemotoDownDataService remotoDownDataService = (IRemotoDownDataService) springContext.getBean("remotoDownDataService");
			remotoDownDataService.synDataTask();
		}
	}

}
