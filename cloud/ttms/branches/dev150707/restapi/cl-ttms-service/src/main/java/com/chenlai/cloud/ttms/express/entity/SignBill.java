/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.express.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 签收件扫描
 * 
 * @author swing.luo
 */
public class SignBill extends AbstractStaticEntity {

	private static final long serialVersionUID = 3433764031688333065L;

	private Integer signBillId;

	private String staffCode;

	private String branchCode;

	private String operationTime;

	private String orderNo;

	private String signedPeople;

	private Double realCollectAmount;

	private Double realGoodsPayment;

	private String collectDifference;

	private String paymentDifference;

	private java.util.Date uploadTime;

	private String deviceNo;

	private Integer status;

	private String photoGraph;

	private Integer tenantId;

	private String comments;

	private String troubleTypeName;

	private Date operateTimeStart;

	private Date operateTimeEnd;

	private List<String> waybillNos;

	private Date operateTimeConvert;

	private String scanType;

	private String innerCode;
	
	private List<String> branchCodes;

	/**
	 * 获取内部编码
	 *
	 * @return innerCode 内部编码
	 */
	public String getInnerCode() {
		return innerCode;
	}

	/**
	 * 设置内部编码
	 *
	 * @param innerCode 内部编码
	 */
	public void setInnerCode(String innerCode) {
		this.innerCode = innerCode;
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
	 * 获取操作时间（时间格式）
	 *
	 * @return operateTimeConvert 操作时间（时间格式）
	 */
	public Date getOperateTimeConvert() {
		return operateTimeConvert;
	}

	/**
	 * 设置操作时间（时间格式）
	 *
	 * @param operateTimeConvert 操作时间（时间格式）
	 */
	public void setOperateTimeConvert(Date operateTimeConvert) {
		this.operateTimeConvert = operateTimeConvert;
	}

	/**
	 * 获取操作开始日期
	 *
	 * @return operateTimeStart 操作开始日期
	 */
	public Date getOperateTimeStart() {
		return operateTimeStart;
	}

	/**
	 * 设置操作开始日期
	 *
	 * @param operateTimeStart 操作开始日期
	 */
	public void setOperateTimeStart(Date operateTimeStart) {
		this.operateTimeStart = operateTimeStart;
	}

	/**
	 * 获取操作结束日期
	 *
	 * @return operateTimeEnd 操作结束日期
	 */
	public Date getOperateTimeEnd() {
		return operateTimeEnd;
	}

	/**
	 * 设置操作结束日期
	 *
	 * @param operateTimeEnd 操作结束日期
	 */
	public void setOperateTimeEnd(Date operateTimeEnd) {
		this.operateTimeEnd = operateTimeEnd;
	}

	/**
	 * 获取运单号批量
	 *
	 * @return waybillNos 运单号批量
	 */
	public List<String> getWaybillNos() {
		return waybillNos;
	}

	/**
	 * 设置运单号批量
	 *
	 * @param waybillNos 运单号批量
	 */
	public void setWaybillNos(List<String> waybillNos) {
		this.waybillNos = waybillNos;
	}

	/**
	 * 获取主键
	 *
	 * @return signBillId 主键
	 */
	public Integer getSignBillId() {
		return signBillId;
	}

	/**
	 * 设置主键
	 *
	 * @param signBillId 主键
	 */
	public void setSignBillId(Integer signBillId) {
		this.signBillId = signBillId;
	}

	/**
	 * 获取操作员编号
	 *
	 * @return staffCode 操作员编号
	 */
	public String getStaffCode() {
		return staffCode;
	}

	/**
	 * 设置操作员编号
	 *
	 * @param staffCode 操作员编号
	 */
	public void setStaffCode(String staffCode) {
		this.staffCode = staffCode;
	}

	/**
	 * 获取网点编号
	 *
	 * @return branchCode 网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置网点编号
	 *
	 * @param branchCode 网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取[operationTime]
	 *
	 * @return operationTime [operationTime]
	 */
	public String getOperationTime() {
		return operationTime;
	}

	/**
	 * 设置[operationTime]
	 * 
	 * @param operationTime [operationTime]
	 */
	public void setOperationTime(String operationTime) {
		this.operationTime = operationTime;
	}

	/**
	 * 获取单号
	 *
	 * @return orderNo 单号
	 */
	public String getOrderNo() {
		return orderNo;
	}

	/**
	 * 设置单号
	 *
	 * @param orderNo 单号
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 获取签收人
	 *
	 * @return signedPeople 签收人
	 */
	public String getSignedPeople() {
		return signedPeople;
	}

	/**
	 * 设置签收人
	 *
	 * @param signedPeople 签收人
	 */
	public void setSignedPeople(String signedPeople) {
		this.signedPeople = signedPeople;
	}

	/**
	 * 获取实收到付款
	 *
	 * @return realCollectAmount 实收到付款
	 */
	public Double getRealCollectAmount() {
		return realCollectAmount;
	}

	/**
	 * 设置实收到付款
	 *
	 * @param realCollectAmount 实收到付款
	 */
	public void setRealCollectAmount(Double realCollectAmount) {
		this.realCollectAmount = realCollectAmount;
	}

	/**
	 * 获取实收代收货款
	 *
	 * @return realGoodsPayment 实收代收货款
	 */
	public Double getRealGoodsPayment() {
		return realGoodsPayment;
	}

	/**
	 * 设置实收代收货款
	 *
	 * @param realGoodsPayment 实收代收货款
	 */
	public void setRealGoodsPayment(Double realGoodsPayment) {
		this.realGoodsPayment = realGoodsPayment;
	}

	/**
	 * 获取到付款差异说明
	 *
	 * @return collectDifference 到付款差异说明
	 */
	public String getCollectDifference() {
		return collectDifference;
	}

	/**
	 * 设置到付款差异说明
	 *
	 * @param collectDifference 到付款差异说明
	 */
	public void setCollectDifference(String collectDifference) {
		this.collectDifference = collectDifference;
	}

	/**
	 * 获取代收款差异说明
	 *
	 * @return paymentDifference 代收款差异说明
	 */
	public String getPaymentDifference() {
		return paymentDifference;
	}

	/**
	 * 设置代收款差异说明
	 *
	 * @param paymentDifference 代收款差异说明
	 */
	public void setPaymentDifference(String paymentDifference) {
		this.paymentDifference = paymentDifference;
	}

	/**
	 * 获取上传时间 格式：YYYYMMDD(24)hhmiss
	 *
	 * @return uploadTime 上传时间 格式：YYYYMMDD(24)hhmiss
	 */
	public java.util.Date getUploadTime() {
		return uploadTime;
	}

	/**
	 * 设置上传时间 格式：YYYYMMDD(24)hhmiss
	 *
	 * @param uploadTime 上传时间 格式：YYYYMMDD(24)hhmiss
	 */
	public void setUploadTime(java.util.Date uploadTime) {
		this.uploadTime = uploadTime;
	}

	/**
	 * 获取PDA编号
	 *
	 * @return deviceNo PDA编号
	 */
	public String getDeviceNo() {
		return deviceNo;
	}

	/**
	 * 设置PDA编号
	 *
	 * @param deviceNo PDA编号
	 */
	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}

