/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pdascan;

import java.util.Date;

/**
 * 签收件扫描
 * 
 * @author vincent.deng
 */
public class PdaSignScan {

	private Integer tenantId;

	private String waybillNo;

	private String branchCode;

	private String operator;

	private java.util.Date operateTime;

	private String signedPeople;

	private Double realCollectAmount;

	private Double realGoodsPayment;

	private String collectDifference;

	private String paymentDifference;

	private Date uploadTime;

	private String deviceNo;

	private Integer photoGraph;

	private Integer pdaSignScanId;

	private String signremark;

	private String remark;

	/**
	 * 获取签收说明
	 *
	 * @return signremark 签收说明
	 */
	public String getSignremark() {
		return signremark;
	}

	/**
	 * 设置签收说明
	 *
	 * @param signremark 签收说明
	 */
	public void setSignremark(String signremark) {
		this.signremark = signremark;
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
	 * 获取 租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置 租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取 运单编号
	 *
	 * @return waybillNo 运单编号
	 */
	public String getWaybillNo() {
		return waybillNo;
	}

	/**
	 * 设置 运单编号
	 *
	 * @param waybillNo 运单编号
	 */
	public void setWaybillNo(String waybillNo) {
		this.waybillNo = waybillNo;
	}

	/**
	 * 获取 网点编号
	 *
	 * @return branchCode 网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置 网点编号
	 *
	 * @param branchCode 网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取 操作人
	 *
	 * @return operator 操作人
	 */
	public String getOperator() {
		return operator;
	}

	/**
	 * 设置 操作人
	 *
	 * @param operator 操作人
	 */
	public void setOperator(String operator) {
		this.operator = operator;
	}

	/**
	 * 获取 操作时间
	 *
	 * @return operateTime 操作时间
	 */
	public java.util.Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置 操作时间
	 *
	 * @param operateTime 操作时间
	 */
	public void setOperateTime(java.util.Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 获取 签收人
	 *
	 * @return signedPeople 签收人
	 */
	public String getSignedPeople() {
		return signedPeople;
	}

	/**
	 * 设置 签收人
	 *
	 * @param signedPeople 签收人
	 */
	public void setSignedPeople(String signedPeople) {
		this.signedPeople = signedPeople;
	}

	/**
	 * 获取 实收到付款
	 *
	 * @return realCollectAmount 实收到付款
	 */
	public Double getRealCollectAmount() {
		return realCollectAmount;
	}

	/**
	 * 设置 实收到付款
	 *
	 * @param realCollectAmount 实收到付款
	 */
	public void setRealCollectAmount(Double realCollectAmount) {
		this.realCollectAmount = realCollectAmount;
	}

	/**
	 * 获取 实收代收货款
	 *
	 * @return realGoodsPayment 实收代收货款
	 */
	public Double getRealGoodsPayment() {
		return realGoodsPayment;
	}

	/**
	 * 设置 实收代收货款
	 *
	 * @param realGoodsPayment 实收代收货款
	 */
	public void setRealGoodsPayment(Double realGoodsPayment) {
		this.realGoodsPayment = realGoodsPayment;
	}

	/**
	 * 获取 到付款差异说明
	 *
	 * @return collectDifference 到付款差异说明
	 */
	public String getCollectDifference() {
		return collectDifference;
	}

	/**
	 * 设置 到付款差异说明
	 *
	 * @param collectDifference 到付款差异说明
	 */
	public void setCollectDifference(String collectDifference) {
		this.collectDifference = collectDifference;
	}

	/**
	 * 获取代收货款差异说明
	 *
	 * @return paymentDifference 代收货款差异说明
	 */
	public String getPaymentDifference() {
		return paymentDifference;
	}

	/**
	 * 设置代收货款差异说明
	 *
	 * @param paymentDifference 代收货款差异说明
	 */
	public void setPaymentDifference(String paymentDifference) {
		this.paymentDifference = paymentDifference;
	}

	/**
	 * 获取更新时间
	 *
	 * @return uploadTime 更新时间
	 */
	public java.util.Date getUploadTime() {
		return uploadTime;
	}

	/**
	 * 设置更新时间
	 *
	 * @param uploadTime 更新时间
	 */
	public void setUploadTime(java.util.Date uploadTime) {
		this.uploadTime = uploadTime;
	}

	/**
	 * 获取设备编号
	 *
	 * @return deviceNo 设备编号
	 */
	public String getDeviceNo() {
		return deviceNo;
	}

	/**
	 * 设置设备编号
	 *
	 * @param deviceNo 设备编号
	 */
	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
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

	/**
	 * 获取主键
	 *
	 * @return pdaSignScanId 主键
	 */
	public Integer getPdaSignScanId() {
		return pdaSignScanId;
	}

	/**
	 * 设置主键
	 *
	 * @param pdaSignScanId 主键
	 */
	public void setPdaSignScanId(Integer pdaSignScanId) {
		this.pdaSignScanId = pdaSignScanId;
	}
}
