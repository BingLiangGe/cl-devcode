/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 事后配载模块静态实体类
 * 
 * @author infi.wang
 */
public class StowageStatic extends AbstractStaticEntity {

	private static final long serialVersionUID = -7911394476155842996L;

	private Integer tenantId;

	private String preStowageNo;

	private Integer stowageType;

	private Integer jobType;

	private String stowageNo;

	private String transportJobNo;

	private Date etd;

	private Date eta;

	private String depatureBranch;

	private String viaBranch;

	private String targetBranch;

	private Integer vehicleSupplierId;

	private String vehicleSupplier;

	private String contactor;

	private String tel;

	private String vehicleNo;

	private String vehicleLicense;

	private String vehicleLicenseAttach;

	private String driver;

	private String drivingLicense;

	private String drivingLicenseAttach;

	private String branchCode;

	private String remark;

	private Integer creator;

	private Date createTime;

	private List<String> viaBranchs;

	private Date etdStart;

	private Date etdEnd;

	private String innerCode;

	private String loadingMapAttach;

	private List<String> stowageNos;

	private String arrivalState;

	/**
	 * 获取装车图案附件
	 *
	 * @return loadingMapAttach 装车图案附件
	 */
	public String getLoadingMapAttach() {
		return loadingMapAttach;
	}

	/**
	 * 设置装车图案附件
	 *
	 * @param loadingMapAttach 装车图案附件
	 */
	public void setLoadingMapAttach(String loadingMapAttach) {
		this.loadingMapAttach = loadingMapAttach;
	}

	/**
	 * 获取内部区域编码
	 *
	 * @return innerCode 内部区域编码
	 */
	public String getInnerCode() {
		return innerCode;
	}

	/**
	 * 设置内部区域编码
	 *
	 * @param innerCode 内部区域编码
	 */
	public void setInnerCode(String innerCode) {
		this.innerCode = innerCode;
	}

	/**
	 * 获取发车开始时间
	 *
	 * @return etdStart 发车开始时间
	 */
	public Date getEtdStart() {
		return etdStart;
	}

	/**
	 * 设置发车开始时间
	 *
	 * @param etdStart 发车开始时间
	 */
	public void setEtdStart(Date etdStart) {
		this.etdStart = etdStart;
	}

	/**
	 * 获取发车结束时间
	 *
	 * @return etdEnd 发车结束时间
	 */
	public Date getEtdEnd() {
		return etdEnd;
	}

	/**
	 * 设置发车结束时间
	 *
	 * @param etdEnd 发车结束时间
	 */
	public void setEtdEnd(Date etdEnd) {
		this.etdEnd = etdEnd;
	}

	/**
	 * 获取途径网点编号列表
	 *
	 * @return viaBranchs 途径网点编号列表
	 */
	public List<String> getViaBranchs() {
		return viaBranchs;
	}

	/**
	 * 设置途径网点编号列表
	 *
	 * @param viaBranchs 途径网点编号列表
	 */
	public void setViaBranchs(List<String> viaBranchs) {
		this.viaBranchs = viaBranchs;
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
	 * 获取配载类型#可选值： 1-预配载确认，2-事后配载
	 *
	 * @return stowageType 配载类型#可选值： 1-预配载确认，2-事后配载
	 */
	public Integer getStowageType() {
		return stowageType;
	}

	/**
	 * 设置配载类型#可选值： 1-预配载确认，2-事后配载
	 *
	 * @param stowageType 配载类型#可选值： 1-预配载确认，2-事后配载
	 */
	public void setStowageType(Integer stowageType) {
		this.stowageType = stowageType;
	}

	/**
	 * 获取作业类型#可选值：1-干线； 2-短驳
	 *
	 * @return jobType 作业类型#可选值：1-干线； 2-短驳
	 */
	public Integer getJobType() {
		return jobType;
	}

	/**
	 * 设置作业类型#可选值：1-干线； 2-短驳
	 *
	 * @param jobType 作业类型#可选值：1-干线； 2-短驳
	 */
	public void setJobType(Integer jobType) {
		this.jobType = jobType;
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
	 * @return eta 预到时间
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
	 * 获取车辆供应商名称
	 *
	 * @return vehicleSupplier 车辆供应商名称
	 */
	public String getVehicleSupplier() {
		return vehicleSupplier;
	}

	/**
	 * 设置车辆供应商名称
	 *
	 * @param vehicleSupplier 车辆供应商名称
	 */
	public void setVehicleSupplier(String vehicleSupplier) {
		this.vehicleSupplier = vehicleSupplier;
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
	 * 获取车牌号
	 *
	 * @return vehicleNo 车牌号
	 */
	public String getVehicleNo() {
		return vehicleNo;
	}

	/**
	 * 设置车牌号
	 *
	 * @param vehicleNo 车牌号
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
	 * @return vehicleLicenseAttach 行驶证附件
	 */
	public String getVehicleLicenseAttach() {
		return vehicleLicenseAttach;
	}

	/**
	 * 设置行驶证附件
	 *
	 * @param vehicleLicenseAttach 行驶证附件
	 */
	public void setVehicleLicenseAttach(String vehicleLicenseAttach) {
		this.vehicleLicenseAttach = vehicleLicenseAttach;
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
	 * @return createTime 创建时间
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置创建时间
	 *
	 * @param createTime 创建时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取配载单号集合
	 *
	 * @return stowageNos 配载单号集合
	 */
	public List<String> getStowageNos() {
		return stowageNos;
	}

	/**
	 * 设置配载单号集合
	 * 
	 * @param stowageNos 配载单号集合
	 */
	public void setStowageNos(List<String> stowageNos) {
		this.stowageNos = stowageNos;
	}

	public String getArrivalState() {
		return arrivalState;
	}

	public void setArrivalState(String arrivalState) {
		this.arrivalState = arrivalState;
	}

}
