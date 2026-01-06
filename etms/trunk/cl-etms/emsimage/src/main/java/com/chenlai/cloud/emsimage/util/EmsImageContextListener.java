/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.emsimage.util;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

/**
 * 由于文件加载比较慢，所以在容器启动的时候加载配置文件
 * 
 * @author Bill Xu
 */
@WebListener
public class EmsImageContextListener implements ServletContextListener {

	// 主动加载配置文件
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		PropertiesUtils.loadConfig();

	}

	@Override
	public void contextDestroyed(ServletContextEvent sce) {

	}

}
