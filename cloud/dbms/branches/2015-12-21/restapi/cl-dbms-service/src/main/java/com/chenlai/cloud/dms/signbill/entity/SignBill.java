/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.signbill.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * DMS签收件实体
 * 
 * @author infi.wang
 */
public class SignBill extends AbstractStaticEntity {

	private static final long serialVersionUID = -1150667535054013428L;

	private Integer tenantId;

	private String orderNo;

	private String signName;

	private String siteCode;

	private String staffCode;

	private String createDate;

	private String deviceNo;

	private String photograph;

	private int status;

	private String reason;

	private String comments;

	private Integer signBillId;

	private Integer signExplanationId;

	private String signExplanation;

	private Integer customerId;

	private String branchCode;

	private Date signDate;

	/**
	 * 获取签收时间
	 *
	 * @return signDate 签收时间
	 */
	public Date getSignDate() {
		return signDate;
	}

	/**
	 * 设置签收时间
	 *
	 * @param signDate 签收时间
	 */
	public void setSignDate(Date signDate) {
		this.signDate = signDate;
	}

	private Date operationDate;

	/**
	 * 获取操作时间
	 *
	 * @return operationDate 操作时间
	 */
	public Date getOperationDate() {
		return operationDate;
	}

	/**
	 * 设置操作时间
	 *
	 * @param operationDate 操作时间
	 */
	public void setOperationDate(Date operationDate) {
		this.operationDate = operationDate;
	}

	/**
	 * 获取签收单id
	 *
	 * @return signBillId 签收单id
	 */
	public Integer getSignBillId() {
		return signBillId;
	}

	/**
	 * 设置签收单id
	 *
	 * @param signBillId 签收单id
	 */
	public void setSignBillId(Integer signBillId) {
		this.signBillId = signBillId;
	}

	/**
	 * 获取签收说明id
	 *
	 * @return signExplanationId 签收说明id
	 */
	public Integer getSignExplanationId() {
		return signExplanationId;
	}

	/**
	 * 设置签收说明id
	 *
	 * @param signExplanationId 签收说明id
	 */
	public void setSignExplanationId(Integer signExplanationId) {
		this.signExplanationId = signExplanationId;
	}

	/**
	 * 获取说明内容
	 *
	 * @return signExplanation 说明内容
	 */
	public String getSignExplanation() {
		return signExplanation;
	}

	/**
	 * 设置说明内容
	 *
	 * @param signExplanation 说明内容
	 */
	public void setSignExplanation(String signExplanation) {
		this.signExplanation = signExplanation;
	}

	/**
	 * 获取客户id
	 *
	 * @return customerId 客户id
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 设置客户id
	 *
	 * @param customerId 客户id
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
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
	 * 获取公司编号
	 *
	 * @return tenantId 公司编号
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置公司编号
	 *
	 * @param tenantId 公司编号
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取订单编号
	 *
	 * @return orderNo 订单编号
	 */
	public String getOrderNo() {
		return orderNo;
	}

	/**
	 * 设置订单编号
	 *
	 * @param orderNo 订单编号
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 获取签收人
	 *
	 * @return signName 签收人
	 */
	public String getSignName() {
		return signName;
	}

	/**
	 * 设置签收人
	 *
	 * @param signName 签收人
	 */
	public void setSignName(String signName) {
		this.signName = signName;
	}

	/**
	 * 获取网点编号
	 *
	 * @return siteCode 网点编号
	 */
	public String getSiteCode() {
		return siteCode;
	}

	/**
	 * 设置网点编号
	 *
	 * @param siteCode 网点编号
	 */
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	/**
	 * 获取业务员编号
	 *
	 * @return staffCode 业务员编号
	 */
	public String getStaffCode() {
		return staffCode;
	}

	/**
	 * 设置业务员编号
	 *
	 * @param staffCode 业务员编号
	 */
	public void setStaffCode(String staffCode) {
		this.staffCode = staffCode;
	}

	/**
	 * 获取签收时间
	 *
	 * @return createDate 签收时间
	 */
	public String getCreateDate() {
		return createDate;
	}

	/**
	 * 设置签收时间
	 *
	 * @param createDate 签收时间
	 */
	public void setCreateDate(String createDate) {
		this.createDate = createDate;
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
	 * @return photograph 扫描类型
	 */
	public String getPhotograph() {
		return photograph;
	}

	/**
	 * 设置扫描类型
	 *
	 * @param photograph 扫描类型
	 */
	public void setPhotograph(String photograph) {
		this.photograph = photograph;
	}

	/**
	 * 获取上传状态如下
	 *
	 * @return status 上传状态如下
	 */
	public Integer getStatus() {
		return status;
	}

	/**
	 * 设置上传状态如下
	 *
	 * @param status 上传状态如下
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * 获取未送达原因
	 *
	 * @return reason 未送达原因
	 */
	public String getReason() {
		return reason;
	}

	/**
	 * 设置未送达原因
	 *
	 * @param reason 未送达原因
	 */
	public void setReason(String reason) {
		this.reason = reason;
	}

	/**
	 * 获取备注
	 *
	 * @return comments 备注
	 */
	public String getComments() {
		return comments;
	}

	/**
	 * 设置备注
	 *
	 * @param comments 备注
	 */
	public void setComments(String comments) {
		this.comments = comments;
	}
}
