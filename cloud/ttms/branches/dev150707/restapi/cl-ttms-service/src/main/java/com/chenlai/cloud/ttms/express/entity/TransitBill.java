/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.express.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 扫描表实体
 * 
 * @author swing.luo
 */
public class TransitBill extends AbstractStaticEntity {

	private static final long serialVersionUID = 7217825151409786364L;

	private String transitBillId;

	private String staffCode;

	private String branchCode;

	private String operationTime;

	private String orderNo;

	private java.util.Date uploadTime;

	private String deviceNo;

	private Double weight;

	private Double volume;

	private String siteCode;

	private String customerCode;

	private String truckNo;

	private Integer status;

	private String scanType;

	private String photoGraph;

	private Integer tenantId;

	private String comments;

	private Double quantity;

	private Date operateTimeStart;

	private Date operateTimeEnd;

	private List<String> waybillNos;

	private Date operateTimeConvert;

	private Integer userId;

	private String customerName;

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
	 * 获取客户名称
	 *
	 * @return customerName 客户名称
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * 设置客户名称
	 *
	 * @param customerName 客户名称
	 */
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	/**
	 * 获取用户ID
	 *
	 * @return userId 用户ID
	 */
	public Integer getUserId() {
		return userId;
	}

	/**
	 * 设置用户ID
	 *
	 * @param userId 用户ID
	 */
	public void setUserId(Integer userId) {
		this.userId = userId;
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
	 * 获取 主键
	 *
	 * @return transitBillId 主键
	 */
	public String getTransitBillId() {
		return transitBillId;
	}

	/**
	 * 设置 主键
	 *
	 * @param transitBillId 主键
	 */
	public void setTransitBillId(String transitBillId) {
		this.transitBillId = transitBillId;
	}

	/**
	 * 获取 操作员编号
	 *
	 * @return staffCode 操作员编号
	 */
	public String getStaffCode() {
		return staffCode;
	}

	/**
	 * 设置 操作员编号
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
	 * 获取上传时间YYYYMMDD(24)hhmiss
	 *
	 * @return uploadTime 上传时间YYYYMMDD(24)hhmiss
	 */
	public java.util.Date getUploadTime() {
		return uploadTime;
	}

	/**
	 * 设置上传时间YYYYMMDD(24)hhmiss
	 *
	 * @param uploadTime 上传时间YYYYMMDD(24)hhmiss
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
	 * 获取重量
	 *
	 * @return weight 重量
	 */
	public Double getWeight() {
		return weight;
	}

	/**
	 * 设置重量
	 *
	 * @param weight 重量
	 */
	public void setWeight(Double weight) {
		this.weight = weight;
	}

	/**
	 * 获取体积
	 *
	 * @return volume 体积
	 */
	public Double getVolume() {
		return volume;
	}

	/**
	 * 设置体积
	 *
	 * @param volume 体积
	 */
	public void setVolume(Double volume) {
		this.volume = volume;
	}

	/**
	 * 获取网点编号：发车网点，目的网点，上一网点，下一网点
	 *
	 * @return siteCode 网点编号：发车网点，目的网点，上一网点，下一网点
	 */
	public String getSiteCode() {
		return siteCode;
	}

	/**
	 * 设置网点编号：发车网点，目的网点，上一网点，下一网点
	 *
	 * @param siteCode 网点编号：发车网点，目的网点，上一网点，下一网点
	 */
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	/**
	 * 获取1-提货客户，2-客户
	 *
	 * @return customerCode 1-提货客户，2-客户
	 */
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * 设置1-提货客户，2-客户
	 *
	 * @param customerCode 1-提货客户，2-客户
	 */
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	/**
	 * 获取1-车辆编号，2-送货员，3-问题件类型，4-留仓件类型
	 *
	 * @return truckNo 1-车辆编号，2-送货员，3-问题件类型，4-留仓件类型
	 */
	public String getTruckNo() {
		return truckNo;
	}

	/**
	 * 设置1-车辆编号，2-送货员，3-问题件类型，4-留仓件类型
	 *
	 * @param truckNo 1-车辆编号，2-送货员，3-问题件类型，4-留仓件类型
	 */
	public void setTruckNo(String truckNo) {
		this.truckNo = truckNo;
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
	 * 获取02接货，03收货，04卸车，05装车，06送货，07自提，08问题件，09库存件，10回单到件，11回单发件，12回单返还，13回单收件
	 *
	 * @return scanType 02接货，03收货，04卸车，05装车，06送货，07自提，08问题件，09库存件，10回单到件，11回单发件，12回单返还，13回单收件
	 */
	public String getScanType() {
		return scanType;
	}

	/**
	 * 设置02接货，03收货，04卸车，05装车，06送货，07自提，08问题件，09库存件，10回单到件，11回单发件，12回单返还，13回单收件
	 *
	 * @param scanType 02接货，03收货，04卸车，05装车，06送货，07自提，08问题件，09库存件，10回单到件，11回单发件，12回单返还，13回单收件
	 */
	public void setScanType(String scanType) {
		this.scanType = scanType;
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
	 * 获取数量
	 *
	 * @return quantity 数量
	 */
	public Double getQuantity() {
		return quantity;
	}

	/**
	 * 设置数量
	 *
	 * @param quantity 数量
	 */
	public void setQuantity(Double quantity) {
		this.quantity = quantity;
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
