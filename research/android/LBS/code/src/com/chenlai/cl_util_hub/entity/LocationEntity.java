/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cl_util_hub.entity;

import com.chenlai.app.common.entity.VO;

/**
 *  TODO
 * 
 * @author Hunter Xie	
 */
public class LocationEntity implements VO {
	
	private int id;
	
	private double latitude;
	
	private double longitude;
	
	private String address;
	
	private String time;
	
	private int type;
	
	private String latLngStr;
	
	public static final int BAIDUMAP = 0;
	
	public static final int AMAP = 1;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	public double getLongitude() {
		return longitude;
	}

	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public String getLatLngStr() {
		return latLngStr;
	}

	public void setLatLngStr(String latLngStr) {
		this.latLngStr = latLngStr;
	}

	@Override
	public String toString() {
		return "LocationEntity [id=" + id + ", latitude=" + latitude
				+ ", longitude=" + longitude + ", address=" + address
				+ ", time=" + time + ", type=" + type + "]";
	}
	
	
}

