/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.vehiclearrive;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 车辆到达明细实体
 * 
 * @author Henry.liu
 */
public class VehicleArriveDetail extends AbstractStaticEntity {
	private static final long serialVersionUID = -1843177160830890898L;

	private Integer vehicleArrivalId;

	private Integer tenantId;

	private String stowageNo;

	private String preStowageNo;

	private Integer stowagetype;

	private Integer jobType;

	private String transportJobNo;

	private Date etd;

	private Date eta;

	private String depatureBranch;

	private String viaBranch;

	private String targetBranch;

	private Integer vehicleSupplierId;

	private String contactor;

	private String tel;

	private String vehicleNo;

	private String vehicleLicense;

	private String vehicleLicenseaAttach;

	private String driver;

	private String drivingLicense;

	private String drivingLicenseAttach;

	private String branchCode;

	private String remark;

	private Integer arrivalState;

	private Date arrivalTime;

	private Date etdStart;

	private Date etdEnd;

	private Date etaStart;

	private Date etaEnd;

	private String operator;

	private Date operateTime;

	private Integer creator;

	private Date createTime;

	private String timeType;

	private List<String> stowageNos;

	/**
	 * 获取 配载单号，多个
	 *
	 * @return stowageNos 配载单号，多个
	 */
	public List<String> getStowageNos() {
		return stowageNos;
	}

	/**
	 * 设置 配载单号，多个
	 *
	 * @param stowageNos 配载单号，多个
	 */
	public void setStowageNos(List<String> stowageNos) {
		this.stowageNos = stowageNos;
	}

	/**
	 * 获取 时间类型
	 *
	 * @return timeType 时间类型
	 */
	public String getTimeType() {
		return timeType;
	}

	/**
	 * 设置 时间类型
	 *
	 * @param timeType 时间类型
	 */
	public void setTimeType(String timeType) {
		this.timeType = timeType;
	}

	/**
	 * 获取发车时间起
	 *
	 * @return etdStart 发车时间起
	 */
	public Date getEtdStart() {
		return etdStart;
	}

	/**
	 * 设置发车时间起
	 * 
	 * @param etdStart 发车时间起
	 */
	public void setEtdStart(Date etdStart) {
		this.etdStart = etdStart;
	}

	/**
	 * 获取发车时间止
	 *
	 * @return etdEnd 发车时间止
	 */
	public Date getEtdEnd() {
		return etdEnd;
	}

	/**
	 * 设置发车时间止
	 * 
	 * @param etdEnd 发车时间止
	 */
	public void setEtdEnd(Date etdEnd) {
		this.etdEnd = etdEnd;
	}

	/**
	 * 获取预到时间起
	 *
	 * @return etaStart 预到时间起
	 */
	public Date getEtaStart() {
		return etaStart;
	}

	/**
	 * 设置预到时间起
	 * 
	 * @param etaStart 预到时间起
	 */
	public void setEtaStart(Date etaStart) {
		this.etaStart = etaStart;
	}

	/**
	 * 获取预到时间止
	 *
	 * @return etaEnd 预到时间止
	 */
	public Date getEtaEnd() {
		return etaEnd;
	}

