/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cl_util_hub.map;

import android.content.Context;

import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.LocationManagerProxy;
import com.amap.api.location.LocationProviderProxy;
import com.baidu.location.BDLocationListener;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.location.LocationClientOption.LocationMode;

/**
 *  地图工具类
 * 
 * @author Hunter Xie	
 */
public class MapUtil {
	
	private static MapUtil mMapUtil;
    
    /** 百度定位 */
    private LocationClient mLocationClient;

    /** 百度定位工作方式  LocationMode.Hight_Accuracy -- 高精度模式 ; Device_Sensors -- 仅设备(Gps)模式 ; Battery_Saving -- 低功耗模式  */
    private LocationMode mLocationMode;
    
    private BDLocationListener mBDLocationListener;
    
    /** 百度经纬度绘制标准  gcj02 -- 国家测绘局标准 ;  bd09ll -- 百度经纬度标准 ; bd09 -- 百度墨卡托标准 */
    private String mCoor = "bd09ll";
    
    /** 高德定位 */
    private LocationManagerProxy mLocationManagerProxy;
    
    private AMapLocationListener mAMapLocationListener;
    
    private String mAMapType = LocationProviderProxy.AMapNetwork;
    
    private MapUtil() {
    	
    }
    
    public static MapUtil getMapUtil() {
    	if (mMapUtil == null) {
    		mMapUtil = new MapUtil();
    	}
    	return mMapUtil;
    }
    
    /**
     * 实例化百度定位(不带具体配置参数, 需要自己设置)
     * @param context
     * @return
     */
    public static MapUtil getBaiduLocationInstance(Context context) {
    	if (mMapUtil == null) {
    		mMapUtil = new MapUtil();
    	}
    	if (mMapUtil.mLocationClient == null) {
    		mMapUtil.mLocationClient = new LocationClient(context);
    	} else {
    		clearBaiduLocation();
    	}
    	return mMapUtil;
    }
    
    /**
     * 实例化百度定位(带具体配置参数)
     * 实例化前先去除之前的回调函数并销毁之前使用的实例
     * @param context
     * @param locationMode 定位模式
     * @param coor 坐标系
     * @param span 时长
     * @param bDLocationListener 回调函数
     * @return
     */
    public static MapUtil getBaiduLocationInstance(Context context,LocationMode locationMode,
    						String coor,int span, BDLocationListener bDLocationListener) {
    	if (mMapUtil == null) {
    		mMapUtil = new MapUtil();
    	}
    	if (mMapUtil.mLocationClient == null) {
    		mMapUtil.mLocationClient = new LocationClient(context);
    	} else {
    		clearBaiduLocation();
    	}
        // 设定高精度模式
    	mMapUtil.mLocationMode = locationMode;
        // 设定百度经纬度绘制标准
    	mMapUtil.mCoor = coor;
        // 百度地图定位的配置
        LocationClientOption option = new LocationClientOption();
        option.setLocationMode(mMapUtil.mLocationMode);   //可选，默认高精度，设置定位模式，高精度，低功耗，仅设备
        option.setCoorType(mMapUtil.mCoor);				 //可选，默认gcj02，设置返回的定位结果坐标系，
        option.setScanSpan(span);                //可选，默认0，即仅定位一次，设置发起定位请求的间隔需要大于等于1000ms才是有效的
        option.setIsNeedAddress(true);           //可选，设置是否需要地址信息，默认不需要
        option.setOpenGps(true);                 //可选，默认false,设置是否使用gps
        option.setLocationNotify(true);          //可选，默认false，设置是否当gps有效时按照1S1次频率输出GPS结果
        option.setIgnoreKillProcess(true);       //可选，默认true，定位SDK内部是一个SERVICE，并放到了独立进程，设置是否在stop的时候杀死这个进程，默认不杀死
        option.setEnableSimulateGps(false);      //可选，默认false，设置是否需要过滤gps仿真结果，默认需要
        option.setIsNeedLocationDescribe(true);  //可选，默认false，设置是否需要位置语义化结果，可以在BDLocation.getLocationDescribe里得到，结果类似于“在北京天安门附近”
        option.setIsNeedLocationPoiList(true);	 //可选，默认false，设置是否需要POI结果，可以在BDLocation.getPoiList里得到
        mMapUtil.mLocationClient.setLocOption(option);
        mMapUtil.mLocationClient.registerLocationListener(bDLocationListener);
        mMapUtil.mBDLocationListener = bDLocationListener;
    	return mMapUtil;
    }
    
