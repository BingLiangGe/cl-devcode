/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.device;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.chenlai.cloud.ems.basicdata.AbstractModel;

/**
 *  设备PDA 查询条件
 * 
 * @auther piano.pi	
 */
public class DeviceModel extends AbstractModel {
	

	/**
	 * sn设备编号
	 */
	private String deviceNo;
	
	/**
	 * 公司编号
	 */
	private Integer tenantId;
	
	/**
	 * 用户编号
	 */
	private String userCode;
	
	/**
	 * 当前机型
	 */
	private String model;
	
	/**
	 * 网点编号
	 */
	private String siteCode;

	/**
	 * PDA状态
	 */
	private Integer status;
	
	/**
	 * 维修状态
	 */
	private Integer fixStatus;
	
	/**
	 * 设备型号
	 */
	private String assetsId;
	
	/**
	 * 资产编号(PDA串码)
	 */
	private String snNumber;
	
	/**
	 * 0:设备管理(辰来录入) 1:设备领用
	 */
	private Integer isDeviceManage;

	/**
	 * 购买时间区间下限
	 */
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date startTime;
	
	/**
	 * 购买时间区间上限
	 */
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date endTime;
	
	/**
	 * 领用时间区间下限
	 */
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date firstTime;
	
	/**
	 * 领用时间区间上限
	 */
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date secondTime;
	
	/**
	 * 送修时间区间下限
	 */
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date firstFixTime;
	
	/**
	 * 送修时间区间上限
	 */
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date secondFixTime;
	
	public String getDeviceNo() {
		return deviceNo;
	}

	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Integer getFixStatus() {
		return fixStatus;
	}

	public void setFixStatus(Integer fixStatus) {
		this.fixStatus = fixStatus;
	}

	public String getAssetsId() {
		return assetsId;
	}

	public void setAssetsId(String assetsId) {
		this.assetsId = assetsId;
	}

	public String getSnNumber() {
		return snNumber;
	}

	public void setSnNumber(String snNumber) {
		this.snNumber = snNumber;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndTime() {
		return endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public Date getFirstTime() {
		return firstTime;
	}

	public void setFirstTime(Date firstTime) {
		this.firstTime = firstTime;
	}

	public Date getSecondTime() {
		return secondTime;
	}

	public void setSecondTime(Date secondTime) {
		this.secondTime = secondTime;
	}

	public Date getFirstFixTime() {
		return firstFixTime;
	}

	public void setFirstFixTime(Date firstFixTime) {
		this.firstFixTime = firstFixTime;
	}

	public Date getSecondFixTime() {
		return secondFixTime;
	}

	public void setSecondFixTime(Date secondFixTime) {
		this.secondFixTime = secondFixTime;
	}

	public String getUserCode() {
		return userCode;
	}

	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}
	
	public Integer getIsDeviceManage() {
		return isDeviceManage;
	}

	public void setIsDeviceManage(Integer isDeviceManage) {
		this.isDeviceManage = isDeviceManage;
	}

	@Override
	public String toString() {
		return "DeviceModel [deviceNo=" + deviceNo + ", tenantId=" + tenantId
				+ ", userCode=" + userCode + ", model=" + model + ", siteCode="
				+ siteCode + ", status=" + status + ", fixStatus=" + fixStatus
				+ ", assetsId=" + assetsId + ", snNumber=" + snNumber
				+ ", startTime=" + startTime + ", endTime=" + endTime
				+ ", firstTime=" + firstTime + ", secondTime=" + secondTime
				+ ", firstFixTime=" + firstFixTime + ", secondFixTime="
				+ secondFixTime + "]";
	}
	
	
}

