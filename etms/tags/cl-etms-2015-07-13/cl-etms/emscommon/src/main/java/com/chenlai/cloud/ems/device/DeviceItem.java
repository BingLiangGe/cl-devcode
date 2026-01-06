/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.device;

/**
 * 设备IMEI号
 * 
 * @author piano.pi
 */
public class DeviceItem {

	/**
	 * 设备表主键(唯一)
	 */
	private Integer deviceSerialNo;

	/**
	 * sn设备编号
	 */
	private String deviceNo;

	public Integer getDeviceSerialNo() {
		return deviceSerialNo;
	}

	public void setDeviceSerialNo(Integer deviceSerialNo) {
		this.deviceSerialNo = deviceSerialNo;
	}

	public String getDeviceNo() {
		return deviceNo;
	}

	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}

}