    /**
     * 设置百度定位参数
     * @param option
     */
    public void setBaiduLocationClientOption(LocationClientOption option) {
    	mMapUtil.mLocationClient.setLocOption(option);
    }

	public LocationMode getLocationMode() {
		return mLocationMode;
	}

	/**
	 * 设置百度定位模式
	 * @param locationMode 
	 */
	public void setLocationMode(LocationMode locationMode) {
		mMapUtil.mLocationMode = locationMode;
	}

	/**
	 * 设置百度定位模式(自定义枚举类型)
	 * @param mCoor
	 */
	public void setLocationMode(BaiduModle locationMode) {
		switch (locationMode) {
		case Hight_Accuracy:
			mMapUtil.mLocationMode = LocationMode.Hight_Accuracy;
			break;
		case Device_Sensors:
			mMapUtil.mLocationMode = LocationMode.Device_Sensors;
			break;
		case Battery_Saving:
			mMapUtil.mLocationMode = LocationMode.Battery_Saving;
			break;
		default:
			break;
		}
	}

	public String getCoor() {
		return mMapUtil.mCoor;
	}

	/**
	 * 设置百度坐标系(字符串类型)
	 * @param mCoor 百度坐标系
	 */
	public void setCoor(String mCoor) {
		mMapUtil.mCoor = mCoor;
	}

	/**
	 * 设置百度坐标系(字符串类型)
	 * @param baiduCoorType 百度坐标系枚举类
	 */
	public void setCoor(BaiduCoorType baiduCoorType) {
		switch (baiduCoorType) {
		case gcj02:
			mMapUtil.mCoor = "gcj02";
			break;
		case bd09:
			mMapUtil.mCoor = "bd09";
			break;
		case bd09ll:
			mMapUtil.mCoor = "bd09ll";
			break;
		default:
			break;
		}
	}
	
	public BDLocationListener getBDLocationListener() {
		return mMapUtil.mBDLocationListener;
	}

	/**
	 * 设置百度定位回调函数
	 * @param BDLocationListener
	 */
	public void setBDLocationListener(BDLocationListener BDLocationListener) {
		clearBaiduLocation();
		mMapUtil.mBDLocationListener = BDLocationListener;
		mMapUtil.mLocationClient.registerLocationListener(mMapUtil.mBDLocationListener);
	}

	/**
	 * 初始化百度定位
	 * 清除百度定位成功后的回调函数, 并停止定位
	 */
	private static void clearBaiduLocation() {
		if (mMapUtil.mBDLocationListener != null) {
			mMapUtil.mLocationClient.unRegisterLocationListener(mMapUtil.mBDLocationListener);
		}
		if (mMapUtil.mLocationClient != null) {
			mMapUtil.mLocationClient.stop();
		}
	}
	
	/**
	 * 停止百度定位
	 */
	public void stopBaiduLocation() {
		if (mMapUtil.mLocationClient != null) {
			mMapUtil.mLocationClient.stop();
		}
	}
    
	/**
	 * 启动百度定位
	 */
	public void startBaiduLocation() {
		if (mMapUtil.mLocationClient != null) {
			mMapUtil.mLocationClient.start();
		}
    }
	
	/**
	 * 百度定位是否启动
	 * @return
	 */
	public boolean isBaiduRuning() {
		if (mMapUtil.mLocationClient == null) {
			return false;
		}
		if (mMapUtil.mLocationClient.isStarted()) {
			return true;
		}
		return false;
	}
    
	/*						********高德定位部分*******												 */
	
	/**
	 * 实例化高德定位(不带其他具体配置参数,需自己另外设置),
	 * 实例化前先去除之前的回调函数并销毁之前使用的实例
	 * @param context
	 * @return 返回定位工具类
	 */
    public static MapUtil getAMapLocationInstance(Context context) {
    	if (mMapUtil == null) {
    		mMapUtil = new MapUtil();
    	}
    	mMapUtil.clearAMapLocation();
		mMapUtil.mLocationManagerProxy = LocationManagerProxy.getInstance(context);
    	return mMapUtil;
    }
    
