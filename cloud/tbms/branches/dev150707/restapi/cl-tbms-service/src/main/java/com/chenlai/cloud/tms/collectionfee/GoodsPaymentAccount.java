/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.collectionfee;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 代收货款台账实体类
 * 
 * @author jerry.chen
 */
public class GoodsPaymentAccount extends AbstractStaticEntity {

	private static final long serialVersionUID = -4489377222537416255L;

	private Integer accountId;

	private Integer tenantId;

	private String branchCode;

	private String waybillNo;

	private double payAmount;

	private String payTarget;

	private String payTargetCopy;

	private String payTargetCustomer;

	private Integer payMethod;

	private Date payTime;

	private Integer payer;

	private Integer targetCollectState;

	private Date targetCollectTime;

	private Integer targetCollector;

	// 登记、运单信息
	private double goodsPayment;

	private double collectAmount;

	private String senderBranch;

	private String senderBranchCenter;

	private String receiverBranch;

	private String receiverBranchCenter;

	private String senderCustomer;

	private String collectDifference;

	private Date etdStart;

	private Date etdEnd;

	private List<String> waybillNos;

	private String preBranchCode;

	private String queryType;

	private String routeBranchStr;

	private Integer version;

	private Integer newVersion;

	private Integer gcVersion;

	/**
	 * 获取路由
	 *
	 * @return routeBranchStr 路由
	 */
	public String getRouteBranchStr() {
		return routeBranchStr;
	}

	/**
	 * 设置路由
	 *
	 * @param routeBranchStr 路由
	 */
	public void setRouteBranchStr(String routeBranchStr) {
		this.routeBranchStr = routeBranchStr;
	}

	/**
	 * 获取查询类型
	 *
	 * @return queryType 查询类型
	 */
	public String getQueryType() {
		return queryType;
	}

