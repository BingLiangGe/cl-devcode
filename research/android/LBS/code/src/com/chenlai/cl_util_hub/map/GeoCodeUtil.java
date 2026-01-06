/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cl_util_hub.map;

import android.content.Context;
import android.text.TextUtils;

import com.amap.api.services.geocoder.GeocodeQuery;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.amap.api.services.geocoder.RegeocodeQuery;
import com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener;
import com.baidu.mapapi.search.geocode.GeoCodeOption;
import com.baidu.mapapi.search.geocode.GeoCoder;
import com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;

/**
 *  TODO
 * 
 * @author Hunter Xie	
 */
public class GeoCodeUtil {
	
	private static GeoCodeUtil mGeoCodeUtil;

    /** 高德解析地理编码 */
    private GeocodeSearch mGeocodeSearchAmap;
    
    /** 百度解析地理编码 */
	GeoCoder mGeoCoderBaidu = null;
	
	/** 百度回调函数 */
	private OnGetGeoCoderResultListener mOnGetGeoCoderResultListener;
	
	/** 高德回调函数 */
	private OnGeocodeSearchListener mOnGeocodeSearchListener;
	
	private GeoCodeUtil() {
		
	}
	
	/**
	 * 百度地理编码实例化(不带回调函数, 需自己设置)
	 * @return
	 */
	public static GeoCodeUtil getBaiduGeoCoder() {
		if (mGeoCodeUtil == null) {
			mGeoCodeUtil = new GeoCodeUtil();
		}
		// 初始化baidu地理解析模块，注册事件监听
		mGeoCodeUtil.mGeoCoderBaidu = GeoCoder.newInstance();
		return mGeoCodeUtil;
	}

	/**
	 * 百度地理编码实例化(带回调函数)
	 * @return
	 */
	public static GeoCodeUtil getBaiduGeoCoder(OnGetGeoCoderResultListener onGetGeoCoderResultListener) {
		if (mGeoCodeUtil == null) {
			mGeoCodeUtil = new GeoCodeUtil();
		}
		// 初始化baidu地理解析模块，注册事件监听
		mGeoCodeUtil.mGeoCoderBaidu = GeoCoder.newInstance();
		mGeoCodeUtil.mGeoCoderBaidu.setOnGetGeoCodeResultListener(onGetGeoCoderResultListener);
		return mGeoCodeUtil;
	}
	
	/**
	 * 设置百度地理编码回调函数
	 * @param onGetGeoCoderResultListener 百度地理编码回调函数
	 */
	public void setBaiduOnGetGeoCodeResultListener(OnGetGeoCoderResultListener onGetGeoCoderResultListener) {
		if (mGeoCodeUtil != null && mGeoCodeUtil.mGeoCoderBaidu != null) {
			mGeoCodeUtil.mOnGetGeoCoderResultListener = onGetGeoCoderResultListener;
			mGeoCodeUtil.mGeoCoderBaidu.setOnGetGeoCodeResultListener(mGeoCodeUtil.mOnGetGeoCoderResultListener);
		}
		
	}
	
	/**
	 * 执行百度地理编码
	 * @param geoCodeOption 编码配置类
	 */
	public void doGeoCodeBaidu(GeoCodeOption geoCodeOption) {
		if (mGeoCodeUtil.mGeoCoderBaidu != null) {
			mGeoCodeUtil.mGeoCoderBaidu.geocode(geoCodeOption);
		}
	}
	
	/**
	 * 执行百度地理编码
	 * @param city 城市
	 * @param address 地址
	 */
	public void doGeoCodeBaidu(String city, String address) {
		if (TextUtils.isEmpty(city)) {
			return;
		}
		if (TextUtils.isEmpty(address)) {
			return;
		}
		if (mGeoCodeUtil.mGeoCoderBaidu != null) {
			mGeoCodeUtil.mGeoCoderBaidu.geocode(new GeoCodeOption().city(city).address(address));
		}
	}
	
	/**
	 * 执行百度逆地理编码
	 * @param lat 经度
	 * @param lng 纬度
	 */
	public void doRegeoCoderBaidu(double lat, double lng) {
		if (mGeoCodeUtil.mGeoCoderBaidu != null) {
			com.baidu.mapapi.model.LatLng latLng = new com.baidu.mapapi.model.LatLng(lat, lng);
			mGeoCodeUtil.mGeoCoderBaidu.reverseGeoCode(new ReverseGeoCodeOption().location(latLng));
		}
	}
	
