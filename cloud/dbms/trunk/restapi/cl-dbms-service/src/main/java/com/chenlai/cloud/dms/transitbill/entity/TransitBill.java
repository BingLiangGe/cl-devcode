/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.transitbill.entity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 扫描表实体
 * 
 * @author lance.lin
 */
public class TransitBill extends AbstractStaticEntity {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	private Integer transitbillId;

	private Integer tenantId;

	private String operationDate;

	private String siteCode;

	private String siteOperator;

	private String scanDate;

	private String deviceNo;

	private String scanType;

	private String preOrNextStation;

	private String billCode;

	private Double transitMode;

	private String classType;

	private String destinationCode;

	private Double weight;

	private Double quantity;

	private String goodsType;

	private String emsType;

	private String agencyFund;

	private String orderReceipt;

	private String comments;

	private String photoGraph;

	private Integer status;

	private String sendMan;

	private Date enterTime;

	private String enterUser;

	private Byte isElect;

	private String centerId;

	private BigDecimal eweight;

	private String lcType;

	private List<String> waybillNos;

	private String orderNo;

	private String operateTimeStart;

	private String operateTimeEnd;

	private Integer state;

	private Integer senderCustomerId;

	private List<String> branchCodes;

	/**
	 * 
	 * 寄件客户.
	 *
	 * @return 获取寄件客户
	 */
	public Integer getSenderCustomerId() {
		return senderCustomerId;
	}

	/**
	 * 
	 * 寄件客户
	 *
	 * @param 设置寄件客户
	 */
	public void setSenderCustomerId(Integer senderCustomerId) {
		this.senderCustomerId = senderCustomerId;
	}

	/**
	 * 
	 * 扫描流水号.
	 *
	 * @return
	 */
	public Integer getTransitbillId() {
		return transitbillId;
	}

	/**
	 * 
	 * 扫描流水号
	 *
	 * @param transitbillId
	 */
	public void setTransitbillId(Integer transitbillId) {
		this.transitbillId = transitbillId;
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
	 * @param tenantId
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 
	 * 操作日期
	 *
	 * @return
	 */
	public String getOperationDate() {
		return operationDate;
	}

	/**
	 * 
	 * 操作日期
	 *
	 * @param operationDate
	 */
	public void setOperationDate(String operationDate) {
		this.operationDate = operationDate;
	}

	/**
	 * 
	 * 网点编号
	 *
	 * @return
	 */
	public String getSiteCode() {
		return siteCode;
	}

	/**
	 * 
	 * 网点编号
	 *
	 * @param siteCode
	 */
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	/**
	 * 
	 * 业务员编号
	 *
	 * @return
	 */
	public String getSiteOperator() {
		return siteOperator;
	}

	/**
	 * 
	 * 业务员编号
	 *
	 * @param siteOperator
	 */
	public void setSiteOperator(String siteOperator) {
		this.siteOperator = siteOperator;
	}

	/**
	 * 
	 * 扫描时间
	 *
	 * @return
	 */
	public String getScanDate() {
		return scanDate;
	}

	/**
	 * 
	 * 扫描时间
	 *
	 * @param scanDate
	 */
	public void setScanDate(String scanDate) {
		this.scanDate = scanDate;
	}

	/**
	 * 
	 * SN码
	 *
	 * @return
	 */
	public String getDeviceNo() {
		return deviceNo;
	}

	/**
	 * 
	 * SN码
	 *
	 * @param deviceNo
	 */
	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}

	/**
	 * 
	 * 扫描类型 01:收件扫描 02:发件扫描 03:到件扫描 04:派件扫描
	 *
	 * @return
	 */
	public String getScanType() {
		return scanType;
	}

	/**
	 * 
	 * 扫描类型 01:收件扫描 02:发件扫描 03:到件扫描 04:派件扫描
	 *
	 * @param scanType
	 */
	public void setScanType(String scanType) {
		this.scanType = scanType;
	}

