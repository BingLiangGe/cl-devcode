/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.transitbill;

import java.util.Date;

/**
 * 扫描表实体
 * 
 * @auther infi.wang
 */
public class TransitBill {

	/**
	 * 扫描流水号
	 */
	private Integer transitBillId;

	/**
	 * 公司编号
	 */
	private Integer tenantId;

	/**
	 * 操作日期
	 */
	private Date operationDate;

	/**
	 * 网点编号
	 */
	private String siteCode;

	/**
	 * 扫描人员编号
	 */
	private String siteOperator;

	/**
	 * 日期时间
	 */
	private Date scanDate;

	/**
	 * SN码
	 */
	private String deviceNo;

	/**
	 * 扫描类型
	 */
	private String scanType;

	/**
	 * 上一站下一站
	 */
	private String preOrNextStation;

	/**
	 * 运单条码
	 */
	private String billCode;

	/**
	 * 运输方式
	 */
	private String transitMode;

	/**
	 * 班次
	 */
	private String classType;

	/**
	 * 目的地编号
	 */
	private String destinationCode;

	/**
	 * 重量
	 */
	private Double weight;

	/**
	 * 件数
	 */
	private Integer quantity;

	/**
	 * 物品类别
	 */
	private String goodsType;

	/**
	 * 快件类型
	 */
	private String emsType;

	/**
	 * 代收款
	 */
	private String agencyFund;

	/**
	 * 货单标识
	 */
	private String orderReceipt;

	/**
	 * 备注
	 */
	private String comments;

	/**
	 * 已拍照
	 */
	private Integer photograph;

	/**
	 * 上传状态
	 */
	private Integer status;

	/**
	 * 用户名称
	 */
	private String userName;

	/**
	 * 网点名称
	 */
	private String siteName;

	/**
	 * 信丰的序列号ID
	 */
	private String seqId;

	/**
	 * 收派业务员编号
	 */
	private String sendMan;

	/**
	 * 录入时间
	 */
	private Date enterTime;

	/**
	 * 录入人编号
	 */
	private String enterUser;

	/**
	 * 是否为电子称扫描，1：是，0：否
	 */
	private Integer isElect;

	/**
	 * 所属中心
	 */
	private String centerId;

	/**
	 * 本次重量
	 */
	private Double eWeight;

	/**
	 * 留仓子类
	 */
	private String lcType;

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

	public Integer getTransitBillId() {
		return transitBillId;
	}

	public void setTransitBillId(Integer transitBillId) {
		this.transitBillId = transitBillId;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public Date getOperationDate() {
		return operationDate;
	}

	public void setOperationDate(Date operationDate) {
		this.operationDate = operationDate;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public String getSiteOperator() {
		return siteOperator;
	}

	public void setSiteOperator(String siteOperator) {
		this.siteOperator = siteOperator;
	}

	public Date getScanDate() {
		return scanDate;
	}

	public void setScanDate(Date scanDate) {
		this.scanDate = scanDate;
	}

	public String getDeviceNo() {
		return deviceNo;
	}

	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}

	public String getScanType() {
		return scanType;
	}

	public void setScanType(String scanType) {
		this.scanType = scanType;
	}

	public String getPreOrNextStation() {
		return preOrNextStation;
	}

	public void setPreOrNextStation(String preOrNextStation) {
		this.preOrNextStation = preOrNextStation;
	}

	public String getBillCode() {
		return billCode;
	}

	public void setBillCode(String billCode) {
		this.billCode = billCode;
	}

	public String getTransitMode() {
		return transitMode;
	}

	public void setTransitMode(String transitMode) {
		this.transitMode = transitMode;
	}

	public String getClassType() {
		return classType;
	}

	public void setClassType(String classType) {
		this.classType = classType;
	}

	public String getDestinationCode() {
		return destinationCode;
	}

	public void setDestinationCode(String destinationCode) {
		this.destinationCode = destinationCode;
	}

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public String getGoodsType() {
		return goodsType;
	}

	public void setGoodsType(String goodsType) {
		this.goodsType = goodsType;
	}

	public String getEmsType() {
		return emsType;
	}

	public void setEmsType(String emsType) {
		this.emsType = emsType;
	}

	public String getAgencyFund() {
		return agencyFund;
	}

	public void setAgencyFund(String agencyFund) {
		this.agencyFund = agencyFund;
	}

	public String getOrderReceipt() {
		return orderReceipt;
	}

	public void setOrderReceipt(String orderReceipt) {
		this.orderReceipt = orderReceipt;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Integer getPhotograph() {
		return photograph;
	}

	public void setPhotograph(Integer photograph) {
		this.photograph = photograph;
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
		result = prime * result + ((billCode == null) ? 0 : billCode.hashCode());
		result = prime * result + ((destinationCode == null) ? 0 : destinationCode.hashCode());
		result = prime * result + ((preOrNextStation == null) ? 0 : preOrNextStation.hashCode());
		result = prime * result + ((scanDate == null) ? 0 : scanDate.hashCode());
		result = prime * result + ((siteOperator == null) ? 0 : siteOperator.hashCode());
		result = prime * result + ((tenantId == null) ? 0 : tenantId.hashCode());
		return result;
	}

	public String getSeqId() {
		return seqId;
	}

	public void setSeqId(String seqId) {
		this.seqId = seqId;
	}

	public String getSendMan() {
		return sendMan;
	}

	public void setSendMan(String sendMan) {
		this.sendMan = sendMan;
	}

	public Date getEnterTime() {
		return enterTime;
	}

	public void setEnterTime(Date enterTime) {
		this.enterTime = enterTime;
	}

	public String getEnterUser() {
		return enterUser;
	}

	public void setEnterUser(String enterUser) {
		this.enterUser = enterUser;
	}

	public Integer getIsElect() {
		return isElect;
	}

	public void setIsElect(Integer isElect) {
		this.isElect = isElect;
	}

	public String getCenterId() {
		return centerId;
	}

	public void setCenterId(String centerId) {
		this.centerId = centerId;
	}

	public Double geteWeight() {
		return eWeight;
	}

	public void seteWeight(Double eWeight) {
		this.eWeight = eWeight;
	}

	public String getLcType() {
		return lcType;
	}

	public void setLcType(String lcType) {
		this.lcType = lcType;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TransitBill other = (TransitBill) obj;
		if (billCode == null) {
			if (other.billCode != null)
				return false;
		} else if (!billCode.equals(other.billCode))
			return false;
		if (destinationCode == null) {
			if (other.destinationCode != null)
				return false;
		} else if (!destinationCode.equals(other.destinationCode))
			return false;
		if (preOrNextStation == null) {
			if (other.preOrNextStation != null)
				return false;
		} else if (!preOrNextStation.equals(other.preOrNextStation))
			return false;
		if (scanDate == null) {
			if (other.scanDate != null)
				return false;
		} else if (!scanDate.equals(other.scanDate))
			return false;
		if (siteOperator == null) {
			if (other.siteOperator != null)
				return false;
		} else if (!siteOperator.equals(other.siteOperator))
			return false;
		if (tenantId == null) {
			if (other.tenantId != null)
				return false;
		} else if (!tenantId.equals(other.tenantId))
			return false;
		return true;
	}

}
