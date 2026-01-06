/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.device;

import java.util.Date;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.chenlai.cloud.ems.entity.AbstractStaticEntity;

/**
 * PDA实体类
 * 
 * @auther piano.pi
 */
public class Device extends AbstractStaticEntity {

	/**
	 * 设备表主键(唯一)
	 */
	private Integer deviceSerialNo;

	/**
	 * sn设备编号
	 */
	private String deviceNo;

	/**
	 * 公司编号
	 */
	private Integer tenantId;

	/**
	 * 网点编号
	 */
	private String siteCode;

	/**
	 * 用户编号
	 */
	private String userCode;

	/**
	 * 当前机型
	 */
	private String model;

	/**
	 * PDA状态
	 */
	private Integer status;

	/**
	 * 维修状态
	 */
	private Integer fixStatus;

	/**
	 * PDA串码
	 */
	private String snNumber;

	/**
	 * 实际归还日期
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date receivedDate;

	/**
	 * 购买日期
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date purchesDate;

	/**
	 * 设备型号
	 */
	private String assetsId;

	/**
	 * 归还日期
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date returnDate;

	/**
	 * 送修时间
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date fixedDate;

	/**
	 * 实际修好时间
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date actuallyFixDate;

	/**
	 * 领用时间
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date getDate;

	/**
	 * 故障信息
	 */
	private String faultInfo;

	/**
	 * 0:设备管理(辰来录入) 1:设备领用
	 */
	private Integer isDeviceManage;

	/**
	 * 所属机构名称
	 */
	private String tenantName;

	/**
	 * 所属网点名称
	 */
	private String siteName;

	/**
	 * PDA正常使用数量
	 */
	private Integer normalUseNum;

	/**
	 * PDA已登记数量
	 */
	private Integer registeredNum;

	/**
	 * PDA维修中数量
	 */
	private Integer repairingNum;

	/**
	 * PDA已返厂数量
	 */
	private Integer retrofitNum;

	/**
	 * PDA已修复数量
	 */
	private Integer recoveredNum;

	/**
	 * PDA已返还数量
	 */
	private Integer returnedNum;

	/**
	 * PDA报废数量
	 */
	private Integer scrapNum;

	/**
	 * 设备维修状态（中文）
	 */
	private String fixstatuStr;

	/**
	 * pda设备总数
	 */
	private Integer deviceCount;

	public Integer getDeviceSerialNo() {
		return deviceSerialNo;
	}

	public void setDeviceSerialNo(Integer deviceSerialNo) {
		this.deviceSerialNo = deviceSerialNo;
	}

	public String getDeviceNo() {
		if (this.deviceItems != null && this.deviceItems.size() > 0) {
			StringBuffer str = new StringBuffer();
			for (int i = 0; i < this.deviceItems.size(); i++) {
				if (i == this.deviceItems.size() - 1) {
					str.append(this.deviceItems.get(i).getDeviceNo());
				} else {
					str.append(this.deviceItems.get(i).getDeviceNo() + ";");
				}
			}
			return str.toString();
		} else {
			return deviceNo;
		}
	}

