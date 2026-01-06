/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.collectbill;

import java.util.Date;

import com.chenlai.cloud.ems.basicdata.AbstractModel;

/**
 * TODO 快件揽收实体类
 * 
 * @auther infi.wang
 */
public class CollectBill extends AbstractModel {

	/**
	 * 揽件表主键
	 */
	private Integer collectBillId;

	/**
	 * 公司编号
	 */
	private Integer tenantId;

	/**
	 * 运单号码
	 */
	private String billCode;

	/**
	 * 操作日期
	 */
	private Date operationDate;

	/**
	 * 网点编号
	 */
	private String siteCode;

	/**
	 * 业务员编号
	 */
	private String staffCode;

	/**
	 * 日期时间
	 */
	private Date collectDate;

	/**
	 * SN码
	 */
	private String deviceNo;

	/**
	 * 目的地编号
	 */
	private String destinationCode;

	/**
	 * 客户编号
	 */
	private String customerCode;

	/**
	 * 重量
	 */
	private Double weight;

	/**
	 * 件数
	 */
	private Integer quantity;

	/**
	 * 付款方式
	 */
	private String paymentTerm;

	/**
	 * 支付方式
	 */
	private String paymentType;

	/**
	 * 运费
	 */
	private double freight;

	/**
	 * 代收款
	 */
	private double agencyFund;

	/**
	 * 快件类型
	 */
	private String emsType;

	/**
	 * 物品类别
	 */
	private String goodsType;

	/**
	 * 服务方式
	 */

	private String serviceMode;

	/**
	 * 服务方式
	 */
	private String returnNo;

	/**
	 * 物品价值
	 */
	private Double assessMent;

	/**
	 * 保价费
	 */
	private Double insuranceFee;

	/**
	 * 短信通知
	 */
	private String messageNotice;

	/**
	 * 已拍照
	 */
	private Integer photograph;

	/**
	 * 上传状态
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

	/**
	 * 信丰 货物名称
	 */
	private String goodsName;

	/**
	 * 运输管道
	 */
	private String tranChannel;

	/**
	 * 代收币别
	 */
	private String goodsmtype;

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

	public Integer getCollectBillId() {
		return collectBillId;
	}

	public void setCollectBillId(Integer collectBillId) {
		this.collectBillId = collectBillId;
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

	public String getStaffCode() {
		return staffCode;
	}

	public void setStaffCode(String staffCode) {
		this.staffCode = staffCode;
	}

	public Date getCollectDate() {
		return collectDate;
	}

	public void setCollectDate(Date collectDate) {
		this.collectDate = collectDate;
	}

	public String getDeviceNo() {
		return deviceNo;
	}

	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}

	public String getDestinationCode() {
		return destinationCode;
	}

	public void setDestinationCode(String destinationCode) {
		this.destinationCode = destinationCode;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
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

	public String getPaymentTerm() {
		return paymentTerm;
	}

	public void setPaymentTerm(String paymentTerm) {
		this.paymentTerm = paymentTerm;
	}

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	public double getFreight() {
		return freight;
	}

	public void setFreight(double freight) {
		this.freight = freight;
	}

	public double getAgencyFund() {
		return agencyFund;
	}

	public void setAgencyFund(double agencyFund) {
		this.agencyFund = agencyFund;
	}

	public String getEmsType() {
		return emsType;
	}

	public void setEmsType(String emsType) {
		this.emsType = emsType;
	}

	public String getGoodsType() {
		return goodsType;
	}

	public void setGoodsType(String goodsType) {
		this.goodsType = goodsType;
	}

	public String getServiceMode() {
		return serviceMode;
	}

	public void setServiceMode(String serviceMode) {
		this.serviceMode = serviceMode;
	}

	public String getReturnNo() {
		return returnNo;
	}

	public void setReturnNo(String returnNo) {
		this.returnNo = returnNo;
	}

	public Double getAssessMent() {
		return assessMent;
	}

	public void setAssessMent(Double assessMent) {
		this.assessMent = assessMent;
	}

	public Double getInsuranceFee() {
		return insuranceFee;
	}

	public void setInsuranceFee(Double insuranceFee) {
		this.insuranceFee = insuranceFee;
	}

	public String getMessageNotice() {
		return messageNotice;
	}

	public void setMessageNotice(String messageNotice) {
		this.messageNotice = messageNotice;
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

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getGoodsName() {
		return goodsName;
	}

	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	public String getTranChannel() {
		return tranChannel;
	}

	public void setTranChannel(String tranChannel) {
		this.tranChannel = tranChannel;
	}

	public String getGoodsmtype() {
		return goodsmtype;
	}

	public void setGoodsmtype(String goodsmtype) {
		this.goodsmtype = goodsmtype;
	}

	@Override
	public String toString() {
		return "CollectBill [tenantId=" + tenantId + ", billCode=" + billCode + ", operationDate=" + operationDate + ", siteCode=" + siteCode
				+ ", staffCode=" + staffCode + ", collectDate=" + collectDate + ", deviceNo=" + deviceNo + ", destinationCode=" + destinationCode
				+ ", customerCode=" + customerCode + ", weight=" + weight + ", quantity=" + quantity + ", paymentTerm=" + paymentTerm
				+ ", paymentType=" + paymentType + ", freight=" + freight + ", agencyFund=" + agencyFund + ", emsType=" + emsType + ", goodsType="
				+ goodsType + ", serviceMode=" + serviceMode + ", returnNo=" + returnNo + ", assessMent=" + assessMent + ", insuranceFee="
				+ insuranceFee + ", messageNotice=" + messageNotice + ", photograph=" + photograph + ", status=" + status + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((billCode == null) ? 0 : billCode.hashCode());
		result = prime * result + ((collectDate == null) ? 0 : collectDate.hashCode());
		result = prime * result + ((destinationCode == null) ? 0 : destinationCode.hashCode());
		result = prime * result + ((siteCode == null) ? 0 : siteCode.hashCode());
		result = prime * result + ((tenantId == null) ? 0 : tenantId.hashCode());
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
		CollectBill other = (CollectBill) obj;
		if (billCode == null) {
			if (other.billCode != null)
				return false;
		} else if (!billCode.equals(other.billCode))
			return false;
		if (collectDate == null) {
			if (other.collectDate != null)
				return false;
		} else if (!collectDate.equals(other.collectDate))
			return false;
		if (destinationCode == null) {
			if (other.destinationCode != null)
				return false;
		} else if (!destinationCode.equals(other.destinationCode))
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