	/**
	 * 设置预到时间止
	 * 
	 * @param etaEnd 预到时间止
	 */
	public void setEtaEnd(Date etaEnd) {
		this.etaEnd = etaEnd;
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取配载单号
	 *
	 * @return stowageNo 配载单号
	 */
	public String getStowageNo() {
		return stowageNo;
	}

	/**
	 * 设置配载单号
	 * 
	 * @param stowageNo 配载单号
	 */
	public void setStowageNo(String stowageNo) {
		this.stowageNo = stowageNo;
	}

	/**
	 * 获取预配载单号
	 *
	 * @return preStowageNo 预配载单号
	 */
	public String getPreStowageNo() {
		return preStowageNo;
	}

	/**
	 * 设置预配载单号
	 * 
	 * @param preStowageNo 预配载单号
	 */
	public void setPreStowageNo(String preStowageNo) {
		this.preStowageNo = preStowageNo;
	}

	/**
	 * 获取配载类型
	 *
	 * @return stowagetype 配载类型 1：配置确认，2事后配置
	 */
	public Integer getStowagetype() {
		return stowagetype;
	}

	/**
	 * 设置配载类型
	 * 
	 * @param stowagetype 配载类型 1：配置确认，2事后配置
	 */
	public void setStowagetype(Integer stowagetype) {
		this.stowagetype = stowagetype;
	}

	/**
	 * 获取作业类型
	 *
	 * @return jobType 作业类型 1-干线； 2-短驳
	 */
	public Integer getJobType() {
		return jobType;
	}

	/**
	 * 设置作业类型
	 * 
	 * @param jobType 作业类型 1-干线； 2-短驳
	 */
	public void setJobType(Integer jobType) {
		this.jobType = jobType;
	}

	/**
	 * 获取运输作业编号
	 *
	 * @return transportJobNo 运输作业编号
	 */
	public String getTransportJobNo() {
		return transportJobNo;
	}

	/**
	 * 设置运输作业编号
	 * 
	 * @param transportJobNo 运输作业编号
	 */
	public void setTransportJobNo(String transportJobNo) {
		this.transportJobNo = transportJobNo;
	}

	/**
	 * 获取发车时间
	 *
	 * @return etd 发车时间
	 */
	public Date getEtd() {
		return etd;
	}

	/**
	 * 设置发车时间
	 * 
	 * @param etd 发车时间
	 */
	public void setEtd(Date etd) {
		this.etd = etd;
	}

	/**
	 * 获取预到时间
	 *
	 * @return eda 预到时间
	 */
	public Date getEta() {
		return eta;
	}

	/**
	 * 设置预到时间
	 * 
	 * @param eta 预到时间
	 */
	public void setEta(Date eta) {
		this.eta = eta;
	}

	/**
	 * 获取发车网点
	 *
	 * @return depatureBranch 发车网点
	 */
	public String getDepatureBranch() {
		return depatureBranch;
	}

	/**
	 * 设置发车网点
	 * 
	 * @param depatureBranch 发车网点
	 */
	public void setDepatureBranch(String depatureBranch) {
		this.depatureBranch = depatureBranch;
	}

	/**
	 * 获取途经网点
	 *
	 * @return viaBranch 途经网点
	 */
	public String getViaBranch() {
		return viaBranch;
	}

	/**
	 * 设置途经网点
	 * 
	 * @param viaBranch 途经网点
	 */
	public void setViaBranch(String viaBranch) {
		this.viaBranch = viaBranch;
	}

	/**
	 * 获取目的网点
	 *
	 * @return targetBranch 目的网点
	 */
	public String getTargetBranch() {
		return targetBranch;
	}

	/**
	 * 设置目的网点
	 * 
	 * @param targetBranch 目的网点
	 */
	public void setTargetBranch(String targetBranch) {
		this.targetBranch = targetBranch;
	}

	/**
	 * 获取车辆供应商ID
	 *
	 * @return vehicleSupplierId 车辆供应商ID
	 */
	public Integer getVehicleSupplierId() {
		return vehicleSupplierId;
	}

	/**
	 * 设置车辆供应商ID
	 * 
	 * @param vehicleSupplierId 车辆供应商ID
	 */
	public void setVehicleSupplierId(Integer vehicleSupplierId) {
		this.vehicleSupplierId = vehicleSupplierId;
	}

	/**
	 * 获取联系人
	 *
	 * @return contactor 联系人
	 */
	public String getContactor() {
		return contactor;
	}

	/**
	 * 设置联系人
	 * 
	 * @param contactor 联系人
	 */
	public void setContactor(String contactor) {
		this.contactor = contactor;
	}

	/**
	 * 获取联系电话
	 *
	 * @return tel 联系电话
	 */
	public String getTel() {
		return tel;
	}

	/**
	 * 设置联系电话
	 * 
	 * @param tel 联系电话
	 */
	public void setTel(String tel) {
		this.tel = tel;
	}

	/**
	 * 获取车牌号码
	 *
	 * @return vehicleNo 车牌号码
	 */
	public String getVehicleNo() {
		return vehicleNo;
	}

	/**
	 * 设置车牌号码
	 * 
	 * @param vehicleNo 车牌号码
	 */
	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
	}

	/**
	 * 获取行驶证号
	 *
	 * @return vehicleLicense 行驶证号
	 */
	public String getVehicleLicense() {
		return vehicleLicense;
	}

	/**
	 * 设置行驶证号
	 * 
	 * @param vehicleLicense 行驶证号
	 */
	public void setVehicleLicense(String vehicleLicense) {
		this.vehicleLicense = vehicleLicense;
	}

	/**
	 * 获取行驶证附件
	 *
	 * @return vehicleLicenseaAttach 行驶证附件
	 */
	public String getVehicleLicenseaAttach() {
		return vehicleLicenseaAttach;
	}

	/**
	 * 设置行驶证附件
	 * 
	 * @param vehicleLicenseaAttach 行驶证附件
	 */
	public void setVehicleLicenseaAttach(String vehicleLicenseaAttach) {
		this.vehicleLicenseaAttach = vehicleLicenseaAttach;
	}

