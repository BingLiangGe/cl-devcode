/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pdascan;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 扫描表实体
 * 
 * @author vincent.deng
 */
public class PdaBillScan extends AbstractStaticEntity {

	private static final long serialVersionUID = -5298363499137987491L;

	private String pdaBillScanId;

	private Integer tenantId;

	private String operator;

	private Date operateTime;

	private String branchCode;

	private Date uploadTime;

	private String billNo;

	private String deviceNo;

	private String scanType;

	private String preOrNextBranch;

	private String vehicleNo;

	private String remark;

	private Integer photoGraph;

	/**
	 * 获取主键
	 *
	 * @return pdaBillScanId 主键
	 */
	public String getPdaBillScanId() {
		return pdaBillScanId;
	}

	/**
	 * 设置主键
	 *
	 * @param pdaBillScanId 主键
	 */
	public void setPdaBillScanId(String pdaBillScanId) {
		this.pdaBillScanId = pdaBillScanId;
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

	/**
	 * 获取操作网点
	 *
	 * @return branchCode 操作网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置操作网点
	 *
	 * @param branchCode 操作网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取上传时间
	 *
	 * @return uploadTime 上传时间
	 */
	public Date getUploadTime() {
		return uploadTime;
	}

	/**
	 * 设置上传时间
	 *
	 * @param uploadTime 上传时间
	 */
	public void setUploadTime(Date uploadTime) {
		this.uploadTime = uploadTime;
	}

	/**
	 * 获取运单条码
	 *
	 * @return billNo 运单条码
	 */
	public String getBillNo() {
		return billNo;
	}

	/**
	 * 设置运单条码
	 *
	 * @param billNo 运单条码
	 */
	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	/**
	 * 获取SN码
	 *
	 * @return deviceNo SN码
	 */
	public String getDeviceNo() {
		return deviceNo;
	}

	/**
	 * 设置SN码
	 *
	 * @param deviceNo SN码
	 */
	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}

	/**
	 * 获取扫描类型
	 *
	 * @return scanType 扫描类型
	 */
	public String getScanType() {
		return scanType;
	}

	/**
	 * 设置扫描类型
	 *
	 * @param scanType 扫描类型
	 */
	public void setScanType(String scanType) {
		this.scanType = scanType;
	}

	/**
	 * 获取上一站下一站
	 *
	 * @return preOrNextBranch 上一站下一站
	 */
	public String getPreOrNextBranch() {
		return preOrNextBranch;
	}

	/**
	 * 设置上一站下一站
	 *
	 * @param preOrNextBranch 上一站下一站
	 */
	public void setPreOrNextBranch(String preOrNextBranch) {
		this.preOrNextBranch = preOrNextBranch;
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
	 * 获取已拍照
	 *
	 * @return photoGraph 已拍照
	 */
	public Integer getPhotoGraph() {
		return photoGraph;
	}

	/**
	 * 设置已拍照
	 *
	 * @param photoGraph 已拍照
	 */
	public void setPhotoGraph(Integer photoGraph) {
		this.photoGraph = photoGraph;
	}
}