	/**
	 * 执行百度逆地理编码.
	 * @param latLng 经纬度
	 */
	public void doRegeoCoderBaidu(com.baidu.mapapi.model.LatLng latLng) {
		if (mGeoCodeUtil.mGeoCoderBaidu != null) {
			mGeoCodeUtil.mGeoCoderBaidu.reverseGeoCode(new ReverseGeoCodeOption().location(latLng));
		}
	}
	
	/**
	 * 执行百度逆地理编码.
	 * @param reverseGeoCodeOption 逆地理编码配置类
	 */
	public void doRegeoCoderBaidu(ReverseGeoCodeOption reverseGeoCodeOption) {
		if (mGeoCodeUtil.mGeoCoderBaidu != null) {
			mGeoCodeUtil.mGeoCoderBaidu.reverseGeoCode(reverseGeoCodeOption);
		}
	}
	
	/*  							******高德部分************													*/
	
	/**
	 * 高德地理编码实例化(不带回调函数, 需自己设置)
	 * @param context
	 * @return
	 */
	public static GeoCodeUtil getAMapGeoCoder(Context context) {
		if (mGeoCodeUtil == null) {
			mGeoCodeUtil = new GeoCodeUtil();
		}
		// 初始化baidu地理解析模块，注册事件监听
		mGeoCodeUtil.mGeocodeSearchAmap = new GeocodeSearch(context);
		return mGeoCodeUtil;
	}
	
	/**
	 * 高德地理编码实例化(带回调函数).
	 * @param context
	 * @param onGeocodeSearchListener 回调函数
	 * @return
	 */
	public static GeoCodeUtil getAMapGeoCoder(Context context, OnGeocodeSearchListener onGeocodeSearchListener) {
		if (mGeoCodeUtil == null) {
			mGeoCodeUtil = new GeoCodeUtil();
		}
		// 初始化baidu地理解析模块，注册事件监听
		mGeoCodeUtil.mGeocodeSearchAmap = new GeocodeSearch(context);
		mGeoCodeUtil.mGeocodeSearchAmap.setOnGeocodeSearchListener(onGeocodeSearchListener);
		return mGeoCodeUtil;
	}
	
	/**
	 * 设置高德回调函数
	 * @param onGeocodeSearchListener 回调函数
	 */
	public void setAmapOnGeocodeSearchListener(OnGeocodeSearchListener onGeocodeSearchListener) {
		if (mGeoCodeUtil.mGeocodeSearchAmap != null) {
			mGeoCodeUtil.mOnGeocodeSearchListener = onGeocodeSearchListener;
			mGeoCodeUtil.mGeocodeSearchAmap.setOnGeocodeSearchListener(mGeoCodeUtil.mOnGeocodeSearchListener);
		}
	}
	
	/**
	 * 高德执行地理编码
	 * @param geocodeQuery 地理编码配置类
	 */
	public void doGeoCodeAMap(GeocodeQuery geocodeQuery) {
		mGeoCodeUtil.mGeocodeSearchAmap.getFromLocationNameAsyn(geocodeQuery);
	}
	
	/**
	 * 高德执行地理编码
	 * @param city 城市
	 * @param address 地址
	 */
	public void doGeoCodeAMap(String city, String address) {
		if (TextUtils.isEmpty(city)) {
			return;
		}
		if (TextUtils.isEmpty(address)) {
			return;
		}
		GeocodeQuery geocodeQuery = new GeocodeQuery(city, address);
		mGeoCodeUtil.mGeocodeSearchAmap.getFromLocationNameAsyn(geocodeQuery);
	}
	
	/**
	 * 高德执行逆地理编码
	 * @param latLonPoint 经纬度类
	 * @param dst 范围, 单位米
	 */
	public void doRegeoCodeAMap(com.amap.api.services.core.LatLonPoint latLonPoint, float dst) {
        // 第一个参数表示一个Latlng，第二参数表示范围多少米，第三个参数表示是火系坐标系还是GPS原生坐标系
        RegeocodeQuery query = new RegeocodeQuery(latLonPoint, dst,
				GeocodeSearch.AMAP);
        mGeocodeSearchAmap.getFromLocationAsyn(query);
	}
	
	/**
	 * 高德执行逆地理编码
	 * @param lat 经度
	 * @param lng 纬度
	 * @param dst 范围, 单位米
	 */
	public void doRegeoCodeAMap(double lat, double lng, float dst) {
		com.amap.api.services.core.LatLonPoint latLngPoint = new com.amap.api.services.core.LatLonPoint(lat, lng);
        RegeocodeQuery query = new RegeocodeQuery(latLngPoint, dst,
				GeocodeSearch.AMAP);
        mGeocodeSearchAmap.getFromLocationAsyn(query);
	}
}

