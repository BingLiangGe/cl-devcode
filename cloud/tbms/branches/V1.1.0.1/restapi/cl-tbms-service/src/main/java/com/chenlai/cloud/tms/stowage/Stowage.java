/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage;

import java.util.List;

import org.joda.time.DateTime;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 配载单实体类（动态实体）
 * 
 * @author infi.wang
 */
public class Stowage extends DynamicEntity {

	private static final long serialVersionUID = 4198155871502926047L;

	public Stowage() {
		super();
	}

	public Stowage(IDynamicEntity entity) {
		super(entity);
	}

	/**
	 * 获取 配载货物明细
	 *
	 * @return getValue("stowageDetails 配载货物明细
	 */
	public Integer getstowageDetails() {
		return getValue("stowageDetails");
	}

	/**
	 * 设置配载货物明细
	 * 
	 * @param stowageDetails 配载货物明细
	 */
	public void setstowageDetails(Integer stowageDetails) {
		this.setValue("stowageDetails", stowageDetails);
	}

	/**
	 * 获取 租户ID
	 *
	 * @return getValue("tenantId 租户ID
	 */
	public Integer getTenantId() {
		return getValue("tenantId");
	}

	/**
	 * 设置租户ID
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.setValue("tenantId", tenantId);
	}

	/**
	 * 获取配载单号
	 *
	 * @return getValue("stowageNo 配载单号
	 */
	public String getStowageNo() {
		return getValue("stowageNo");
	}

	/**
	 * 设置配载单号
	 * 
	 * @param stowageNo 配载单号
	 */
	public void setStowageNo(String stowageNo) {
		this.setValue("stowageNo", stowageNo);
	}
	
	/**
	 * 获取车辆编号
	 *
	 * @return getValue("truckNo 车辆编号
	 */
	public String getTruckNo() {
		return getValue("truckNo");
	}

	/**
	 * 设置车辆编号
	 * 
	 * @param truckNo 车辆编号
	 */
	public void setTruckNo(String truckNo) {
		this.setValue("truckNo", truckNo);
	}

	/**
	 * 获取预配载单号
	 *
	 * @return getValue("preStowageNo 预配载单号
	 */
	public String getPreStowageNo() {
		return getValue("preStowageNo");
	}

	/**
	 * 设置预配载单号
	 * 
	 * @param preStowageNo 预配载单号
	 */
	public void setPreStowageNo(String preStowageNo) {
		this.setValue("preStowageNo", preStowageNo);
	}

	/**
	 * 获取配载单类型。1：配载确认，2事后配载
	 *
	 * @return getValue("stowageType 配载单类型。1：配载确认，2事后配载
	 */
	public Integer getStowageType() {
		return getValue("stowageType");
	}

	/**
	 * 设置配载单类型。1：配载确认，2事后配载
	 * 
	 * @param stowageType 配载单类型。1：配载确认，2事后配载
	 */
	public void setStowageType(Integer stowageType) {
		this.setValue("stowageType", stowageType);
	}

	/**
	 * 获取作业类型：1-干线； 2-短驳
	 *
	 * @return getValue("jobType 作业类型：1-干线； 2-短驳
	 */
	public Integer getJobType() {
		return getValue("jobType");
	}

	/**
	 * 设置作业类型：1-干线； 2-短驳
	 * 
	 * @param jobType 作业类型：1-干线； 2-短驳
	 */
	public void setJobType(Integer jobType) {
		this.setValue("jobType", jobType);
	}

	/**
	 * 获取运输作业编号
	 *
	 * @return getValue("transPortJobNo 运输作业编号
	 */
	public String getTransPortJobNo() {
		return getValue("transPortJobNo");
	}

	/**
	 * 设置运输作业编号
	 * 
	 * @param transPortJobNo 运输作业编号
	 */
	public void setTransPortJobNo(String transPortJobNo) {
		this.setValue("transPortJobNo", transPortJobNo);
	}

	/**
	 * 获取预到时间
	 *
	 * @return eta 预到时间
	 */
	public DateTime getEta() {
		return getValue("eta");
	}

	/**
	 * 设置预到时间
	 *
	 * @param eta 预到时间
	 */
	public void setEta(DateTime eta) {
		this.setValue("eta", eta);
	}

	/**
	 * 获取发车时间
	 *
	 * @return etd 发车时间
	 */
	public DateTime getEtd() {
		return getValue("etd");
	}

	/**
	 * 设置发车时间
	 *
	 * @param etd 发车时间
	 */
	public void setEtd(DateTime etd) {
		this.setValue("etd", etd);
	}

	/**
	 * 获取发车网点
	 *
	 * @return getValue("depatureBranch 发车网点
	 */
	public String getDepatureBranch() {
		return getValue("depatureBranch");
	}

