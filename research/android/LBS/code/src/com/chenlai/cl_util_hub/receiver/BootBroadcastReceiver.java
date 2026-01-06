/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cl_util_hub.receiver;

import com.chenlai.cl_util_hub.CLUtilHubApplication;
import com.chenlai.cl_util_hub.WakeUpCpuService;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/**
 *  TODO
 * 
 * @author Hunter Xie	
 */
public class BootBroadcastReceiver extends BroadcastReceiver {

    static final String action_boot="android.intent.action.BOOT_COMPLETED"; 
 
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals(action_boot)){ 

            try {
                Intent intentService = new Intent(context, WakeUpCpuService.class);
                intentService.setAction(WakeUpCpuService.ACTION);
                intentService.putExtra("TIME", "" + CLUtilHubApplication.INTERVAL);
                Log.e("-------开始触发自动上传-------", "-----以当前最大时间---" + CLUtilHubApplication.INTERVAL);
                PendingIntent pi = PendingIntent.getService(context, 0, intent, 0);
                //获取闹钟的实例 
                AlarmManager mAlarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
                long time = System.currentTimeMillis();
                //设置周期闹钟
//                mAlarmManager.setRepeating(AlarmManager.RTC_WAKEUP, time + (interval * 60 * 1000), (interval * 60 * 1000), pi);
                mAlarmManager.setRepeating(AlarmManager.RTC_WAKEUP, time + (30 * 1000), (10 * 60 * 1000), pi);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
 
    }

}