	public String newDeviceNo() {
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

	public String getSnNumber() {
		return snNumber;
	}

	public void setSnNumber(String snNumber) {
		this.snNumber = snNumber;
	}

	public Date getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(Date receivedDate) {
		this.receivedDate = receivedDate;
	}

	public Date getPurchesDate() {
		return purchesDate;
	}

	public void setPurchesDate(Date purchesDate) {
		this.purchesDate = purchesDate;
	}

	public String getAssetsId() {
		return assetsId;
	}

	public void setAssetsId(String assetsId) {
		this.assetsId = assetsId;
	}

	public Date getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(Date returnDate) {
		this.returnDate = returnDate;
	}

	public Date getFixedDate() {
		return fixedDate;
	}

	public void setFixedDate(Date fixedDate) {
		this.fixedDate = fixedDate;
	}

	public Date getActuallyFixDate() {
		return actuallyFixDate;
	}

	public void setActuallyFixDate(Date actuallyFixDate) {
		this.actuallyFixDate = actuallyFixDate;
	}

	public Date getGetDate() {
		return getDate;
	}

	public void setGetDate(Date getDate) {
		this.getDate = getDate;
	}

	public String getFaultInfo() {
		return faultInfo;
	}

	public void setFaultInfo(String faultInfo) {
		this.faultInfo = faultInfo;
	}

	public Integer getIsDeviceManage() {
		return isDeviceManage;
	}

	public void setIsDeviceManage(Integer isDeviceManage) {
		this.isDeviceManage = isDeviceManage;
	}

	public String getTenantName() {
		return tenantName;
	}

	public void setTenantName(String tenantName) {
		this.tenantName = tenantName;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public Integer getNormalUseNum() {
		return normalUseNum;
	}

	public void setNormalUseNum(Integer normalUseNum) {
		this.normalUseNum = normalUseNum;
	}

	public Integer getRegisteredNum() {
		return registeredNum;
	}

	public void setRegisteredNum(Integer registeredNum) {
		this.registeredNum = registeredNum;
	}

	public Integer getRepairingNum() {
		return repairingNum;
	}

	public void setRepairingNum(Integer repairingNum) {
		this.repairingNum = repairingNum;
	}

	public Integer getRetrofitNum() {
		return retrofitNum;
	}

	public void setRetrofitNum(Integer retrofitNum) {
		this.retrofitNum = retrofitNum;
	}

	public Integer getRecoveredNum() {
		return recoveredNum;
	}

	public void setRecoveredNum(Integer recoveredNum) {
		this.recoveredNum = recoveredNum;
	}

	public Integer getReturnedNum() {
		return returnedNum;
	}

	public void setReturnedNum(Integer returnedNum) {
		this.returnedNum = returnedNum;
	}

	public Integer getScrapNum() {
		return scrapNum;
	}

	public void setScrapNum(Integer scrapNum) {
		this.scrapNum = scrapNum;
	}

	public String getFixstatuStr() {
		return fixstatuStr;
	}

	public void setFixstatuStr(String fixstatuStr) {
		this.fixstatuStr = fixstatuStr;
	}

	public Integer getDeviceCount() {
		return deviceCount;
	}

	public void setDeviceCount(Integer deviceCount) {
		this.deviceCount = deviceCount;
	}

	private List<DeviceItem> deviceItems;

	public List<DeviceItem> getDeviceItems() {
		return deviceItems;
	}

	public void setDeviceItems(List<DeviceItem> deviceItems) {
		this.deviceItems = deviceItems;
	}

	@Override
	public String toString() {
		return "Device [deviceSerialNo=" + deviceSerialNo + ", deviceNo=" + deviceNo + ", tenantId=" + tenantId + ", siteCode=" + siteCode
				+ ", userCode=" + userCode + ", model=" + model + ", status=" + status + ", fixStatus=" + fixStatus + ", snNumber=" + snNumber
				+ ", receivedDate=" + receivedDate + ", purchesDate=" + purchesDate + ", assetsId=" + assetsId + ", returnDate=" + returnDate
				+ ", fixedDate=" + fixedDate + ", actuallyFixDate=" + actuallyFixDate + ", getDate=" + getDate + ", faultInfo=" + faultInfo
				+ ", tenantName=" + tenantName + ", siteName=" + siteName + ", normalUseNum=" + normalUseNum + ", registeredNum=" + registeredNum
				+ ", repairingNum=" + repairingNum + ", retrofitNum=" + retrofitNum + ", recoveredNum=" + recoveredNum + ", returnedNum="
				+ returnedNum + ", scrapNum=" + scrapNum + ", fixstatuStr=" + fixstatuStr + "]";
	}

}
