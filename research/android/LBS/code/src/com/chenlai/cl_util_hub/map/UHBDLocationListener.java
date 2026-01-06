/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cl_util_hub.map;

import android.content.Context;

import com.baidu.location.BDLocation;
import com.baidu.location.BDLocationListener;
import com.chenlai.app.common.util.LogUtil;
import com.chenlai.cl_util_hub.Constant;
import com.chenlai.cl_util_hub.db.Dao;
import com.chenlai.cl_util_hub.entity.LocationEntity;

/**
 *  TODO
 * 
 * @author Hunter Xie	
 */
public class UHBDLocationListener implements BDLocationListener {
	
	private Context mContext;
	
	public UHBDLocationListener(Context context) {
		this.mContext = context;
	}

	@Override
	public void onReceiveLocation(BDLocation bDLocation) {
		LogUtil.e("baidu onReceiveLocation");
		if (bDLocation != null) {
            // 精度
			String radiusStr = "";
			if (bDLocation.hasRadius()) {
				radiusStr = bDLocation.getRadius() + "";
			}
			double lat = bDLocation.getLatitude();
			double lng = bDLocation.getLongitude();
			int locType = bDLocation.getLocType();
			String mCityBaidu = bDLocation.getCity();
			String locTypeStr;
			switch (locType) {
			case 61:
				locTypeStr = Constant.BaidDuLocType.TYPE61.getValue();
				break;
			case 161:
				locTypeStr = Constant.BaidDuLocType.TYPE161.getValue();
				break;
			default:
				locTypeStr = "";
				break;
			}
			String address = bDLocation.hasAddr() ? bDLocation.getAddrStr() : "";
			String time = bDLocation.getTime();
        	LocationEntity entity = new LocationEntity();
        	entity.setAddress(address);
        	entity.setLatitude(lat);
        	entity.setLongitude(lng);
        	entity.setTime(time);
        	entity.setType(LocationEntity.BAIDUMAP);
        	Dao.addLocationInfomation(mContext, entity);
        	
		}
	}

}