	/**
	 * 获取司机
	 *
	 * @return driver 司机
	 */
	public String getDriver() {
		return driver;
	}

	/**
	 * 设置司机
	 * 
	 * @param driver 司机
	 */
	public void setDriver(String driver) {
		this.driver = driver;
	}

	/**
	 * 获取驾照号
	 *
	 * @return drivingLicense 驾照号
	 */
	public String getDrivingLicense() {
		return drivingLicense;
	}

	/**
	 * 设置驾照号
	 * 
	 * @param drivingLicense 驾照号
	 */
	public void setDrivingLicense(String drivingLicense) {
		this.drivingLicense = drivingLicense;
	}

	/**
	 * 获取驾照附件
	 *
	 * @return drivingLicenseAttach 驾照附件
	 */
	public String getDrivingLicenseAttach() {
		return drivingLicenseAttach;
	}

	/**
	 * 设置驾照附件
	 * 
	 * @param drivingLicenseAttach 驾照附件
	 */
	public void setDrivingLicenseAttach(String drivingLicenseAttach) {
		this.drivingLicenseAttach = drivingLicenseAttach;
	}

	/**
	 * 获取操作网点编号
	 *
	 * @return branchCode 操作网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置操作网点编号
	 * 
	 * @param branchCode 操作网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置备注
	 * 
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 获取创建人
	 *
	 * @return creator 创建人
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 设置创建人
	 * 
	 * @param creator 创建人
	 */
	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	/**
	 * 获取创建时间
	 *
	 * @return createtime 创建时间
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置创建时间
	 * 
	 * @param createtime 创建时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取到达状态
	 *
	 * @return arrivalState 到达状态 0未到达 1 已到达
	 */
	public Integer getArrivalState() {
		return arrivalState;
	}

	/**
	 * 设置到达状态
	 * 
	 * @param arrivalState 到达状态 0未到达 1 已到达
	 */
	public void setArrivalState(Integer arrivalState) {
		this.arrivalState = arrivalState;
	}

	/**
	 * 获取到达确认ID
	 *
	 * @return vehicleArrivalId 到达确认ID
	 */
	public Integer getVehicleArrivalId() {
		return vehicleArrivalId;
	}

	/**
	 * 设置到达确认ID
	 * 
	 * @param vehicleArrivalId 到达确认ID
	 */
	public void setVehicleArrivalId(Integer vehicleArrivalId) {
		this.vehicleArrivalId = vehicleArrivalId;
	}

	/**
	 * 获取到达时间
	 *
	 * @return arrivalTime 到达时间
	 */
	public Date getArrivalTime() {
		return arrivalTime;
	}

	/**
	 * 设置到达时间
	 * 
	 * @param arrivalTime 到达时间
	 */
	public void setArrivalTime(Date arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	/**
	 * 获取操作人
	 *
	 * @return operator 操作人
	 */
	public String getOperator() {
		return operator;
	}

	/**
	 * 设置操作人
	 * 
	 * @param operator 操作人
	 */
	public void setOperator(String operator) {
		this.operator = operator;
	}

	/**
	 * 获取操作时间
	 *
	 * @return operateTime 操作时间
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置操作时间
	 * 
	 * @param operateTime 操作时间
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	@Override
	public String toString() {
		return "VehicleArriveDetail [vehicleArrivalId=" + vehicleArrivalId + ", tenantId=" + tenantId + ", stowageNo=" + stowageNo
				+ ", preStowageNo=" + preStowageNo + ", stowagetype=" + stowagetype + ", jobType=" + jobType + ", transportJobNo=" + transportJobNo
				+ ", etd=" + etd + ", eta=" + eta + ", depatureBranch=" + depatureBranch + ", viaBranch=" + viaBranch + ", targetBranch="
				+ targetBranch + ", vehicleSupplierId=" + vehicleSupplierId + ", contactor=" + contactor + ", tel=" + tel + ", vehicleNo="
				+ vehicleNo + ", vehicleLicense=" + vehicleLicense + ", vehicleLicenseaAttach=" + vehicleLicenseaAttach + ", driver=" + driver
				+ ", drivingLicense=" + drivingLicense + ", drivingLicenseAttach=" + drivingLicenseAttach + ", branchCode=" + branchCode
				+ ", remark=" + remark + ", arrivalState=" + arrivalState + ", arrivalTime=" + arrivalTime + ", etdStart=" + etdStart + ", etdEnd="
				+ etdEnd + ", etaStart=" + etaStart + ", etaEnd=" + etaEnd + ", operator=" + operator + ", operateTime=" + operateTime + ", creator="
				+ creator + ", createTime=" + createTime + "]";
	}

}