	/**
	 * 设置发车网点
	 * 
	 * @param depatureBranch 发车网点
	 */
	public void setDepatureBranch(String depatureBranch) {
		this.setValue("depatureBranch", depatureBranch);
	}

	/**
	 * 获取途经网点
	 *
	 * @return getValue("viaBranch 途经网点
	 */
	public String getViaBranch() {
		return getValue("viaBranch");
	}

	/**
	 * 设置途经网点
	 * 
	 * @param viaBranch 途经网点
	 */
	public void setViaBranch(String viaBranch) {
		this.setValue("viaBranch", viaBranch);
	}

	/**
	 * 获取目的网点
	 *
	 * @return getValue("targetBranch 目的网点
	 */
	public String getTargetBranch() {
		return getValue("targetBranch");
	}

	/**
	 * 设置目的网点
	 * 
	 * @param targetBranch 目的网点
	 */
	public void setTargetBranch(String targetBranch) {
		this.setValue("targetBranch", targetBranch);
	}

	/**
	 * 获取车辆供应商ID
	 *
	 * @return getValue("vehicleSupplierId 车辆供应商ID
	 */
	public Integer getVehicleSupplierId() {
		return getValue("vehicleSupplierId");
	}

	/**
	 * 设置车辆供应商ID
	 * 
	 * @param vehicleSupplierId 车辆供应商ID
	 */
	public void setVehicleSupplierId(Integer vehicleSupplierId) {
		this.setValue("vehicleSupplierId", vehicleSupplierId);
	}

	/**
	 * 获取车辆供应商名称
	 *
	 * @return getValue("vehicleSupplier 车辆供应商名称
	 */
	public String getVehicleSupplier() {
		return getValue("vehicleSupplier");
	}

	/**
	 * 设置车辆供应商名称
	 * 
	 * @param vehicleSupplier 车辆供应商名称
	 */
	public void setVehicleSupplier(String vehicleSupplier) {
		this.setValue("vehicleSupplier", vehicleSupplier);
	}

	/**
	 * 获取联系人
	 *
	 * @return getValue("contactor 联系人
	 */
	public String getContactor() {
		return getValue("contactor");
	}

	/**
	 * 设置联系人
	 * 
	 * @param contactor 联系人
	 */
	public void setContactor(String contactor) {
		this.setValue("contactor", contactor);
	}

	/**
	 * 获取联系电话
	 *
	 * @return getValue("tel 联系电话
	 */
	public String getTel() {
		return getValue("tel");
	}

	/**
	 * 设置联系电话
	 * 
	 * @param tel 联系电话
	 */
	public void setTel(String tel) {
		this.setValue("tel", tel);
	}

	/**
	 * 获取车牌号
	 *
	 * @return getValue("vehicleNo 车牌号
	 */
	public String getVehicleNo() {
		return getValue("vehicleNo");
	}

	/**
	 * 设置车牌号
	 * 
	 * @param vehicleNo 车牌号
	 */
	public void setVehicleNo(String vehicleNo) {
		this.setValue("vehicleNo", vehicleNo);
	}

	/**
	 * 获取行驶证号
	 *
	 * @return getValue("vehicleLicense 行驶证号
	 */
	public String getVehicleLicense() {
		return getValue("vehicleLicense");
	}

	/**
	 * 设置行驶证号
	 * 
	 * @param vehicleLicense 行驶证号
	 */
	public void setVehicleLicense(String vehicleLicense) {
		this.setValue("vehicleLicense", vehicleLicense);
	}

	/**
	 * 获取行驶证附件
	 *
	 * @return getValue("vehicleLicenseAttach 行驶证附件
	 */
	public String getVehicleLicenseAttach() {
		return getValue("vehicleLicenseAttach");
	}

	/**
	 * 设置行驶证附件
	 * 
	 * @param vehicleLicenseAttach 行驶证附件
	 */
	public void setVehicleLicenseAttach(String vehicleLicenseAttach) {
		this.setValue("vehicleLicenseAttach", vehicleLicenseAttach);
	}

	/**
	 * 获取司机
	 *
	 * @return getValue("driver 司机
	 */
	public String getDriver() {
		return getValue("driver");
	}

	/**
	 * 设置司机
	 * 
	 * @param driver 司机
	 */
	public void setDriver(String driver) {
		this.setValue("driver", driver);
	}

	/**
	 * 获取驾照号
	 *
	 * @return getValue("drivingLicense 驾照号
	 */
	public String getDrivingLicense() {
		return getValue("drivingLicense");
	}

	/**
	 * 设置驾照号
	 * 
	 * @param drivingLicense 驾照号
	 */
	public void setDrivingLicense(String drivingLicense) {
		this.setValue("drivingLicense", drivingLicense);
	}