	/**
	 * 设置查询类型
	 *
	 * @param queryType 查询类型
	 */
	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}

	/**
	 * 获取上一站网点
	 *
	 * @return preBranchCode 上一站网点
	 */
	public String getPreBranchCode() {
		return preBranchCode;
	}

	/**
	 * 设置上一站网点
	 *
	 * @param preBranchCode 上一站网点
	 */
	public void setPreBranchCode(String preBranchCode) {
		this.preBranchCode = preBranchCode;
	}

	/**
	 * 获取应付客户
	 *
	 * @return payTargetCustomer 应付客户
	 */
	public String getPayTargetCustomer() {
		return payTargetCustomer;
	}

	/**
	 * 设置应付客户
	 *
	 * @param payTargetCustomer 应付客户
	 */
	public void setPayTargetCustomer(String payTargetCustomer) {
		this.payTargetCustomer = payTargetCustomer;
	}

	/**
	 * 获取应付对象拷贝
	 *
	 * @return payTargetCopy 应付对象拷贝
	 */
	public String getPayTargetCopy() {
		return payTargetCopy;
	}

	/**
	 * 设置应付对象拷贝
	 *
	 * @param payTargetCopy 应付对象拷贝
	 */
	public void setPayTargetCopy(String payTargetCopy) {
		this.payTargetCopy = payTargetCopy;
	}

	/**
	 * 获取批量单号
	 *
	 * @return waybillNos 批量单号
	 */
	public List<String> getWaybillNos() {
		return waybillNos;
	}

	/**
	 * 设置批量单号
	 *
	 * @param waybillNos 批量单号
	 */
	public void setWaybillNos(List<String> waybillNos) {
		this.waybillNos = waybillNos;
	}

	/**
	 * 获取开始时间
	 *
	 * @return etdStart 开始时间
	 */
	public Date getEtdStart() {
		return etdStart;
	}

	/**
	 * 设置开始时间
	 *
	 * @param etdStart 开始时间
	 */
	public void setEtdStart(Date etdStart) {
		this.etdStart = etdStart;
	}

	/**
	 * 获取结束时间
	 *
	 * @return etdEnd 结束时间
	 */
	public Date getEtdEnd() {
		return etdEnd;
	}

	/**
	 * 设置结束时间
	 *
	 * @param etdEnd 结束时间
	 */
	public void setEtdEnd(Date etdEnd) {
		this.etdEnd = etdEnd;
	}

	/**
	 * 获取差异原因
	 *
	 * @return collectDifference 差异原因
	 */
	public String getCollectDifference() {
		return collectDifference;
	}

	/**
	 * 设置差异原因
	 *
	 * @param collectDifference 差异原因
	 */
	public void setCollectDifference(String collectDifference) {
		this.collectDifference = collectDifference;
	}

	/**
	 * 获取 代收货款
	 *
	 * @return goodsPayment 代收货款
	 */
	public double getGoodsPayment() {
		return goodsPayment;
	}

	/**
	 * 设置 代收货款
	 *
	 * @param goodsPayment 代收货款
	 */
	public void setGoodsPayment(double goodsPayment) {
		this.goodsPayment = goodsPayment;
	}

	/**
	 * 获取 实收货款
	 *
	 * @return collectAmount 实收货款
	 */
	public double getCollectAmount() {
		return collectAmount;
	}

	/**
	 * 设置 实收货款
	 *
	 * @param collectAmount 实收货款
	 */
	public void setCollectAmount(double collectAmount) {
		this.collectAmount = collectAmount;
	}

	/**
	 * 获取 寄件网点
	 *
	 * @return senderBranch 寄件网点
	 */
	public String getSenderBranch() {
		return senderBranch;
	}

	/**
	 * 设置 寄件网点
	 *
	 * @param senderBranch 寄件网点
	 */
	public void setSenderBranch(String senderBranch) {
		this.senderBranch = senderBranch;
	}

	/**
	 * 获取 寄件财务中心
	 *
	 * @return senderBranchCenter 寄件财务中心
	 */
	public String getSenderBranchCenter() {
		return senderBranchCenter;
	}

	/**
	 * 设置 寄件财务中心
	 *
	 * @param senderBranchCenter 寄件财务中心
	 */
	public void setSenderBranchCenter(String senderBranchCenter) {
		this.senderBranchCenter = senderBranchCenter;
	}

	/**
	 * 获取 目的网点
	 *
	 * @return receiverBranch 目的网点
	 */
	public String getReceiverBranch() {
		return receiverBranch;
	}

	/**
	 * 设置 目的网点
	 *
	 * @param receiverBranch 目的网点
	 */
	public void setReceiverBranch(String receiverBranch) {
		this.receiverBranch = receiverBranch;
	}

	/**
	 * 获取 目的财务中心
	 *
	 * @return receiverBranchCenter 目的财务中心
	 */
	public String getReceiverBranchCenter() {
		return receiverBranchCenter;
	}

	/**
	 * 设置 目的财务中心
	 *
	 * @param receiverBranchCenter 目的财务中心
	 */
	public void setReceiverBranchCenter(String receiverBranchCenter) {
		this.receiverBranchCenter = receiverBranchCenter;
	}

	/**
	 * 获取寄件客户
	 *
	 * @return senderCustomer 寄件客户
	 */
	public String getSenderCustomer() {
		return senderCustomer;
	}

	/**
	 * 设置寄件客户
	 *
	 * @param senderCustomer 寄件客户
	 */
	public void setSenderCustomer(String senderCustomer) {
		this.senderCustomer = senderCustomer;
	}

	/**
	 * 获取台账ID
	 *
	 * @return accountId 台账ID
	 */
	public Integer getAccountId() {
		return accountId;
	}

	/**
	 * 设置台账ID
	 *
	 * @param accountId 台账ID
	 */
	public void setAccountId(Integer accountId) {
		this.accountId = accountId;
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取操作网点
	 *
	 * @return branchCode 操作网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置操作网点
	 *
	 * @param branchCode 操作网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取运单编号
	 *
	 * @return waybillNo 运单编号
	 */
	public String getWaybillNo() {
		return waybillNo;
	}

	/**
	 * 设置运单编号
	 *
	 * @param waybillNo 运单编号
	 */
	public void setWaybillNo(String waybillNo) {
		this.waybillNo = waybillNo;
	}

	/**
	 * 获取应付货款
	 *
	 * @return payAmount 应付货款
	 */
	public double getPayAmount() {
		return payAmount;
	}

	/**
	 * 设置应付货款
	 *
	 * @param payAmount 应付货款
	 */
	public void setPayAmount(double payAmount) {
		this.payAmount = payAmount;
	}

	/**
	 * 获取应付对象
	 *
	 * @return payTarget 应付对象
	 */
	public String getPayTarget() {
		return payTarget;
	}

	/**
	 * 设置应付对象
	 *
	 * @param payTarget 应付对象
	 */
	public void setPayTarget(String payTarget) {
		this.payTarget = payTarget;
	}

	/**
	 * 获取付款支付方式ID
	 *
	 * @return payMethod 付款支付方式ID
	 */
	public Integer getPayMethod() {
		return payMethod;
	}

	/**
	 * 设置付款支付方式ID
	 *
	 * @param payMethod 付款支付方式ID
	 */
	public void setPayMethod(Integer payMethod) {
		this.payMethod = payMethod;
	}

	/**
	 * 获取付款时间
	 *
	 * @return payTime 付款时间
	 */
	public Date getPayTime() {
		return payTime;
	}

	/**
	 * 设置付款时间
	 *
	 * @param payTime 付款时间
	 */
	public void setPayTime(Date payTime) {
		this.payTime = payTime;
	}

	/**
	 * 获取付款确认人
	 *
	 * @return payer 付款确认人
	 */
	public Integer getPayer() {
		return payer;
	}

	/**
	 * 设置付款确认人
	 *
	 * @param payer 付款确认人
	 */
	public void setPayer(Integer payer) {
		this.payer = payer;
	}

	/**
	 * 获取对方收款状态
	 *
	 * @return targetCollectState 对方收款状态
	 */
	public Integer getTargetCollectState() {
		return targetCollectState;
	}

	/**
	 * 设置对方收款状态
	 *
	 * @param targetCollectState 对方收款状态
	 */
	public void setTargetCollectState(Integer targetCollectState) {
		this.targetCollectState = targetCollectState;
	}

	/**
	 * 获取对方收款确认时间
	 *
	 * @return targetCollectTime 对方收款确认时间
	 */
	public Date getTargetCollectTime() {
		return targetCollectTime;
	}

	/**
	 * 设置对方收款确认时间
	 *
	 * @param targetCollectTime 对方收款确认时间
	 */
	public void setTargetCollectTime(Date targetCollectTime) {
		this.targetCollectTime = targetCollectTime;
	}

	/**
	 * 获取收款确认人
	 *
	 * @return targetCollector 收款确认人
	 */
	public Integer getTargetCollector() {
		return targetCollector;
	}

	/**
	 * 设置收款确认人
	 *
	 * @param targetCollector 收款确认人
	 */
	public void setTargetCollector(Integer targetCollector) {
		this.targetCollector = targetCollector;
	}

	/**
	 * 版本号 TODO.
	 *
	 * @return
	 */
	public Integer getVersion() {
		return version;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}

	/**
	 * 更新版本号 TODO.
	 *
	 * @return
	 */
	public Integer getNewVersion() {
		return newVersion;
	}

	public void setNewVersion(Integer newVersion) {
		this.newVersion = newVersion;
	}

	/**
	 * goodspaymentcollect版本号 TODO.
	 *
	 * @return
	 */
	public Integer getGcVersion() {
		return gcVersion;
	}

	public void setGcVersion(Integer gcVersion) {
		this.gcVersion = gcVersion;
	}

}
