/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.app.webview;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/**
 * 广播接收
 * 
 * @author Eson Guo	
 */
public class AppReceiver extends BroadcastReceiver {

	@Override
	public void onReceive(Context context, Intent intent) {
		String action = intent.getAction();
		System.err.println("##### action " + action);
		if (action.equals(Intent.ACTION_BOOT_COMPLETED)) {
			System.err.println("##### action 开机完成 ");
			// 开机完成
			Intent service = new Intent(context, AppService.class);
			context.startService(service);
		}
	}

}

