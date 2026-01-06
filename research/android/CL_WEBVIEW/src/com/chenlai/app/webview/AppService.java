/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.app.webview;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/**
 * ¿ª»úÆô¶¯Service
 * 
 * @author Eson Guo	
 */
public class AppService extends Service {

	@Override
	public IBinder onBind(Intent intent) {
		return null;
	}

	@Override
	public int onStartCommand(Intent intent, int flags, int startId) {
		super.onStartCommand(intent, flags, startId);
		System.err.println("#### AppService Started !! Action :[" + startId + "]" + intent.getAction());
		return Service.START_STICKY;
	}

}

