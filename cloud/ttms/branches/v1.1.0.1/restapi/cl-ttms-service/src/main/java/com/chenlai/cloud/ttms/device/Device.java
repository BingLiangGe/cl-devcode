/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.device;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * PDA设备实体类
 * 
 * @author Lance.Lin
 */
public class Device extends AbstractStaticEntity {

	private Integer deviceSerialNo;

	private Integer tenantId;

	private String deviceNo;

	private String siteCode;

	private String userCode;

	private String model;

	private Integer status;

	private String snnumber;

	private Date receivedDate;

	private Date purchesDate;

	private String assetsId;

	private Date returnDate;

	private Date fixedDate;

	private Date actuallyFixDate;

	private Integer fixStatus;

	private Date getDate;

	private String faultInfo;

	private Integer isDeviceManage;

	private Date purchesStartTime;

	private Date purchesEndTime;

	private Date getStartTime;

	private Date getEndTime;

	private Date fixedStartTime;

	private Date fixedEndTime;

	private Integer normalUseNum;

	private Integer registeredNum;

	private Integer repairingNum;

	private Integer retrofitNum;

	private Integer recoveredNum;

	private Integer returnedNum;

	private Integer scrapNum;

	private String fixstatuStr;

	private Integer deviceCount;

	private String branchName;

	private String tenantName;

	/**
	 * 获取 设备号
	 *
	 * @return deviceSerialNo 设备号
	 */
	public Integer getDeviceSerialNo() {
		return deviceSerialNo;
	}

	/**
	 * 设置 设备号
	 *
	 * @param deviceSerialNo 设备号
	 */
	public void setDeviceSerialNo(Integer deviceSerialNo) {
		this.deviceSerialNo = deviceSerialNo;
	}

	/**
	 * 获取 公司ID
	 *
	 * @return tenantId 公司ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置 公司ID
	 *
	 * @param tenantId 公司ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取 SN设备编号
	 *
	 * @return deviceNo SN设备编号
	 */
	public String getDeviceNo() {
		return deviceNo;
	}

