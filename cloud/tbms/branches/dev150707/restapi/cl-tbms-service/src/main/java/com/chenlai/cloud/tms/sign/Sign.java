/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.sign;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;
import com.chenlai.cloud.tms.stock.Stock;

/**
 * 签收实体类
 * 
 * @author jerry.chen
 */
public class Sign extends AbstractStaticEntity {

	private static final long serialVersionUID = 6357488859958387951L;

	private Integer signId;

	private int tenantId;

	private String wayBillNo;

	private Date shippingDate;

	private String signedPeople;

	private Integer confirmMode;

	private String idNumber;

	private String signRemark;

	private double realCollectAmount;

	private Date getCollectDate;

	private Integer collectPaymethod;

	private String collectDifference;

	private double realGoodsPayment;

	private Date getPaymentDate;

	private Integer paymentPaymethod;

	private String paymentDifference;

	private Integer backBillState;

	private Date signDate;

	private Integer creator;

	private Date createTime;

	private String branchCode;

	private List<Stock> goods;

	private String signType;

	private String operator;

	private List<String> wayBillNos;

	private Date startTime;

	private Date endTime;

	/**
	 * 获取签收类型
	 *
	 * @return signType 签收类型
	 */
	public String getSignType() {
		return signType;
	}

	/**
	 * 设置签收类型
	 *
	 * @param signType 签收类型
	 */
	public void setSignType(String signType) {
		this.signType = signType;
	}

	/**
	 * 获取货物明细
	 *
	 * @return goods 货物明细
	 */
	public List<Stock> getGoods() {
		return goods;
	}

	/**
	 * 设置货物明细
	 *
	 * @param goods 货物明细
	 */
	public void setGoods(List<Stock> goods) {
		this.goods = goods;
	}

	/**
	 * 获取操作网点编号
	 *
	 * @return branchCode 操作网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置操作网点编号
	 *
	 * @param branchCode 操作网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取签收id,主键
	 *
	 * @return signId
	 */
	public Integer getSignId() {
		return signId;
	}