	/**
	 * 获取驾照附件
	 *
	 * @return getValue("drivingLicenseAttach 驾照附件
	 */
	public String getDrivingLicenseAttach() {
		return getValue("drivingLicenseAttach");
	}

	/**
	 * 设置驾照附件
	 * 
	 * @param drivingLicenseAttach 驾照附件
	 */
	public void setDrivingLicenseAttach(String drivingLicenseAttach) {
		this.setValue("drivingLicenseAttach", drivingLicenseAttach);
	}

	/**
	 * 获取操作网点编号
	 *
	 * @return getValue("branchCode 操作网点编号
	 */
	public String getBranchCode() {
		return getValue("branchCode");
	}

	/**
	 * 设置操作网点编号
	 * 
	 * @param branchCode 操作网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.setValue("branchCode", branchCode);
	}

	/**
	 * 获取备注
	 *
	 * @return getValue("remark 备注
	 */
	public String getRemark() {
		return getValue("remark");
	}

	/**
	 * 设置备注
	 * 
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.setValue("remark", remark);
	}

	/**
	 * 获取创建人
	 *
	 * @return getValue("creator 创建人
	 */
	public Integer getCreator() {
		return getValue("creator");
	}

	/**
	 * 设置创建人
	 * 
	 * @param creator 创建人
	 */
	public void setCreator(Integer creator) {
		this.setValue("creator", creator);
	}

	/**
	 * 获取创建时间
	 *
	 * @return getValue("createTime 创建时间
	 */
	public DateTime getCreateTime() {
		return getValue("createTime");
	}

	/**
	 * 设置创建时间
	 * 
	 * @param createTime 创建时间
	 */
	public void setCreateTime(DateTime createTime) {
		this.setValue("createTime", createTime);
	}

	/**
	 * 获取配载费用列表
	 *
	 * @return getValue("feeDetail 配载费用列表
	 */
	/*
	 * infi.wang 20150313 暂时屏蔽 public List<StowageFee> getFeeDetail() { return getValue("feeDetail"); }
	 *//**
	 * 设置配载费用列表
	 * 
	 * @param feeDetail 配载费用列表
	 */
	/*
	 * public void setFeeDetail(List<StowageFee> feeDetail) { this.setValue("feeDetail", feeDetail); }
	 */
	/*
	 * feeDetails routeDetails stowageSubDetails
	 */

	/**
	 * 获取配载费用明细
	 *
	 * @return feeDetails 配载费用明细
	 */
	public List<IDynamicEntity> getFeeDetails() {
		return getValue("feeDetails");
	}

	/**
	 * 设置配载费用明细
	 *
	 * @param feeDetails 配载费用明细
	 */
	public void setFeeDetails(List<IDynamicEntity> feeDetails) {
		this.setValue("feeDetails", feeDetails);
	}

	/**
	 * 获取配载线路明细
	 *
	 * @return routeDetails 配载线路明细
	 */
	public List<IDynamicEntity> getRouteDetails() {
		return getValue("routeDetails");
	}

	/**
	 * 设置配载线路明细
	 *
	 * @param routeDetails 配载线路明细
	 */
	public void setRouteDetails(List<IDynamicEntity> routeDetails) {
		this.setValue("routeDetails", routeDetails);
	}

	/**
	 * 获取配载货物明细
	 *
	 * @return stowageSubDetails 配载货物明细
	 */
	public List<IDynamicEntity> getStowageSubDetails() {
		return getValue("stowageSubDetails");
	}

	/**
	 * 设置配载货物明细
	 *
	 * @param stowageSubDetails 配载货物明细
	 */
	public void setStowageSubDetails(List<IDynamicEntity> stowageSubDetails) {
		this.setValue("stowageSubDetails", stowageSubDetails);
	}

	/**
	 * 获取装车图案附件
	 *
	 * @return loadingMapAttach 装车图案附件
	 */
	public String getLoadingMapAttach() {
		return getValue("loadingMapAttach");
	}

	/**
	 * 设置装车图案附件
	 *
	 * @param loadingMapAttach 装车图案附件
	 */
	public void setLoadingMapAttach(String loadingMapAttach) {
		this.setValue("loadingMapAttach", loadingMapAttach);
	}

	/**
	 * 获取装车图案附件名称
	 *
	 * @return loadingMapName 装车图案附件名称
	 */
	public String getLoadingMapName() {
		return getValue("loadingMapName");
	}

	/**
	 * 设置装车图案附件
	 *
	 * @param loadingMapAttach 装车图案附件名称
	 */
	public void setLoadingMapName(String loadingMapName) {
		this.setValue("loadingMapName", loadingMapName);
	}
}
