/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cl_util_hub;

import com.baidu.mapapi.SDKInitializer;
import com.chenlai.app.CommonApplication;

import android.app.Application;

/**
 *  TODO
 * 
 * @author Hunter Xie	
 */
public class CLUtilHubApplication extends CommonApplication {
	
	public static int INTERVAL;

	static {
		AUTHORITY = "com.chenlai.cl_util_hub.provider";
		INTERVAL = 10;
	}
	
	@Override
	public void onCreate() {
		super.onCreate();
		// 在使用 SDK 各组间之前初始化 context 信息，传入 ApplicationContext
		SDKInitializer.initialize(this);
	}
}