	/**
	 * 
	 * 上一站或下一站
	 *
	 * @return
	 */
	public String getPreOrNextStation() {
		return preOrNextStation;
	}

	/**
	 * 
	 * 上一站或下一站
	 *
	 * @param preorNextStation
	 */
	public void setPreOrNextStation(String preorNextStation) {
		this.preOrNextStation = preorNextStation;
	}

	/**
	 * 
	 * 运单条码
	 *
	 * @return
	 */
	public String getBillCode() {
		return billCode;
	}

	/**
	 * 
	 * 运单条码
	 *
	 * @param billCode
	 */
	public void setBillCode(String billCode) {
		this.billCode = billCode;
	}

	/**
	 * 
	 * 运输方式
	 *
	 * @return
	 */
	public Double getTransitMode() {
		return transitMode;
	}

	/**
	 * 
	 * 运输方式
	 *
	 * @param transitMode
	 */
	public void setTransitMode(Double transitMode) {
		this.transitMode = transitMode;
	}

	/**
	 * 
	 * 班次
	 *
	 * @return
	 */
	public String getClassType() {
		return classType;
	}

	/**
	 * 
	 * 班次
	 *
	 * @param classType
	 */
	public void setClassType(String classType) {
		this.classType = classType;
	}

	/**
	 * 
	 * 目的地编号
	 *
	 * @return
	 */
	public String getDestinationCode() {
		return destinationCode;
	}

	/**
	 * 
	 * 目的地编号
	 *
	 * @param destinationCode
	 */
	public void setDestinationCode(String destinationCode) {
		this.destinationCode = destinationCode;
	}

	/**
	 * 
	 * 重量
	 *
	 * @return
	 */
	public Double getWeight() {
		return weight;
	}

	/**
	 * 
	 * 重量
	 *
	 * @param weight
	 */
	public void setWeight(Double weight) {
		this.weight = weight;
	}

	/**
	 * 
	 * 件数
	 *
	 * @return
	 */
	public Double getQuantity() {
		return quantity;
	}

