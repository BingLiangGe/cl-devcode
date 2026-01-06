/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cl_util_hub.map;

import android.location.Location;
import android.os.Bundle;

import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationListener;
import com.chenlai.app.common.util.LogUtil;

/**
 *  TODO
 * 
 * @author Hunter Xie	
 */
public class UHAMapLocationListener implements AMapLocationListener {

	@Override
	public void onLocationChanged(Location location) {

	}

	@Override
	public void onStatusChanged(String provider, int status, Bundle extras) {
	}

	@Override
	public void onProviderEnabled(String provider) {
	}

	@Override
	public void onProviderDisabled(String provider) {
	}

	@Override
	public void onLocationChanged(AMapLocation aMapLocation) {
        if(aMapLocation != null && aMapLocation.getAMapException().getErrorCode() == 0){
            double geoLat = aMapLocation.getLatitude();
            double geoLng = aMapLocation.getLongitude();
            LogUtil.e("amap onLocationChanged " + geoLat + " , " + geoLng);
        } else {
            LogUtil.e("amap onLocationChanged error");
        }
	}

}