	/**
	 * 设置签收id,主键
	 *
	 * @param signId
	 */
	public void setSignId(Integer signId) {
		this.signId = signId;
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId
	 */
	public int getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 *
	 * @param tenantId
	 */
	public void setTenantId(int tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取运单编号
	 *
	 * @return wayBillNo
	 */
	public String getWayBillNo() {
		return wayBillNo;
	}

	/**
	 * 设置运单编号
	 *
	 * @param wayBillNo - 运单号
	 */
	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}

	/**
	 * 获取出货日期
	 *
	 * @return shippingDate
	 */
	public Date getShippingDate() {
		return shippingDate;
	}

	/**
	 * 设置出货日期
	 *
	 * @param shippingDate
	 */
	public void setShippingDate(Date shippingDate) {
		this.shippingDate = shippingDate;
	}

	/**
	 * 获取签收人
	 *
	 * @return signedPeople
	 */
	public String getSignedPeople() {
		return signedPeople;
	}

	/**
	 * 设置签收人
	 *
	 * @param signedPeople
	 */
	public void setSignedPeople(String signedPeople) {
		this.signedPeople = signedPeople;
	}

	/**
	 * 获取验证方式，短信，身份证
	 *
	 * @return confirmMode
	 */
	public Integer getConfirmMode() {
		return confirmMode;
	}

	/**
	 * 设置验证方式，短信，身份证
	 *
	 * @param confirmMode
	 */
	public void setConfirmMode(Integer confirmMode) {
		this.confirmMode = confirmMode;
	}

	/**
	 * 获取身份证号码
	 *
	 * @return idNumber
	 */
	public String getIdNumber() {
		return idNumber;
	}

	/**
	 * 设置身份证号码
	 *
	 * @param idNumber
	 */
	public void setIdNumber(String idNumber) {
		this.idNumber = idNumber;
	}

	/**
	 * 获取签收说明
	 *
	 * @return signRemark
	 */
	public String getSignRemark() {
		return signRemark;
	}

	/**
	 * 设置签收说明
	 *
	 * @param signRemark
	 */
	public void setSignRemark(String signRemark) {
		this.signRemark = signRemark;
	}

	/**
	 * 获取实际到付费用
	 *
	 * @return realCollectAmount
	 */
	public double getRealCollectAmount() {
		return realCollectAmount;
	}

	/**
	 * 设置实际到付费用
	 *
	 * @param realCollectAmount
	 */
	public void setRealCollectAmount(double realCollectAmount) {
		this.realCollectAmount = realCollectAmount;
	}

	/**
	 * 到付收款日期
	 *
	 * @return getCollectDate
	 */
	public Date getGetCollectDate() {
		return getCollectDate;
	}

	/**
	 * 到付收款日期
	 *
	 * @param getCollectDate
	 */
	public void setGetCollectDate(Date getCollectDate) {
		this.getCollectDate = getCollectDate;
	}

	/**
	 * 到付支付方式
	 *
	 * @return collectPaymethod
	 */
	public Integer getCollectPaymethod() {
		return collectPaymethod;
	}

	/**
	 * 到付支付方式
	 *
	 * @param collectPaymethod
	 */
	public void setCollectPaymethod(Integer collectPaymethod) {
		this.collectPaymethod = collectPaymethod;
	}

	/**
	 * 到付差异原因
	 *
	 * @return collectDifference
	 */
	public String getCollectDifference() {
		return collectDifference;
	}

	/**
	 * 到付差异原因
	 *
	 * @param collectDifference
	 */
	public void setCollectDifference(String collectDifference) {
		this.collectDifference = collectDifference;
	}

	/**
	 * 实际代收费用
	 *
	 * @return realGoodsPayment
	 */
	public double getRealGoodsPayment() {
		return realGoodsPayment;
	}

	/**
	 * 实际代收费用
	 *
	 * @param realGoodsPayment
	 */
	public void setRealGoodsPayment(double realGoodsPayment) {
		this.realGoodsPayment = realGoodsPayment;
	}

	/**
	 * 代收货收款日期
	 *
	 * @return getPaymentDate
	 */
	public Date getGetPaymentDate() {
		return getPaymentDate;
	}

	/**
	 * 代收货收款日期
	 *
	 * @param getPaymentDate
	 */
	public void setGetPaymentDate(Date getPaymentDate) {
		this.getPaymentDate = getPaymentDate;
	}

	/**
	 * 代收支付方式
	 *
	 * @return paymentPaymethod
	 */
	public Integer getPaymentPaymethod() {
		return paymentPaymethod;
	}

	/**
	 * 代收支付方式
	 *
	 * @param paymentPaymethod
	 */
	public void setPaymentPaymethod(Integer paymentPaymethod) {
		this.paymentPaymethod = paymentPaymethod;
	}

	/**
	 * 代收差异原因
	 *
	 * @return paymentDifference
	 */
	public String getPaymentDifference() {
		return paymentDifference;
	}

	/**
	 * 代收差异原因
	 *
	 * @param paymentDifference
	 */
	public void setPaymentDifference(String paymentDifference) {
		this.paymentDifference = paymentDifference;
	}

	/**
	 * 回单状态(已结清/未结清)
	 *
	 * @return backBillState
	 */
	public Integer getBackBillState() {
		return backBillState;
	}

	/**
	 * 回单状态(已结清/未结清)
	 *
	 * @param backBillState
	 */
	public void setBackBillState(Integer backBillState) {
		this.backBillState = backBillState;
	}

	/**
	 * 签收日期
	 *
	 * @return signDate
	 */
	public Date getSignDate() {
		return signDate;
	}

	/**
	 * 签收日期
	 *
	 * @param signDate
	 */
	public void setSignDate(Date signDate) {
		this.signDate = signDate;
	}

	/**
	 * 创建人
	 *
	 * @return creator
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 创建人
	 *
	 * @param creator
	 */
	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	/**
	 * 创建时间
	 *
	 * @return createTime
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 创建时间
	 *
	 * @param createTime
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取PDA操作人的staffcode
	 *
	 * @return operator PDA操作人的staffcode
	 */
	public String getOperator() {
		return operator;
	}

	/**
	 * 设置PDA操作人的staffcode
	 * 
	 * @param operator PDA操作人的staffcode
	 */
	public void setOperator(String operator) {
		this.operator = operator;
	}

	/**
	 * 获取订单号列表[wayBillNos]
	 *
	 * @return wayBillNos [wayBillNos]
	 */
	public List<String> getWayBillNos() {
		return wayBillNos;
	}

	/**
	 * 设置[wayBillNos]
	 * 
	 * @param wayBillNos [wayBillNos]
	 */
	public void setWayBillNos(List<String> wayBillNos) {
		this.wayBillNos = wayBillNos;
	}

	/**
	 * 获取下单时间下限
	 *
	 * @return startTime 下单时间下限
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置下单时间下限
	 * 
	 * @param startTime 下单时间下限
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 获取下单时间区间上限
	 *
	 * @return endTime 下单时间区间上限
	 */
	public Date getEndTime() {
		return endTime;
	}

	/**
	 * 设置下单时间区间上限
	 * 
	 * @param endTime 下单时间区间上限
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}
}