	/**
	 * 获取上传状态如下： 0：未上传； 1：已上传 2：上传出错
	 *
	 * @return status 上传状态如下： 0：未上传； 1：已上传 2：上传出错
	 */
	public Integer getStatus() {
		return status;
	}

	/**
	 * 设置上传状态如下： 0：未上传； 1：已上传 2：上传出错
	 *
	 * @param status 上传状态如下： 0：未上传； 1：已上传 2：上传出错
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * 获取是否拍照 1=已拍照，0=未拍照
	 *
	 * @return photoGraph 是否拍照 1=已拍照，0=未拍照
	 */
	public String getPhotoGraph() {
		return photoGraph;
	}

	/**
	 * 设置是否拍照 1=已拍照，0=未拍照
	 *
	 * @param photoGraph 是否拍照 1=已拍照，0=未拍照
	 */
	public void setPhotoGraph(String photoGraph) {
		this.photoGraph = photoGraph;
	}

	/**
	 * 
	 * 获取租户id
	 *
	 * @return tenantId 租户id
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 
	 * 设置租户id
	 *
	 * @param tenantId 租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 
	 * 获取 备注
	 *
	 * @return comments 备注
	 */
	public String getComments() {
		return comments;
	}

	/**
	 * 
	 * 设置备注
	 *
	 * @param comments 备注
	 */
	public void setComments(String comments) {
		this.comments = comments;
	}

	/**
	 * 获取问题件类型名称
	 *
	 * @return troubleTypeName 问题件类型名称
	 */
	public String getTroubleTypeName() {
		return troubleTypeName;
	}

	/**
	 * 设置问题件类型名称
	 *
	 * @param troubleTypeName 问题件类型名称
	 */
	public void setTroubleTypeName(String troubleTypeName) {
		this.troubleTypeName = troubleTypeName;
	}
	
	/**
	 * 查询条件限定两种branchCode
	 * 
	 * @return branchCodes 查询限定网点
	 */
	public List<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置 查询条件限定两种branchCode
	 * @param branchCodes 查询限定网点
	 */
	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}
}