	/**
	 * 
	 * 件数
	 *
	 * @param quantity
	 */
	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}

	/**
	 * 
	 * 物品类型
	 *
	 * @return
	 */
	public String getGoodsType() {
		return goodsType;
	}

	/**
	 * 
	 * 物品类型
	 *
	 * @param goodsType
	 */
	public void setGoodsType(String goodsType) {
		this.goodsType = goodsType;
	}

	/**
	 * 
	 * 快件类型
	 *
	 * @return
	 */
	public String getEmsType() {
		return emsType;
	}

	/**
	 * 
	 * 快件类型
	 *
	 * @param emsType
	 */
	public void setEmsType(String emsType) {
		this.emsType = emsType;
	}

	/**
	 * 
	 * 收款人
	 *
	 * @return
	 */
	public String getAgencyFund() {
		return agencyFund;
	}

	/**
	 * 
	 * 收款人
	 *
	 * @param agencyFund
	 */
	public void setAgencyFund(String agencyFund) {
		this.agencyFund = agencyFund;
	}

	/**
	 * 
	 * 货单标识
	 *
	 * @return
	 */
	public String getOrderReceipt() {
		return orderReceipt;
	}

	/**
	 * 
	 * 货单标识
	 *
	 * @param orderReceipt
	 */
	public void setOrderReceipt(String orderReceipt) {
		this.orderReceipt = orderReceipt;
	}

	/**
	 * 
	 * 备注
	 *
	 * @return
	 */
	public String getComments() {
		return comments;
	}

	/**
	 * 
	 * 备注
	 *
	 * @param comments
	 */
	public void setComments(String comments) {
		this.comments = comments;
	}

	/**
	 * 
	 * 图片签收，图片地址路径
	 *
	 * @return
	 */
	public String getPhotoGraph() {
		return photoGraph;
	}

	/**
	 * 
	 * 图片签收，图片地址路径
	 *
	 * @param photoGraph
	 */
	public void setPhotoGraph(String photoGraph) {
		this.photoGraph = photoGraph;
	}

	/**
	 * 
	 * 上传状态如下：0：未上传 1：已上传 2：上传出错
	 *
	 * @return
	 */
	public Integer getStatus() {
		return status;
	}

	/**
	 * 
	 * 上传状态如下：0：未上传 1：已上传 2：上传出错
	 *
	 * @param status
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * 
	 * 收派业务员编号
	 *
	 * @return
	 */
	public String getSendMan() {
		return sendMan;
	}

	/**
	 * 
	 * 收派业务员编号
	 *
	 * @param sendMan
	 */
	public void setSendMan(String sendMan) {
		this.sendMan = sendMan;
	}

	/**
	 * 
	 * 录入时间
	 *
	 * @return
	 */
	public Date getEnterTime() {
		return enterTime;
	}

	/**
	 * 
	 * 录入时间
	 *
	 * @param enterTime
	 */
	public void setEnterTime(Date enterTime) {
		this.enterTime = enterTime;
	}

	/**
	 * 
	 * 录入人编号
	 *
	 * @return
	 */
	public String getEnterUser() {
		return enterUser;
	}

	/**
	 * 
	 * 录入人编号
	 *
	 * @param enterUser
	 */
	public void setEnterUser(String enterUser) {
		this.enterUser = enterUser;
	}

	/**
	 * 
	 * 是否为电子称扫描，1：是，0：否
	 *
	 * @return
	 */
	public Byte getIsElect() {
		return isElect;
	}

	/**
	 * 
	 * 是否为电子称扫描，1：是，0：否
	 *
	 * @param isElect
	 */
	public void setIsElect(Byte isElect) {
		this.isElect = isElect;
	}

	/**
	 * 
	 * 所属中心
	 *
	 * @return
	 */
	public String getCenterId() {
		return centerId;
	}

	/**
	 * 
	 * 所属中心
	 *
	 * @param centerId
	 */
	public void setCenterId(String centerId) {
		this.centerId = centerId;
	}

	/**
	 * 
	 * 本次重量
	 *
	 * @return
	 */
	public BigDecimal getEweight() {
		return eweight;
	}

	/**
	 * 
	 * 本次重量
	 *
	 * @param eweight
	 */
	public void setEweight(BigDecimal eweight) {
		this.eweight = eweight;
	}

	/**
	 * 
	 * 留仓子类
	 *
	 * @return
	 */
	public String getLcType() {
		return lcType;
	}

	/**
	 * 
	 * 留仓子类
	 *
	 * @param lcType
	 */
	public void setLcType(String lcType) {
		this.lcType = lcType;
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
	 * 
	 * 单号
	 *
	 * @return
	 */
	public String getOrderNo() {
		return orderNo;
	}

	/**
	 * 
	 * 单号
	 *
	 * @param orderNo
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 
	 * 日期条件属性
	 *
	 * @return
	 */
	public String getOperateTimeStart() {
		return operateTimeStart;
	}

	/**
	 * 
	 * 日期条件属性
	 *
	 * @param operateTimeStart
	 */
	public void setOperateTimeStart(String operateTimeStart) {
		this.operateTimeStart = operateTimeStart;
	}

	/**
	 * 
	 * 日期条件属性
	 *
	 * @return
	 */
	public String getOperateTimeEnd() {
		return operateTimeEnd;
	}

	/**
	 * 
	 * 日期条件属性
	 *
	 * @param operateTimeEnd
	 */
	public void setOperateTimeEnd(String operateTimeEnd) {
		this.operateTimeEnd = operateTimeEnd;
	}

	/**
	 * 获取订单状态
	 *
	 * @return state 订单状态
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置订单状态
	 * 
	 * @param state 订单状态
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取用户网点及其子网点
	 *
	 * @return branchCodes 用户网点及其子网点
	 */
	public List<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置用户网点及其子网点
	 * 
	 * @param branchCodes 用户网点及其子网点
	 */
	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}
}
