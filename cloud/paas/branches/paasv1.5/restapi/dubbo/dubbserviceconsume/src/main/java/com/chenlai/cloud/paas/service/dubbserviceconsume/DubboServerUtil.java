/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.service.dubbserviceconsume;


import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.chenlai.cloud.paas.cachemanager.cache.ICacheServer;
import com.chenlai.cloud.paas.filemanager.fileupload.IFileUpload;

/**
 * Spring加载配置文件
 * 
 * @author Bill Xu
 */
public class DubboServerUtil {

	public static ICacheServer cacheServer;

	public static IFileUpload fileUpload;

	public static ClassPathXmlApplicationContext context = null;
	static {
		String configLocation = "classpath:consumer.xml";
		context = new ClassPathXmlApplicationContext((new String[] { configLocation }));
		cacheServer = (ICacheServer) context.getBean("cacheservice");
		fileUpload = (IFileUpload) context.getBean("fileuploadservice");
	}

	public static void destroy() {
		context.close();
	}
}
