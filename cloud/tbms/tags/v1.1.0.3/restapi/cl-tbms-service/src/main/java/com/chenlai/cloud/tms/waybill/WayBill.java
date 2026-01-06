/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 运单信息实体类
 * 
 * @author Lance.Lin
 */
public class WayBill extends AbstractStaticEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer tenantId;

	private String wayBillNo;

	private String orderNo;

	private String senderBranch;

	private Integer senderCustomerId;

	private String senderCustomer;

	private String sender;

	private String senderTel;

	private String senderProvince;

	private String senderCity;

	private String pickupAddress;

	private Integer pickupUserId;

	private String receiverDestination;

	private String receiverBranch;

	private Integer receiverCustomerId;

	private String receiverCustomer;

	private String receiver;

	private String receiverTel;

	private String receiverProvince;

	private String receiverCity;

	private String receiverAddress;

	private Double prepaidAmount;

	private Integer prepaidPaymethod;

	private Double collectAmount;

	private Double backpaidAmount;

	private Double totalAmount;

	private Integer transportTypeId;

	private Integer shippingMethodId;

	private Integer pickupMethodId;

	private Integer pickupState;

	private Double goodsPayment;

	private String releasEcondItion;

	private String smsmobileNo;

	private String deliveryPwd;

	private String backBillNo;

	private String backBillRemark;

	private Integer totalQuantity;

	private Double totalWeight;

	private Double totalVolume;

	private Double totalGoodsValue;

	private Double totalFreight;

	private Double otherFee;

	private String remark;

	private String branchCode;

	private Integer creator;

	private Date createTime;

	private Integer state;

	private Date startTime;

	private Date endTime;

	private Integer auditState;

	private String childBillNo;

	private List<String> wayBillNos;

	private String branchCodes;

	private String goodsName;

	private String releaseCondition;

	private Integer prepaidAuditState;

	private Integer collectAuditState;

	private Integer troubleCount;

	private String innerCode;

	private Boolean isChildBillRequest;

	/**
	 * 获取内部编号（寄件网点为空时查本身与下属网点）
	 *
	 * @return innerCode 内部编号（寄件网点为空时查本身与下属网点）
	 */
	public String getInnerCode() {
		return innerCode;
	}

	/**
	 * 设置内部编号（寄件网点为空时查本身与下属网点）
	 * 
	 * @param innerCode 内部编号（寄件网点为空时查本身与下属网点）
	 */
	public void setInnerCode(String innerCode) {
		this.innerCode = innerCode;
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
	 * 获取运单编号：手动输入
	 *
	 * @return wayBillNo 运单编号：手动输入
	 */
	public String getWayBillNo() {
		return wayBillNo;
	}

	/**
	 * 设置运单编号：手动输入
	 * 
	 * @param wayBillNo 运单编号：手动输入
	 */
	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}

	/**
	 * 获取关联订单表，运单关联的订单号
	 *
	 * @return orderNo 关联订单表，运单关联的订单号
	 */
	public String getOrderNo() {
		return orderNo;
	}

	/**
	 * 设置关联订单表，运单关联的订单号
	 * 
	 * @param orderNo 关联订单表，运单关联的订单号
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 获取关联基础资料维护的网点信息表，默认是寄件网点的网点名称。
	 *
	 * @return senderBranch 关联基础资料维护的网点信息表，默认是寄件网点的网点名称。
	 */
	public String getSenderBranch() {
		return senderBranch;
	}

	/**
	 * 设置关联基础资料维护的网点信息表，默认是寄件网点的网点名称。
	 * 
	 * @param senderBranch 关联基础资料维护的网点信息表，默认是寄件网点的网点名称。
	 */
	public void setSenderBranch(String senderBranch) {
		this.senderBranch = senderBranch;
	}

	/**
	 * 获取寄件客户ID
	 *
	 * @return senderCustomerId 寄件客户ID
	 */
	public Integer getSenderCustomerId() {
		return senderCustomerId;
	}

	/**
	 * 设置寄件客户ID
	 * 
	 * @param senderCustomerId 寄件客户ID
	 */
	public void setSenderCustomerId(Integer senderCustomerId) {
		this.senderCustomerId = senderCustomerId;
	}

	/**
	 * 获取关联基础资料维护的客户信息表，加载寄件网点下的所有客户信息， 如果客户不存在则手动输入。 表中保存客户的名称。 自动带出联系人及联系人电话及地址信息。
	 *
	 * @return senderCustomer 客户名称
	 */
	public String getSenderCustomer() {
		return senderCustomer;
	}

	/**
	 * 设置关联基础资料维护的客户信息表，加载寄件网点下的所有客户信息，如果客户不存在则手动输入。 表中保存客户的名称。自动带出联系人及联系人电话及地址信息。
	 * 
	 * @param senderCustomer 设置关联基础资料维护的客户信息表，加载寄件网点下的所有客户信息，如果客户不存在则手动输入。 表中保存客户的名称。自动带出联系人及联系人电话及地址信息。
	 */
	public void setSenderCustomer(String senderCustomer) {
		this.senderCustomer = senderCustomer;
	}

	/**
	 * 获取可手动输入也可由寄件客户带出
	 *
	 * @return sender 可手动输入也可由寄件客户带出
	 */
	public String getSender() {
		return sender;
	}

	/**
	 * 设置可手动输入也可由寄件客户带出
	 * 
	 * @param sender 可手动输入也可由寄件客户带出
	 */
	public void setSender(String sender) {
		this.sender = sender;
	}

	/**
	 * 获取可手动输入也可由寄件客户带出
	 *
	 * @return senderTel 可手动输入也可由寄件客户带出
	 */
	public String getSenderTel() {
		return senderTel;
	}

	/**
	 * 设置可手动输入也可由寄件客户带出
	 * 
	 * @param senderTel 可手动输入也可由寄件客户带出
	 */
	public void setSenderTel(String senderTel) {
		this.senderTel = senderTel;
	}

	/**
	 * 获取寄件省
	 *
	 * @return senderProvince 寄件省
	 */
	public String getSenderProvince() {
		return senderProvince;
	}

	/**
	 * 设置寄件省
	 * 
	 * @param senderProvince 寄件省
	 */
	public void setSenderProvince(String senderProvince) {
		this.senderProvince = senderProvince;
	}

	/**
	 * 获取关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。
	 *
	 * @return senderCity 关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。
	 */
	public String getSenderCity() {
		return senderCity;
	}

	/**
	 * 设置关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。
	 * 
	 * @param senderCity 关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。
	 */
	public void setSenderCity(String senderCity) {
		this.senderCity = senderCity;
	}

	/**
	 * 获取可手动输入也可由寄件客户带出。
	 *
	 * @return pickupAddress 可手动输入也可由寄件客户带出。
	 */
	public String getPickupAddress() {
		return pickupAddress;
	}

	/**
	 * 设置可手动输入也可由寄件客户带出。
	 * 
	 * @param pickupAddress 可手动输入也可由寄件客户带出。
	 */
	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}

	/**
	 * 获取关联基础资料维护的员工信息表，加载寄件网点下的所有员工。
	 *
	 * @return pickupUserId 关联基础资料维护的员工信息表，加载寄件网点下的所有员工。
	 */
	public Integer getPickupUserId() {
		return pickupUserId;
	}

	/**
	 * 设置关联基础资料维护的员工信息表，加载寄件网点下的所有员工。
	 * 
	 * @param pickupUserId 关联基础资料维护的员工信息表，加载寄件网点下的所有员工。
	 */
	public void setPickupUserId(Integer pickupUserId) {
		this.pickupUserId = pickupUserId;
	}

	/**
	 * 获取关联基础资料维护的网点信息表，加载全部网点以供选择，可以由收件客户带出所属网点名称。
	 *
	 * @return receiverBranch 关联基础资料维护的网点信息表，加载全部网点以供选择，可以由收件客户带出所属网点名称。
	 */
	public String getReceiverBranch() {
		return receiverBranch;
	}

	/**
	 * 设置关联基础资料维护的网点信息表，加载全部网点以供选择，可以由收件客户带出所属网点名称。
	 * 
	 * @param receiverBranch 关联基础资料维护的网点信息表，加载全部网点以供选择，可以由收件客户带出所属网点名称。
	 */
	public void setReceiverBranch(String receiverBranch) {
		this.receiverBranch = receiverBranch;
	}

	/**
	 * 获取收件客户ID
	 *
	 * @return receiverCustomerId 收件客户ID
	 */
	public Integer getReceiverCustomerId() {
		return receiverCustomerId;
	}

	/**
	 * 设置收件客户ID
	 * 
	 * @param receiverCustomerId 收件客户ID
	 */
	public void setReceiverCustomerId(Integer receiverCustomerId) {
		this.receiverCustomerId = receiverCustomerId;
	}

	/**
	 * 获取关联基础资料维护的客户信息表，加载本网点定义的客户信息列表，如果客户不存在则手动输入。 表中保存客户的名称。自动带出客户对应的收件联系人和联系人电话及地址信息。
	 *
	 * @return receiverCustomer 关联基础资料维护的客户信息表，加载本网点定义的客户信息列表，如果客户不存在则手动输入。 表中保存客户的名称。自动带出客户对应的收件联系人和联系人电话及地址信息。
	 */
	public String getReceiverCustomer() {
		return receiverCustomer;
	}

	/**
	 * 设置关联基础资料维护的客户信息表，加载本网点定义的客户信息列表，如果客户不存在则手动输入。 表中保存客户的名称。自动带出客户对应的收件联系人和联系人电话及地址信息。
	 * 
	 * @param receiverCustomer 关联基础资料维护的客户信息表，加载本网点定义的客户信息列表，如果客户不存在则手动输入。 表中保存客户的名称。自动带出客户对应的收件联系人和联系人电话及地址信息。
	 */
	public void setReceiverCustomer(String receiverCustomer) {
		this.receiverCustomer = receiverCustomer;
	}

	/**
	 * 获取可手动输入也可由收件客户带出。
	 *
	 * @return receiver 可手动输入也可由收件客户带出。
	 */
	public String getReceiver() {
		return receiver;
	}

	/**
	 * 设置可手动输入也可由收件客户带出。
	 * 
	 * @param receiver 可手动输入也可由收件客户带出。
	 */
	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}

	/**
	 * 获取可手动输入也可由收件客户带出。
	 *
	 * @return receiverTel 可手动输入也可由收件客户带出。
	 */
	public String getReceiverTel() {
		return receiverTel;
	}

	/**
	 * 设置可手动输入也可由收件客户带出。
	 * 
	 * @param receiverTel 可手动输入也可由收件客户带出。
	 */
	public void setReceiverTel(String receiverTel) {
		this.receiverTel = receiverTel;
	}

	/**
	 * 获取收件省
	 *
	 * @return receiverProvince 收件省
	 */
	public String getReceiverProvince() {
		return receiverProvince;
	}

	/**
	 * 设置收件省
	 * 
	 * @param receiverProvince 收件省
	 */
	public void setReceiverProvince(String receiverProvince) {
		this.receiverProvince = receiverProvince;
	}

	/**
	 * 获取收件市
	 *
	 * @return receiverCity 收件市
	 */
	public String getReceiverCity() {
		return receiverCity;
	}

	/**
	 * 设置收件市
	 * 
	 * @param receiverCity 收件市
	 */
	public void setReceiverCity(String receiverCity) {
		this.receiverCity = receiverCity;
	}

	/**
	 * 获取收件地址
	 *
	 * @return receiverAddress 收件地址
	 */
	public String getReceiverAddress() {
		return receiverAddress;
	}

	/**
	 * 设置收件地址
	 * 
	 * @param receiverAddress 收件地址
	 */
	public void setReceiverAddress(String receiverAddress) {
		this.receiverAddress = receiverAddress;
	}

	/**
	 * 获取寄付的金额。 全名理解为：freight prepaid amount
	 *
	 * @return prepaidAmount 寄付的金额。 全名理解为：freight prepaid amount
	 */
	public Double getPrepaidAmount() {
		return prepaidAmount;
	}

	/**
	 * 设置寄付的金额。 全名理解为：freight prepaid amount
	 * 
	 * @param prepaidAmount 寄付的金额。 全名理解为：freight prepaid amount
	 */
	public void setPrepaidAmount(Double prepaidAmount) {
		this.prepaidAmount = prepaidAmount;
	}

	/**
	 * 获取寄付方式
	 *
	 * @return prepaidPaymethod 寄付方式
	 */
	public Integer getPrepaidPaymethod() {
		return prepaidPaymethod;
	}

	/**
	 * 设置寄付方式
	 * 
	 * @param prepaidPaymethod 寄付方式
	 */
	public void setPrepaidPaymethod(Integer prepaidPaymethod) {
		this.prepaidPaymethod = prepaidPaymethod;
	}

	/**
	 * 获取到付金额
	 *
	 * @return collectAmount 到付金额
	 */
	public Double getCollectAmount() {
		return collectAmount;
	}

	/**
	 * 设置到付金额
	 * 
	 * @param collectAmount 到付金额
	 */
	public void setCollectAmount(Double collectAmount) {
		this.collectAmount = collectAmount;
	}

	/**
	 * 获取回付金额
	 *
	 * @return backpaidAmount 回付金额
	 */
	public Double getBackpaidAmount() {
		return backpaidAmount;
	}

	/**
	 * 设置回付金额
	 * 
	 * @param backpaidAmount 回付金额
	 */
	public void setBackpaidAmount(Double backpaidAmount) {
		this.backpaidAmount = backpaidAmount;
	}

	/**
	 * 获取寄付金额、到付金额、回付金额的合计值，自动计算生成。
	 *
	 * @return totalAmount 寄付金额、到付金额、回付金额的合计值，自动计算生成。
	 */
	public Double getTotalAmount() {
		return totalAmount;
	}

	/**
	 * 设置寄付金额、到付金额、回付金额的合计值，自动计算生成。
	 * 
	 * @param totalAmount 寄付金额、到付金额、回付金额的合计值，自动计算生成。
	 */
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	/**
	 * 获取基础资料维护的运输类型
	 *
	 * @return transportTypeId 基础资料维护的运输类型
	 */
	public Integer getTransportTypeId() {
		return transportTypeId;
	}

	/**
	 * 设置基础资料维护的运输类型
	 * 
	 * @param transportTypeId 基础资料维护的运输类型
	 */
	public void setTransportTypeId(Integer transportTypeId) {
		this.transportTypeId = transportTypeId;
	}

	/**
	 * 获取送货方式ID
	 *
	 * @return shippingMethodId 送货方式ID
	 */
	public Integer getShippingMethodId() {
		return shippingMethodId;
	}

	/**
	 * 设置送货方式ID
	 * 
	 * @param shippingMethodId 送货方式ID
	 */
	public void setShippingMethodId(Integer shippingMethodId) {
		this.shippingMethodId = shippingMethodId;
	}

	/**
	 * 获取收货方式ID
	 *
	 * @return pickupMethodId 收货方式ID
	 */
	public Integer getPickupMethodId() {
		return pickupMethodId;
	}

	/**
	 * 设置收货方式ID
	 * 
	 * @param pickupMethodId 收货方式ID
	 */
	public void setPickupMethodId(Integer pickupMethodId) {
		this.pickupMethodId = pickupMethodId;
	}

	/**
	 * 获取代收的货款
	 *
	 * @return goodsPayment 代收的货款
	 */
	public Double getGoodsPayment() {
		return goodsPayment;
	}

	/**
	 * 设置代收的货款
	 * 
	 * @param goodsPayment 代收的货款
	 */
	public void setGoodsPayment(Double goodsPayment) {
		this.goodsPayment = goodsPayment;
	}

	/**
	 * 获取当货物到达一个网点，客户来取货时，必须满足的条件即放货条件，只有条件满足方可让客户取走货物。
	 *
	 * @return releasEcondItion 当货物到达一个网点，客户来取货时，必须满足的条件即放货条件，只有条件满足方可让客户取走货物。
	 */
	public String getReleasEcondItion() {
		return releasEcondItion;
	}

	/**
	 * 设置当货物到达一个网点，客户来取货时，必须满足的条件即放货条件，只有条件满足方可让客户取走货物。
	 * 
	 * @param releasEcondItion 当货物到达一个网点，客户来取货时，必须满足的条件即放货条件，只有条件满足方可让客户取走货物。
	 */
	public void setReleasEcondItion(String releasEcondItion) {
		this.releasEcondItion = releasEcondItion;
	}

	/**
	 * 获取短信通知手机号
	 *
	 * @return smsmobileNo 短信通知手机号
	 */
	public String getSmsmobileNo() {
		return smsmobileNo;
	}

	/**
	 * 设置短信通知手机号
	 * 
	 * @param smsmobileNo 短信通知手机号
	 */
	public void setSmsmobileNo(String smsmobileNo) {
		this.smsmobileNo = smsmobileNo;
	}

	/**
	 * 获取提货密码
	 *
	 * @return deliveryPwd 提货密码
	 */
	public String getDeliveryPwd() {
		return deliveryPwd;
	}

	/**
	 * 设置提货密码
	 * 
	 * @param deliveryPwd 提货密码
	 */
	public void setDeliveryPwd(String deliveryPwd) {
		this.deliveryPwd = deliveryPwd;
	}

	/**
	 * 获取回单号
	 *
	 * @return backBillNo 回单号
	 */
	public String getBackBillNo() {
		return backBillNo;
	}

	/**
	 * 设置回单号
	 * 
	 * @param backBillNo 回单号
	 */
	public void setBackBillNo(String backBillNo) {
		this.backBillNo = backBillNo;
	}

	/**
	 * 获取初始时不可以使用，只有回单类型是：其他附件，此项目方可使用。
	 *
	 * @return backBillRemark 初始时不可以使用，只有回单类型是：其他附件，此项目方可使用。
	 */
	public String getBackBillRemark() {
		return backBillRemark;
	}

	/**
	 * 设置初始时不可以使用，只有回单类型是：其他附件，此项目方可使用。
	 * 
	 * @param backBillRemark 初始时不可以使用，只有回单类型是：其他附件，此项目方可使用。
	 */
	public void setBackBillRemark(String backBillRemark) {
		this.backBillRemark = backBillRemark;
	}

	/**
	 * 获取运单明细表的货物件数总和
	 *
	 * @return totalQuantity 运单明细表的货物件数总和
	 */
	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	/**
	 * 设置运单明细表的货物件数总和
	 * 
	 * @param totalQuantity 运单明细表的货物件数总和
	 */
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	/**
	 * 获取运单明细表的货物重量总和
	 *
	 * @return totalWeight 运单明细表的货物重量总和
	 */
	public Double getTotalWeight() {
		return totalWeight;
	}

	/**
	 * 设置运单明细表的货物重量总和
	 * 
	 * @param totalWeight 运单明细表的货物重量总和
	 */
	public void setTotalWeight(Double totalWeight) {
		this.totalWeight = totalWeight;
	}

	/**
	 * 获取运单明细表的货物体积总和
	 *
	 * @return totalVolume 运单明细表的货物体积总和
	 */
	public Double getTotalVolume() {
		return totalVolume;
	}

	/**
	 * 设置运单明细表的货物体积总和
	 * 
	 * @param totalVolume 运单明细表的货物体积总和
	 */
	public void setTotalVolume(Double totalVolume) {
		this.totalVolume = totalVolume;
	}

	/**
	 * 获取运单明细表的货物价值总和
	 *
	 * @return totalGoodsValue 运单明细表的货物价值总和
	 */
	public Double getTotalGoodsValue() {
		return totalGoodsValue;
	}

	/**
	 * 设置运单明细表的货物价值总和
	 * 
	 * @param totalGoodsValue 运单明细表的货物价值总和
	 */
	public void setTotalGoodsValue(Double totalGoodsValue) {
		this.totalGoodsValue = totalGoodsValue;
	}

	/**
	 * 获取运单明细表的运费总和
	 *
	 * @return totalFreight 运单明细表的运费总和
	 */
	public Double getTotalFreight() {
		return totalFreight;
	}

	/**
	 * 设置运单明细表的运费总和
	 * 
	 * @param totalFreight 运单明细表的运费总和
	 */
	public void setTotalFreight(Double totalFreight) {
		this.totalFreight = totalFreight;
	}

	/**
	 * 获取运单明细表中除运费、中转费、派件费之外的费用总和
	 *
	 * @return otherFee 运单明细表中除运费、中转费、派件费之外的费用总和
	 */
	public Double getOtherFee() {
		return otherFee;
	}

	/**
	 * 设置运单明细表中除运费、中转费、派件费之外的费用总和
	 * 
	 * @param otherFee 运单明细表中除运费、中转费、派件费之外的费用总和
	 */
	public void setOtherFee(Double otherFee) {
		this.otherFee = otherFee;
	}

	/**
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置备注
	 * 
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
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
	 * 获取创建人
	 *
	 * @return creator 创建人
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 设置创建人
	 * 
	 * @param creator 创建人
	 */
	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	/**
	 * 获取创建时间
	 *
	 * @return createTime 创建时间
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置创建时间
	 * 
	 * @param createTime 创建时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取运单状态，下拉选项值包括以下：未审核，已审核，运输中，短驳中，已到达，配送中，已签收，作废。
	 *
	 * @return state 运单状态，下拉选项值包括以下：未审核，已审核，运输中，短驳中，已到达，配送中，已签收，作废。
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置运单状态，下拉选项值包括以下：未审核，已审核，运输中，短驳中，已到达，配送中，已签收，作废。
	 * 
	 * @param state 运单状态，下拉选项值包括以下：未审核，已审核，运输中，短驳中，已到达，配送中，已签收，作废。
	 */
	public void setState(Integer state) {
		this.state = state;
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

	/**
	 * 获取审核状态：0-未审核； 1-已审核
	 *
	 * @return auditstate 审核状态：0-未审核； 1-已审核
	 */
	public Integer getAuditState() {
		return auditState;
	}

	/**
	 * 设置审核状态：0-未审核； 1-已审核
	 * 
	 * @param auditstate 审核状态：0-未审核； 1-已审核
	 */
	public void setAuditState(Integer auditState) {
		this.auditState = auditState;
	}

	/**
	 * 获取目的地
	 *
	 * @return receiverDestination 目的地
	 */
	public String getReceiverDestination() {
		return receiverDestination;
	}

	/**
	 * 设置目的地
	 * 
	 * @param receiverDestination 目的地
	 */
	public void setReceiverDestination(String receiverDestination) {
		this.receiverDestination = receiverDestination;
	}

	/**
	 * 获取接货状态： 0—未接货； 1—已接货； 9—无需接货
	 *
	 * @return pickupState 接货状态
	 */
	public Integer getPickupState() {
		return pickupState;
	}

	/**
	 * 设置接货状态： 0—未接货； 1—已接货； 9—无需接货
	 * 
	 * @param pickupState 接货状态
	 */
	public void setPickupState(Integer pickupState) {
		this.pickupState = pickupState;
	}

	/**
	 * 获取子单号
	 *
	 * @return childBillNo 子单号
	 */
	public String getChildBillNo() {
		return childBillNo;
	}

	/**
	 * 设置子单号
	 * 
	 * @param childBillNo 子单号
	 */
	public void setChildBillNo(String childBillNo) {
		this.childBillNo = childBillNo;
	}

	/**
	 * 获取运单号集合
	 *
	 * @return wayBillNos 运单号集合
	 */
	public List<String> getWayBillNos() {
		return wayBillNos;
	}

	/**
	 * 设置运单号集合
	 * 
	 * @param wayBillNos 运单号集合
	 */
	public void setWayBillNos(List<String> wayBillNos) {
		this.wayBillNos = wayBillNos;
	}

	/**
	 * 获取库存表所在网点编号(当前位置)
	 *
	 * @return branchCodes 所在网点编号
	 */
	public String getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置库存表所在网点编号（当前位置）
	 * 
	 * @param branchCodes 所在网点编号
	 */
	public void setBranchCodes(String branchCodes) {
		this.branchCodes = branchCodes;
	}

	/**
	 * 获取货物名称
	 *
	 * @return goodsName 货物名称
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * 设置货物名称
	 * 
	 * @param goodsName 货物名称
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * 获取放货条件#当货物到达一个网点，客户来取货时，必须满足的条件即放货条件，只有条件满足方可让客户取走货物。
	 *
	 * @return releaseCondition 放货条件#当货物到达一个网点，客户来取货时，必须满足的条件即放货条件，只有条件满足方可让客户取走货物。
	 */
	public String getReleaseCondition() {
		return releaseCondition;
	}

	/**
	 * 设置放货条件#当货物到达一个网点，客户来取货时，必须满足的条件即放货条件，只有条件满足方可让客户取走货物。
	 * 
	 * @param releaseCondition 放货条件#当货物到达一个网点，客户来取货时，必须满足的条件即放货条件，只有条件满足方可让客户取走货物。
	 */
	public void setReleaseCondition(String releaseCondition) {
		this.releaseCondition = releaseCondition;
	}

	/**
	 * 获取寄付金额审核状态#可选值：0-未审核； 1-已审核
	 *
	 * @return prepaidAuditState 寄付金额审核状态#可选值：0-未审核； 1-已审核
	 */
	public Integer getPrepaidAuditState() {
		return prepaidAuditState;
	}

	/**
	 * 设置寄付金额审核状态#可选值：0-未审核； 1-已审核
	 *
	 * @param prepaidAuditState 寄付金额审核状态#可选值：0-未审核； 1-已审核
	 */
	public void setPrepaidAuditState(Integer prepaidAuditState) {
		this.prepaidAuditState = prepaidAuditState;
	}

	/**
	 * 获取到付金额审核状态#可选值：0-未审核； 1-已审核
	 *
	 * @return collectAuditState 到付金额审核状态#可选值：0-未审核； 1-已审核
	 */
	public Integer getCollectAuditState() {
		return collectAuditState;
	}

	/**
	 * 设置到付金额审核状态#可选值：0-未审核； 1-已审核
	 *
	 * @param collectAuditState 到付金额审核状态#可选值：0-未审核； 1-已审核
	 */
	public void setCollectAuditState(Integer collectAuditState) {
		this.collectAuditState = collectAuditState;
	}

	/**
	 * 获取问题件登记数#问题件每次登记时，此处+1；运单签收时，此处置0；问题件处理时，此处-1，不可以减为负数。
	 *
	 * @return troubleCount 问题件登记数#问题件每次登记时，此处+1；运单签收时，此处置0；问题件处理时，此处-1，不可以减为负数。
	 */
	public Integer getTroubleCount() {
		return troubleCount;
	}

	/**
	 * 设置问题件登记数#问题件每次登记时，此处+1；运单签收时，此处置0；问题件处理时，此处-1，不可以减为负数。
	 *
	 * @param troubleCount 问题件登记数#问题件每次登记时，此处+1；运单签收时，此处置0；问题件处理时，此处-1，不可以减为负数。
	 */
	public void setTroubleCount(Integer troubleCount) {
		this.troubleCount = troubleCount;
	}

	/**
	 * 子单号是否为必须字段
	 *
	 * @return isChildBillRequest [isChildBillRequest]
	 */
	public Boolean getIsChildBillRequest() {
		return isChildBillRequest;
	}

	/**
	 * 设置[isChildBillRequest]
	 * 
	 * @param isChildBillRequest [isChildBillRequest]
	 */
	public void setIsChildBillRequest(Boolean isChildBillRequest) {
		this.isChildBillRequest = isChildBillRequest;
	}

	@Override
	public String toString() {
		return "WayBill [tenantId=" + tenantId + ", wayBillNo=" + wayBillNo + ", orderNo=" + orderNo + ", state=" + state + "]";
	}
}
