/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cl_util_hub;


import com.amap.api.location.LocationManagerProxy;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.location.LocationClientOption.LocationMode;
import com.chenlai.app.common.util.LogUtil;
import com.chenlai.cl_util_hub.map.MapUtil;
import com.chenlai.cl_util_hub.map.UHBDLocationListener;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/**
 *  TODO
 * 
 * @author Hunter Xie	
 */
public class WakeUpCpuService extends Service {

    public static final String ACTION = "com.chenlai.app.intent.action.WAKE_UP";
    
    /** 百度定位 */
    public static LocationClient mLocationClient;

    public static LocationManagerProxy mLocationManagerProxy;
    
	@Override
	public IBinder onBind(Intent intent) {
		return null;
	}

	@Override
	public int onStartCommand(Intent intent, int flags, int startId) {
//		mLocationClient = new LocationClient(getApplicationContext());
//		mLocationManagerProxy = LocationManagerProxy.getInstance(this);
		LogUtil.e("test");
		if (MapUtil.getMapUtil().isBaiduRuning()) {
			LogUtil.e("running");
		} else {
			LogUtil.e("start");
			MapUtil mapUtil = MapUtil.getBaiduLocationInstance(getApplicationContext());
			mapUtil.setBDLocationListener(new UHBDLocationListener(getApplicationContext()));
	        // 百度地图定位的配置
	        LocationClientOption option = new LocationClientOption();
	        option.setLocationMode(LocationMode.Hight_Accuracy);   //可选，默认高精度，设置定位模式，高精度，低功耗，仅设备
//	        option.setCoorType("bd09ll");				           //可选，默认gcj02，设置返回的定位结果坐标系，
	        option.setCoorType(mapUtil.getCoor());				           //可选，默认gcj02，设置返回的定位结果坐标系，
	        option.setScanSpan(1800 * 1000);                       //可选，默认0，即仅定位一次，设置发起定位请求的间隔需要大于等于1000ms才是有效的
	        option.setIsNeedAddress(true);                         //可选，设置是否需要地址信息，默认不需要
	        option.setOpenGps(true);                               //可选，默认false,设置是否使用gps
	        option.setLocationNotify(true);                        //可选，默认false，设置是否当gps有效时按照1S1次频率输出GPS结果
	        option.setIgnoreKillProcess(true);                     //可选，默认true，定位SDK内部是一个SERVICE，并放到了独立进程，设置是否在stop的时候杀死这个进程，默认不杀死
	        option.setEnableSimulateGps(false);                    //可选，默认false，设置是否需要过滤gps仿真结果，默认需要
	        option.setIsNeedLocationDescribe(true);                //可选，默认false，设置是否需要位置语义化结果，可以在BDLocation.getLocationDescribe里得到，结果类似于“在北京天安门附近”
	        option.setIsNeedLocationPoiList(true);	               //可选，默认false，设置是否需要POI结果，可以在BDLocation.getPoiList里得到
	        mapUtil.setBaiduLocationClientOption(option);
	        mapUtil.startBaiduLocation();
		}
//		MapUtil mapUtil = MapUtil.getAMapLocationInstance(getApplicationContext());
//		mapUtil.setAMapType(MapUtil.AMapModle.AMapNetwork);
//		mapUtil.setAMapLocationListener(new UHAMapLocationListener());
//		mapUtil.startAMapLocation(30 * 60 * 1000);
		return super.onStartCommand(intent, flags, startId);
	}
}