	/**
	 * 设置 SN设备编号
	 *
	 * @param deviceNo SN设备编号
	 */
	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}

	/**
	 * 获取 网点编号
	 *
	 * @return siteCode 网点编号
	 */
	public String getSiteCode() {
		return siteCode;
	}

	/**
	 * 设置 网点编号
	 *
	 * @param siteCode 网点编号
	 */
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	/**
	 * 获取 用户网点
	 *
	 * @return userCode 用户网点
	 */
	public String getUserCode() {
		return userCode;
	}

	/**
	 * 设置 用户网点
	 *
	 * @param userCode 用户网点
	 */
	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}

	/**
	 * 获取 当前机型
	 *
	 * @return model 当前机型
	 */
	public String getModel() {
		return model;
	}

	/**
	 * 设置 当前机型
	 *
	 * @param model 当前机型
	 */
	public void setModel(String model) {
		this.model = model;
	}

	/**
	 * 获取 pda状态： 0：登记 1：领用 2：维修 3：归还 4：作废
	 *
	 * @return status pda状态： 0：登记 1：领用 2：维修 3：归还 4：作废
	 */
	public Integer getStatus() {
		return status;
	}

	/**
	 * 设置 pda状态： 0：登记 1：领用 2：维修 3：归还 4：作废
	 *
	 * @param status pda状态： 0：登记 1：领用 2：维修 3：归还 4：作废
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * 获取 PDA串码
	 *
	 * @return snnumber PDA串码
	 */
	public String getSnnumber() {
		return snnumber;
	}

	/**
	 * 设置 PDA串码
	 *
	 * @param snnumber PDA串码
	 */
	public void setSnnumber(String snnumber) {
		this.snnumber = snnumber;
	}

	/**
	 * 获取 实际归还日期
	 *
	 * @return receivedDate 实际归还日期
	 */
	public Date getReceivedDate() {
		return receivedDate;
	}

	/**
	 * 设置 实际归还日期
	 *
	 * @param receivedDate 实际归还日期
	 */
	public void setReceivedDate(Date receivedDate) {
		this.receivedDate = receivedDate;
	}

	/**
	 * 获取 购买日期
	 *
	 * @return purchesDate 购买日期
	 */
	public Date getPurchesDate() {
		return purchesDate;
	}

	/**
	 * 设置 购买日期
	 *
	 * @param purchesDate 购买日期
	 */
	public void setPurchesDate(Date purchesDate) {
		this.purchesDate = purchesDate;
	}

	/**
	 * 获取 资产型号
	 *
	 * @return assetsId 资产型号
	 */
	public String getAssetsId() {
		return assetsId;
	}

	/**
	 * 设置 资产型号
	 *
	 * @param assetsId 资产型号
	 */
	public void setAssetsId(String assetsId) {
		this.assetsId = assetsId;
	}

	/**
	 * 获取 归还日期
	 *
	 * @return returnDate 归还日期
	 */
	public Date getReturnDate() {
		return returnDate;
	}

	/**
	 * 设置 归还日期
	 *
	 * @param returnDate 归还日期
	 */
	public void setReturnDate(Date returnDate) {
		this.returnDate = returnDate;
	}

	/**
	 * 获取 送修时间
	 *
	 * @return fixedDate 送修时间
	 */
	public Date getFixedDate() {
		return fixedDate;
	}

	/**
	 * 设置 送修时间
	 *
	 * @param fixedDate 送修时间
	 */
	public void setFixedDate(Date fixedDate) {
		this.fixedDate = fixedDate;
	}

	/**
	 * 获取 实际修好时间
	 *
	 * @return actuallyFixDate 实际修好时间
	 */
	public Date getActuallyFixDate() {
		return actuallyFixDate;
	}

	/**
	 * 设置 实际修好时间
	 *
	 * @param actuallyFixDate 实际修好时间
	 */
	public void setActuallyFixDate(Date actuallyFixDate) {
		this.actuallyFixDate = actuallyFixDate;
	}

	/**
	 * 获取 维修状态 0：已登记 1：维修中 2：已返厂 3：已修复 4：已返还 5：报废
	 *
	 * @return fixStatus 维修状态 0：已登记 1：维修中 2：已返厂 3：已修复 4：已返还 5：报废
	 */
	public Integer getFixStatus() {
		return fixStatus;
	}

	/**
	 * 设置 维修状态 0：已登记 1：维修中 2：已返厂 3：已修复 4：已返还 5：报废
	 *
	 * @param fixStatus 维修状态 0：已登记 1：维修中 2：已返厂 3：已修复 4：已返还 5：报废
	 */
	public void setFixStatus(Integer fixStatus) {
		this.fixStatus = fixStatus;
	}

	/**
	 * 获取 领用时间
	 *
	 * @return getDate 领用时间
	 */
	public Date getGetDate() {
		return getDate;
	}

	/**
	 * 设置 领用时间
	 *
	 * @param getDate 领用时间
	 */
	public void setGetDate(Date getDate) {
		this.getDate = getDate;
	}

	/**
	 * 获取 故障信息
	 *
	 * @return faultInfo 故障信息
	 */
	public String getFaultInfo() {
		return faultInfo;
	}

	/**
	 * 设置 故障信息
	 *
	 * @param faultInfo 故障信息
	 */
	public void setFaultInfo(String faultInfo) {
		this.faultInfo = faultInfo;
	}

	/**
	 * 获取 用来判断是否是设备管理操作的记录 1:代表是设备管理操作的记录 0:代表不是设备管理操作的记录
	 *
	 * @return isDeviceManage 用来判断是否是设备管理操作的记录 1:代表是设备管理操作的记录 0:代表不是设备管理操作的记录
	 */
	public Integer getIsDeviceManage() {
		return isDeviceManage;
	}

	/**
	 * 设置 用来判断是否是设备管理操作的记录 1:代表是设备管理操作的记录 0:代表不是设备管理操作的记录
	 *
	 * @param isDeviceManage 用来判断是否是设备管理操作的记录 1:代表是设备管理操作的记录 0:代表不是设备管理操作的记录
	 */
	public void setIsDeviceManage(Integer isDeviceManage) {
		this.isDeviceManage = isDeviceManage;
	}

	/**
	 * 获取购买日期上区间
	 *
	 * @return purchesStartTime 购买日期上区间
	 */
	public Date getPurchesStartTime() {
		return purchesStartTime;
	}

	/**
	 * 设置购买日期上区间
	 *
	 * @param purchesStartTime 购买日期上区间
	 */
	public void setPurchesStartTime(Date purchesStartTime) {
		this.purchesStartTime = purchesStartTime;
	}

	/**
	 * 获取购买日期下区间
	 *
	 * @return purchesEndTime 购买日期下区间
	 */
	public Date getPurchesEndTime() {
		return purchesEndTime;
	}

	/**
	 * 设置购买日期下区间
	 *
	 * @param purchesEndTime 购买日期下区间
	 */
	public void setPurchesEndTime(Date purchesEndTime) {
		this.purchesEndTime = purchesEndTime;
	}

	/**
	 * 获取发生日期上区间
	 *
	 * @return getStartTime 发生日期上区间
	 */
	public Date getGetStartTime() {
		return getStartTime;
	}

	/**
	 * 设置发生日期上区间
	 *
	 * @param getStartTime 发生日期上区间
	 */
	public void setGetStartTime(Date getStartTime) {
		this.getStartTime = getStartTime;
	}

	/**
	 * 获取发生日期下区间
	 *
	 * @return getEndTime 发生日期下区间
	 */
	public Date getGetEndTime() {
		return getEndTime;
	}

	/**
	 * 设置发生日期下区间
	 *
	 * @param getEndTime 发生日期下区间
	 */
	public void setGetEndTime(Date getEndTime) {
		this.getEndTime = getEndTime;
	}

	/**
	 * 获取 登记上日期区间
	 *
	 * @return fixedStartTime 登记日期上区间
	 */
	public Date getFixedStartTime() {
		return fixedStartTime;
	}

	/**
	 * 设置 登记日期上区间
	 *
	 * @param fixedStartTime 登记日期上区间
	 */
	public void setFixedStartTime(Date fixedStartTime) {
		this.fixedStartTime = fixedStartTime;
	}

	/**
	 * 获取 登记日期下区间
	 *
	 * @return fixedEndTime 登记日期下区间
	 */
	public Date getFixedEndTime() {
		return fixedEndTime;
	}

	/**
	 * 设置 登记日期下区间
	 *
	 * @param fixedEndTime 登记日期下区间
	 */
	public void setFixedEndTime(Date fixedEndTime) {
		this.fixedEndTime = fixedEndTime;
	}

	/**
	 * 获取PDA正常使用数量
	 *
	 * @return normalUseNum PDA正常使用数量
	 */
	public Integer getNormalUseNum() {
		return normalUseNum;
	}

	/**
	 * 设置PDA正常使用数量
	 *
	 * @param normalUseNum PDA正常使用数量
	 */
	public void setNormalUseNum(Integer normalUseNum) {
		this.normalUseNum = normalUseNum;
	}

	/**
	 * 获取PDA已登记数量
	 *
	 * @return registeredNum PDA已登记数量
	 */
	public Integer getRegisteredNum() {
		return registeredNum;
	}

	/**
	 * 设置PDA已登记数量
	 *
	 * @param registeredNum PDA已登记数量
	 */
	public void setRegisteredNum(Integer registeredNum) {
		this.registeredNum = registeredNum;
	}

	/**
	 * 获取PDA维修中数量
	 *
	 * @return repairingNum PDA维修中数量
	 */
	public Integer getRepairingNum() {
		return repairingNum;
	}

	/**
	 * 设置PDA维修中数量
	 *
	 * @param repairingNum PDA维修中数量
	 */
	public void setRepairingNum(Integer repairingNum) {
		this.repairingNum = repairingNum;
	}

	/**
	 * 获取 PDA已返厂数量
	 *
	 * @return retrofitNum PDA已返厂数量
	 */
	public Integer getRetrofitNum() {
		return retrofitNum;
	}

	/**
	 * 设置 PDA已返厂数量
	 *
	 * @param retrofitNum PDA已返厂数量
	 */
	public void setRetrofitNum(Integer retrofitNum) {
		this.retrofitNum = retrofitNum;
	}

	/**
	 * 获取PDA已修复数量
	 *
	 * @return recoveredNum PDA已修复数量
	 */
	public Integer getRecoveredNum() {
		return recoveredNum;
	}

	/**
	 * 设置PDA已修复数量
	 *
	 * @param recoveredNum PDA已修复数量
	 */
	public void setRecoveredNum(Integer recoveredNum) {
		this.recoveredNum = recoveredNum;
	}

	/**
	 * 获取PDA已返还数量
	 *
	 * @return returnedNum PDA已返还数量
	 */
	public Integer getReturnedNum() {
		return returnedNum;
	}

	/**
	 * 设置PDA已返还数量
	 *
	 * @param returnedNum PDA已返还数量
	 */
	public void setReturnedNum(Integer returnedNum) {
		this.returnedNum = returnedNum;
	}

	/**
	 * 获取PDA报废数量
	 *
	 * @return scrapNum PDA报废数量
	 */
	public Integer getScrapNum() {
		return scrapNum;
	}

	/**
	 * 设置PDA报废数量
	 *
	 * @param scrapNum PDA报废数量
	 */
	public void setScrapNum(Integer scrapNum) {
		this.scrapNum = scrapNum;
	}

	/**
	 * 获取设备维修状态（中文）
	 *
	 * @return fixstatuStr 设备维修状态（中文）
	 */
	public String getFixstatuStr() {
		return fixstatuStr;
	}

	/**
	 * 设置设备维修状态（中文）
	 *
	 * @param fixstatuStr 设备维修状态（中文）
	 */
	public void setFixstatuStr(String fixstatuStr) {
		this.fixstatuStr = fixstatuStr;
	}

	/**
	 * 获取pda设备总数
	 *
	 * @return deviceCount pda设备总数
	 */
	public Integer getDeviceCount() {
		return deviceCount;
	}

	/**
	 * 设置pda设备总数
	 *
	 * @param deviceCount pda设备总数
	 */
	public void setDeviceCount(Integer deviceCount) {
		this.deviceCount = deviceCount;
	}

	/**
	 * 获取网点名称
	 *
	 * @return branchName 网点名称
	 */
	public String getBranchName() {
		return branchName;
	}

	/**
	 * 设置网点名称
	 *
	 * @param branchName 网点名称
	 */
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	/**
	 * 获取租户名称
	 *
	 * @return tenantName 租户名称
	 */
	public String getTenantName() {
		return tenantName;
	}

	/**
	 * 设置租户名称
	 *
	 * @param tenantName 租户名称
	 */
	public void setTenantName(String tenantName) {
		this.tenantName = tenantName;
	}

	@Override
	public String toString() {
		return "Device [deviceSerialNo=" + deviceSerialNo + ", tenantId=" + tenantId + ", deviceNo=" + deviceNo + ", fixStatus=" + fixStatus + "]";
	}
}