    /**
     * 实例化高德定位(带其他具体配置参数, 默认使用高德的混合定位),
	 * 实例化前先去除之前的回调函数并销毁之前使用的实例
     * @param context
     * @param aMapLocationListener 回调函数
     * @return 返回定位工具类
     */
    public static MapUtil getAMapLocationInstance(Context context, AMapLocationListener aMapLocationListener) {
    	if (mMapUtil == null) {
    		mMapUtil = new MapUtil();
    	}
    	mMapUtil.clearAMapLocation();
		mMapUtil.mLocationManagerProxy = LocationManagerProxy.getInstance(context);
		mMapUtil.mAMapLocationListener = aMapLocationListener;
		mMapUtil.mAMapType = LocationProviderProxy.AMapNetwork;
    	return mMapUtil;
    }

    /**
     * 设置高德定位成功后的定位回调函数
     * @param aMapLocationListener 回调函数
     */
	public void setAMapLocationListener(AMapLocationListener aMapLocationListener) {
		mMapUtil.mAMapLocationListener = aMapLocationListener;
	}
	
	/**
	 * 设置高德定位的模式
	 * @param aMapType 高德定位模式, 直接使用LocationManagerProxy或者LocationProviderProxy的值
	 */
	public void setAMapType(String aMapType) {
		mMapUtil.mAMapType = aMapType;
	}
	
	/**
	 * 设置高德定位的模式
	 * @param aMapModle 自定的高德定位枚举类
	 */
	public void setAMapType(AMapModle aMapModle) {
		switch (aMapModle) {
		case AMapNetwork:
			mMapUtil.mAMapType = LocationProviderProxy.AMapNetwork;
			break;
		case NETWORK_PROVIDER:
			mMapUtil.mAMapType = mLocationManagerProxy.NETWORK_PROVIDER;
			break;
		case GPS_PROVIDER:
			mMapUtil.mAMapType = mLocationManagerProxy.GPS_PROVIDER;
			break;
		default:
			break;
		}
	}

	/**
	 * 清除高德定位的回调函数并销毁定位实例
	 */
	private void clearAMapLocation() {
		if (mMapUtil.mLocationManagerProxy != null) {
			//移除定位请求
			mMapUtil.mLocationManagerProxy.removeUpdates(mMapUtil.mAMapLocationListener);
			// 销毁定位
			mMapUtil.mLocationManagerProxy.destroy();
		}
	}


	/**
	 * 停止定位
	 * 实质是清除高德定位的回调函数并销毁定位实例
	 */
	public void stopAMapLocation() {
		if (mMapUtil.mLocationManagerProxy != null) {
			//移除定位请求
			mMapUtil.mLocationManagerProxy.removeUpdates(mMapUtil.mAMapLocationListener);
			// 销毁定位
			mMapUtil.mLocationManagerProxy.destroy();
		}
	}
    
	/**
	 * 启动定位功能
	 * @param span 定位的间隔时间, 单位毫秒
	 * @param dist 定位的间隔, 单位米
	 */
	public void startAMapLocation(long span, float dist) {
		if (mMapUtil.mLocationManagerProxy != null) {
			mMapUtil.mLocationManagerProxy.requestLocationData(mMapUtil.mAMapType, span, dist, mMapUtil.mAMapLocationListener);
		}
    }
	
	
	/*						********相关枚举类*******												 */
	
	/**
	 *  百度定位模式
	 */
	public enum BaiduModle {
		/** 高精度模式  */
		Hight_Accuracy,
		/** 仅设备(Gps)模式  */
		Device_Sensors,
		/** 低功耗模式  */
		Battery_Saving;
	}
	
	/**
	 *  百度定位坐标系
	 */
	public enum BaiduCoorType {
		/** 返回国测局经纬度坐标系  */
		gcj02,
		/** 返回百度墨卡托坐标系  */
		bd09,
		/** bd09ll百度标准  */
		bd09ll;
	}
	
	/**
	 *  高德定位模式
	 */
	public enum AMapModle {
		/** 高德网络定位服务，混合定位  */
		AMapNetwork,
		/** 手机网络定位  */
		NETWORK_PROVIDER,
		/** 手机GPS定位  */
		GPS_PROVIDER;
	}
}

