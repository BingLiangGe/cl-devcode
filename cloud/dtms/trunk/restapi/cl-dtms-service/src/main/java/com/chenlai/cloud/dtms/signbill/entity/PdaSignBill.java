/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dtms.signbill.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 
 * 签收扫面表实体
 * 
 * @author arvin.yang
 *
 */
public class PdaSignBill extends AbstractStaticEntity{
	
	private static final long serialVersionUID = -1150667535054013428L;

	private Integer signbillId;
	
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

	/**
	 * 签收扫描表主键
	 * @return
	 */
	public Integer getSignbillId() {
		return signbillId;
	}

	/**
	 * 签收扫描表主键
	 * @return
	 */
	public void setSignbillId(Integer signbillId) {
		this.signbillId = signbillId;
	}

	/**
	 * 
	 * 公司编号
	 *
	 * @return
	 */
	public Integer getTenantId() {
		return tenantId;
	}
	/**
	 * 
	 * 公司编号
	 *
	 * @return
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}
	/**
	 * 订单编号
	 * @return
	 */
	public String getOrderNo() {
		return orderNo;
	}
	/**
	 * 订单编号
	 * @return
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 签收人
	 * @return
	 */
	public String getSignName() {
		return signName;
	}
	/**
	 * 签收人
	 * @return
	 */
	public void setSignName(String signName) {
		this.signName = signName;
	}

	/**
	 * 网点编号
	 * @return
	 */
	public String getSiteCode() {
		return siteCode;
	}
	/**
	 * 网点编号
	 * @return
	 */
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}
	
	/**
	 * 业务员编号
	 * @return
	 */
	public String getStaffCode() {
		return staffCode;
	}
	/**
	 * 业务员编号
	 * @return
	 */
	public void setStaffCode(String staffCode) {
		this.staffCode = staffCode;
	}
	/**
	 * 签收时间
	 * @return
	 */
	public String getCreateDate() {
		return createDate;
	}
	/**
	 * 签收时间
	 * @return
	 */
	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}
	/**
	 * deviceNo#SN码 #yp+deviceno 
	 * @return
	 */
	public String getDeviceNo() {
		return deviceNo;
	}
	/**
	 * deviceNo#SN码 #yp+deviceno 
	 * @return
	 */
	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}
	/**
	 * 扫描类型
	 * @return
	 */
	public String getPhotograph() {
		return photograph;
	}
	/**
	 * 扫描类型
	 * @return
	 */
	public void setPhotograph(String photograph) {
		this.photograph = photograph;
	}
	/**
	 * 上传状态如下：0：未上传；1：已上传2：上传出错；
	 * @return
	 */
	public int getStatus() {
		return status;
	}
	/**
	 * 上传状态如下：0：未上传；1：已上传2：上传出错；
	 * @return
	 */
	public void setStatus(int status) {
		this.status = status;
	}
	/**
	 * 未送达原因
	 * @return
	 */
	public String getReason() {
		return reason;
	}
	/**
	 * 未送达原因
	 * @return
	 */
	public void setReason(String reason) {
		this.reason = reason;
	}
	/**
	 * 备注
	 * @return
	 */
	public String getComments() {
		return comments;
	}
	/**
	 * 备注
	 * @return
	 */
	public void setComments(String comments) {
		this.comments = comments;
	}
}
