/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.signbill;

/**
 *  	签收实体类
 * 
 * @auther swing.luo	
 */
public class SignBill {

	/**
	 * 签收扫描表主键
	 */
	private Integer signBillId;
	
	/**
	 *   租户id
	 */
	private Integer tenantId;
	
	/**
	 *  运单条码
	 */
	private String billCode;
	
	/**
	 *  签收人
	 */
	private String signName;
	
	/**
	 * 网点编号
	 */
	private String siteCode;
	
	/**
	 * 业务员编号
	 */
	private String staffCode;
	
	/**
	 * 创建时间
	 */
	private String createDate;
	
	/**
	 * 设备编号
	 */
	private String deviceNo;
	
	/**
	 *  路径
	 */
	private String photoGraph;
	
	/**
	 *  状态
	 * 
	 */
	private Integer status;
	

	/**
	 * 错误或成功信息
	 */
	private String comments;
	
	/**
	 * 用户名称
	 */
	private String userName;
	
	/**
	 * 网点名称
	 */
	private String siteName;
	
	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
	}


	public String getSiteName() {
		return siteName;
	}


	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}


	public Integer getSignBillId() {
		return signBillId;
	}


	public void setSignBillId(Integer signBillId) {
		this.signBillId = signBillId;
	}
	
	public String getComments() {
		return comments;
	}


	public void setComments(String comments) {
		this.comments = comments;
	}


	public Integer getTenantId() {
		return tenantId;
	}


	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}


	public String getBillCode() {
		return billCode;
	}


	public void setBillCode(String billCode) {
		this.billCode = billCode;
	}


	public String getSignName() {
		return signName;
	}


	public void setSignName(String signName) {
		this.signName = signName;
	}


	public String getSiteCode() {
		return siteCode;
	}


	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}


	public String getStaffCode() {
		return staffCode;
	}


	public void setStaffCode(String staffCode) {
		this.staffCode = staffCode;
	}


	public String getCreateDate() {
		return createDate;
	}


	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}


	public String getDeviceNo() {
		return deviceNo;
	}


	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}


	public String getPhotoGraph() {
		return photoGraph;
	}


	public void setPhotoGraph(String photoGraph) {
		this.photoGraph = photoGraph;
	}


	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((billCode == null) ? 0 : billCode.hashCode());
		result = prime * result
				+ ((siteCode == null) ? 0 : siteCode.hashCode());
		result = prime * result
				+ ((tenantId == null) ? 0 : tenantId.hashCode());
		return result;
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SignBill other = (SignBill) obj;
		if (billCode == null) {
			if (other.billCode != null)
				return false;
		} else if (!billCode.equals(other.billCode))
			return false;
		if (siteCode == null) {
			if (other.siteCode != null)
				return false;
		} else if (!siteCode.equals(other.siteCode))
			return false;
		if (tenantId == null) {
			if (other.tenantId != null)
				return false;
		} else if (!tenantId.equals(other.tenantId))
			return false;
		return true;
	}

	
}

