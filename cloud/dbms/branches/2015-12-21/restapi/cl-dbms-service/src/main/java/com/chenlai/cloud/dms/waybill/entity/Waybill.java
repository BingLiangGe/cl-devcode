/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * EMS运单
 * 
 * @author swing.luo
 */
public class Waybill extends AbstractStaticEntity {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	private String waybillNo;

	private Integer tenantId;

	private String orderNo;

	private String senderBranch;

	private Integer senderCustomerId;

	private String senderCustomer;

	private String sender;

	private String senderTel;

	private String senderProvince;

	private String senderCity;

	private Integer pickupMethodId;

	private Integer pickupState;

	private String pickupAddress;

	private String pickupUserCode;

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

	private Integer prepaidPayMethod;

	private Double collectAmount;

	private Double backPaidAmount;

	private Double totalAmount;

	private Integer transportTypeId;

	private Integer shippingMethodId;

	private Double goodsPayment;

	private String releaseCondition;

	private String smsMobileNo;

	private String deliveryPwd;

	private Integer backBillState;

	private String backBillNo;

	private String backBillRemark;

	private String subBackBillNo;

	private Integer totalQuantity;

	private Double totalWeight;

	private Double totalVolume;

	private Double totalGoodsValue;

	private Double totalFreight;

	private Double otherFee;

	private String remark;

	private String branchCode;

	private String creatorCode;

	private java.util.Date createTime;

	private Integer state;

	private Integer auditState;

	private Integer prepaidAuditState;

	private Integer collectAuditState;

	private Integer troublecount;

	private Integer version;

	private String createBranch;

	private Double insureMoney;

	private Double premium;

	private String routeNo;

	private String freightPaymethod;

	private String goodsPaymethod;

	private Double calWeight;

	private java.util.Date sendTime;

	private String goodsName;

	private String goodsType;

	private String settlementCenter;

	private Integer userId;

	private Double apDeliveryFee;

	private Double arGoodsPaymentFee;

	private Double arCollectFee;

	private Double arTransferFee;

	/**
	 * 设置运单编号#手动输入
	 *
	 * @param waybillNo 运单编号#手动输入
	 */
	public void setWaybillNo(String waybillNo) {
		this.waybillNo = waybillNo;
	}

	/**
	 * 获取运单编号#手动输入
	 *
	 * @return waybillNo 运单编号#手动输入
	 */
	public String getWaybillNo() {
		return this.waybillNo;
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
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return this.tenantId;
	}

	/**
	 * 设置订单编号#关联订单表，运单关联的订单号。多个订单号之间用逗号（,）分隔。
	 *
	 * @param orderNo 订单编号#关联订单表，运单关联的订单号。多个订单号之间用逗号（,）分隔。
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 获取订单编号#关联订单表，运单关联的订单号。多个订单号之间用逗号（,）分隔。
	 *
	 * @return orderNo 订单编号#关联订单表，运单关联的订单号。多个订单号之间用逗号（,）分隔。
	 */
	public String getOrderNo() {
		return this.orderNo;
	}

	/**
	 * 设置寄件网点编号#关联基础资料维护的网点信息表，默认是寄件网点的网点名称。
	 *
	 * @param senderBranch 寄件网点编号#关联基础资料维护的网点信息表，默认是寄件网点的网点名称。
	 */
	public void setSenderBranch(String senderBranch) {
		this.senderBranch = senderBranch;
	}

	/**
	 * 获取寄件网点编号#关联基础资料维护的网点信息表，默认是寄件网点的网点名称。
	 *
	 * @return senderBranch 寄件网点编号#关联基础资料维护的网点信息表，默认是寄件网点的网点名称。
	 */
	public String getSenderBranch() {
		return this.senderBranch;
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
	 * 获取寄件客户ID
	 *
	 * @return senderCustomerId 寄件客户ID
	 */
	public Integer getSenderCustomerId() {
		return this.senderCustomerId;
	}

	/**
	 * 设置寄件客户名称#关联基础资料维护的客户信息表，加载寄件网点下的所有客户信息，如果客户不存在则手动输入。表中保存客户的名称。自动带出联系人及联系人电话及地址信息。
	 *
	 * @param senderCustomer 寄件客户名称#关联基础资料维护的客户信息表，加载寄件网点下的所有客户信息，如果客户不存在则手动输入。表中保存客户的名称。自动带出联系人及联系人电话及地址信息。
	 */
	public void setSenderCustomer(String senderCustomer) {
		this.senderCustomer = senderCustomer;
	}

	/**
	 * 获取寄件客户名称#关联基础资料维护的客户信息表，加载寄件网点下的所有客户信息，如果客户不存在则手动输入。表中保存客户的名称。自动带出联系人及联系人电话及地址信息。
	 *
	 * @return senderCustomer 寄件客户名称#关联基础资料维护的客户信息表，加载寄件网点下的所有客户信息，如果客户不存在则手动输入。表中保存客户的名称。自动带出联系人及联系人电话及地址信息。
	 */
	public String getSenderCustomer() {
		return this.senderCustomer;
	}

	/**
	 * 设置寄件联系人#可手动输入也可由寄件客户带出。
	 *
	 * @param sender 寄件联系人#可手动输入也可由寄件客户带出。
	 */
	public void setSender(String sender) {
		this.sender = sender;
	}

	/**
	 * 获取寄件联系人#可手动输入也可由寄件客户带出。
	 *
	 * @return sender 寄件联系人#可手动输入也可由寄件客户带出。
	 */
	public String getSender() {
		return this.sender;
	}

	/**
	 * 设置寄件联系人电话#可手动输入也可由寄件客户带出。
	 *
	 * @param senderTel 寄件联系人电话#可手动输入也可由寄件客户带出。
	 */
	public void setSenderTel(String senderTel) {
		this.senderTel = senderTel;
	}

	/**
	 * 获取寄件联系人电话#可手动输入也可由寄件客户带出。
	 *
	 * @return senderTel 寄件联系人电话#可手动输入也可由寄件客户带出。
	 */
	public String getSenderTel() {
		return this.senderTel;
	}

	/**
	 * 设置寄件省份
	 *
	 * @param senderProvince 寄件省份
	 */
	public void setSenderProvince(String senderProvince) {
		this.senderProvince = senderProvince;
	}

	/**
	 * 获取寄件省份
	 *
	 * @return senderProvince 寄件省份
	 */
	public String getSenderProvince() {
		return this.senderProvince;
	}

	/**
	 * 设置寄件城市#关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。
	 *
	 * @param senderCity 寄件城市#关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。
	 */
	public void setSenderCity(String senderCity) {
		this.senderCity = senderCity;
	}

	/**
	 * 获取寄件城市#关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。
	 *
	 * @return senderCity 寄件城市#关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。
	 */
	public String getSenderCity() {
		return this.senderCity;
	}

	/**
	 * 设置收货方式ID#基础资料维护的收货方式
	 *
	 * @param pickupMethodId 收货方式ID#基础资料维护的收货方式
	 */
	public void setPickupMethodId(Integer pickupMethodId) {
		this.pickupMethodId = pickupMethodId;
	}

	/**
	 * 获取收货方式ID#基础资料维护的收货方式
	 *
	 * @return pickupMethodId 收货方式ID#基础资料维护的收货方式
	 */
	public Integer getPickupMethodId() {
		return this.pickupMethodId;
	}

	/**
	 * 设置接货状态#可选值：0-未接货；1-已接货；9-无需接货
	 *
	 * @param pickupState 接货状态#可选值：0-未接货；1-已接货；9-无需接货
	 */
	public void setPickupState(Integer pickupState) {
		this.pickupState = pickupState;
	}

	/**
	 * 获取接货状态#可选值：0-未接货；1-已接货；9-无需接货
	 *
	 * @return pickupState 接货状态#可选值：0-未接货；1-已接货；9-无需接货
	 */
	public Integer getPickupState() {
		return this.pickupState;
	}

	/**
	 * 设置取件地址#可手动输入也可由寄件客户带出。
	 *
	 * @param pickupAddress 取件地址#可手动输入也可由寄件客户带出。
	 */
	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}

	/**
	 * 获取取件地址#可手动输入也可由寄件客户带出。
	 *
	 * @return pickupAddress 取件地址#可手动输入也可由寄件客户带出。
	 */
	public String getPickupAddress() {
		return this.pickupAddress;
	}

	/**
	 * 设置取件人ID#关联基础资料维护的员工信息表，加载寄件网点下的所有员工。
	 *
	 * @param pickupUserCode 取件人ID#关联基础资料维护的员工信息表，加载寄件网点下的所有员工。
	 */
	public void setPickupUserCode(String pickupUserCode) {
		this.pickupUserCode = pickupUserCode;
	}

	/**
	 * 获取取件人ID#关联基础资料维护的员工信息表，加载寄件网点下的所有员工。
	 *
	 * @return pickupUserCode 取件人ID#关联基础资料维护的员工信息表，加载寄件网点下的所有员工。
	 */
	public String getPickupUserCode() {
		return this.pickupUserCode;
	}

	/**
	 * 设置目的地编号
	 *
	 * @param receiverDestination 目的地编号
	 */
	public void setReceiverDestination(String receiverDestination) {
		this.receiverDestination = receiverDestination;
	}

	/**
	 * 获取目的地编号
	 *
	 * @return receiverDestination 目的地编号
	 */
	public String getReceiverDestination() {
		return this.receiverDestination;
	}

	/**
	 * 设置目的网点#关联基础资料维护的网点信息表，加载全部网点以供选择，可以由收件客户带出所属网点名称。
	 *
	 * @param receiverBranch 目的网点#关联基础资料维护的网点信息表，加载全部网点以供选择，可以由收件客户带出所属网点名称。
	 */
	public void setReceiverBranch(String receiverBranch) {
		this.receiverBranch = receiverBranch;
	}

	/**
	 * 获取目的网点#关联基础资料维护的网点信息表，加载全部网点以供选择，可以由收件客户带出所属网点名称。
	 *
	 * @return receiverBranch 目的网点#关联基础资料维护的网点信息表，加载全部网点以供选择，可以由收件客户带出所属网点名称。
	 */
	public String getReceiverBranch() {
		return this.receiverBranch;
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
	 * 获取收件客户ID
	 *
	 * @return receiverCustomerId 收件客户ID
	 */
	public Integer getReceiverCustomerId() {
		return this.receiverCustomerId;
	}

	/**
	 * 设置收件客户名称#关联基础资料维护的客户信息表，加载本网点定义的客户信息列表，如果客户不存在则手动输入。表中保存客户的名称。自动带出客户对应的收件联系人和联系人电话及地址信息。
	 *
	 * @param receiverCustomer 收件客户名称#关联基础资料维护的客户信息表，加载本网点定义的客户信息列表，如果客户不存在则手动输入。表中保存客户的名称。自动带出客户对应的收件联系人和联系人电话及地址信息。
	 */
	public void setReceiverCustomer(String receiverCustomer) {
		this.receiverCustomer = receiverCustomer;
	}

	/**
	 * 获取收件客户名称#关联基础资料维护的客户信息表，加载本网点定义的客户信息列表，如果客户不存在则手动输入。表中保存客户的名称。自动带出客户对应的收件联系人和联系人电话及地址信息。
	 *
	 * @return receiverCustomer 收件客户名称#关联基础资料维护的客户信息表，加载本网点定义的客户信息列表，如果客户不存在则手动输入。表中保存客户的名称。自动带出客户对应的收件联系人和联系人电话及地址信息。
	 */
	public String getReceiverCustomer() {
		return this.receiverCustomer;
	}

	/**
	 * 设置收件联系人#可手动输入也可由收件客户带出。
	 *
	 * @param receiver 收件联系人#可手动输入也可由收件客户带出。
	 */
	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}

	/**
	 * 获取收件联系人#可手动输入也可由收件客户带出。
	 *
	 * @return receiver 收件联系人#可手动输入也可由收件客户带出。
	 */
	public String getReceiver() {
		return this.receiver;
	}

	/**
	 * 设置收件联系人电话#可手动输入也可由收件客户带出。
	 *
	 * @param receiverTel 收件联系人电话#可手动输入也可由收件客户带出。
	 */
	public void setReceiverTel(String receiverTel) {
		this.receiverTel = receiverTel;
	}

	/**
	 * 获取收件联系人电话#可手动输入也可由收件客户带出。
	 *
	 * @return receiverTel 收件联系人电话#可手动输入也可由收件客户带出。
	 */
	public String getReceiverTel() {
		return this.receiverTel;
	}

	/**
	 * 设置收件省份
	 *
	 * @param receiverProvince 收件省份
	 */
	public void setReceiverProvince(String receiverProvince) {
		this.receiverProvince = receiverProvince;
	}

	/**
	 * 获取收件省份
	 *
	 * @return receiverProvince 收件省份
	 */
	public String getReceiverProvince() {
		return this.receiverProvince;
	}

	/**
	 * 设置收件城市#关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。
	 *
	 * @param receiverCity 收件城市#关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。
	 */
	public void setReceiverCity(String receiverCity) {
		this.receiverCity = receiverCity;
	}

	/**
	 * 获取收件城市#关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。
	 *
	 * @return receiverCity 收件城市#关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。
	 */
	public String getReceiverCity() {
		return this.receiverCity;
	}

	/**
	 * 设置收件地址#可手动输入也可由收件客户带出。
	 *
	 * @param receiverAddress 收件地址#可手动输入也可由收件客户带出。
	 */
	public void setReceiverAddress(String receiverAddress) {
		this.receiverAddress = receiverAddress;
	}

	/**
	 * 获取收件地址#可手动输入也可由收件客户带出。
	 *
	 * @return receiverAddress 收件地址#可手动输入也可由收件客户带出。
	 */
	public String getReceiverAddress() {
		return this.receiverAddress;
	}

	/**
	 * 设置寄付金额#全名理解为：freight prepaid amount
	 *
	 * @param prepaidAmount 寄付金额#全名理解为：freight prepaid amount
	 */
	public void setPrepaidAmount(Double prepaidAmount) {
		this.prepaidAmount = prepaidAmount;
	}

	/**
	 * 获取寄付金额#全名理解为：freight prepaid amount
	 *
	 * @return prepaidAmount 寄付金额#全名理解为：freight prepaid amount
	 */
	public Double getPrepaidAmount() {
		return this.prepaidAmount;
	}

	/**
	 * 设置支付方式ID#基础资料维护的支付方式
	 *
	 * @param prepaidPayMethod 支付方式ID#基础资料维护的支付方式
	 */
	public void setPrepaidPayMethod(Integer prepaidPayMethod) {
		this.prepaidPayMethod = prepaidPayMethod;
	}

	/**
	 * 获取支付方式ID#基础资料维护的支付方式
	 *
	 * @return prepaidPayMethod 支付方式ID#基础资料维护的支付方式
	 */
	public Integer getPrepaidPayMethod() {
		return this.prepaidPayMethod;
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
	 * 获取到付金额
	 *
	 * @return collectAmount 到付金额
	 */
	public Double getCollectAmount() {
		return this.collectAmount;
	}

	/**
	 * 设置回付金额
	 *
	 * @param backPaidAmount 回付金额
	 */
	public void setBackPaidAmount(Double backPaidAmount) {
		this.backPaidAmount = backPaidAmount;
	}

	/**
	 * 获取回付金额
	 *
	 * @return backPaidAmount 回付金额
	 */
	public Double getBackPaidAmount() {
		return this.backPaidAmount;
	}

	/**
	 * 设置合计#寄付金额、到付金额、回付金额的合计值，自动计算生成。
	 *
	 * @param totalAmount 合计#寄付金额、到付金额、回付金额的合计值，自动计算生成。
	 */
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	/**
	 * 获取合计#寄付金额、到付金额、回付金额的合计值，自动计算生成。
	 *
	 * @return totalAmount 合计#寄付金额、到付金额、回付金额的合计值，自动计算生成。
	 */
	public Double getTotalAmount() {
		return this.totalAmount;
	}

	/**
	 * 设置运输类型ID#基础资料维护的运输类型
	 *
	 * @param transportTypeId 运输类型ID#基础资料维护的运输类型
	 */
	public void setTransportTypeId(Integer transportTypeId) {
		this.transportTypeId = transportTypeId;
	}

	/**
	 * 获取运输类型ID#基础资料维护的运输类型
	 *
	 * @return transportTypeId 运输类型ID#基础资料维护的运输类型
	 */
	public Integer getTransportTypeId() {
		return this.transportTypeId;
	}

	/**
	 * 设置送货方式ID#基础资料维护的送货方式
	 *
	 * @param shippingMethodId 送货方式ID#基础资料维护的送货方式
	 */
	public void setShippingMethodId(Integer shippingMethodId) {
		this.shippingMethodId = shippingMethodId;
	}

	/**
	 * 获取送货方式ID#基础资料维护的送货方式
	 *
	 * @return shippingMethodId 送货方式ID#基础资料维护的送货方式
	 */
	public Integer getShippingMethodId() {
		return this.shippingMethodId;
	}

	/**
	 * 设置代收货款
	 *
	 * @param goodsPayment 代收货款
	 */
	public void setGoodsPayment(Double goodsPayment) {
		this.goodsPayment = goodsPayment;
	}

	/**
	 * 获取代收货款
	 *
	 * @return goodsPayment 代收货款
	 */
	public Double getGoodsPayment() {
		return this.goodsPayment;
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
	 * 获取放货条件#当货物到达一个网点，客户来取货时，必须满足的条件即放货条件，只有条件满足方可让客户取走货物。
	 *
	 * @return releaseCondition 放货条件#当货物到达一个网点，客户来取货时，必须满足的条件即放货条件，只有条件满足方可让客户取走货物。
	 */
	public String getReleaseCondition() {
		return this.releaseCondition;
	}

	/**
	 * 设置短信通知手机号
	 *
	 * @param smsMobileNo 短信通知手机号
	 */
	public void setSmsMobileNo(String smsMobileNo) {
		this.smsMobileNo = smsMobileNo;
	}

	/**
	 * 获取短信通知手机号
	 *
	 * @return smsMobileNo 短信通知手机号
	 */
	public String getSmsMobileNo() {
		return this.smsMobileNo;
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
	 * 获取提货密码
	 *
	 * @return deliveryPwd 提货密码
	 */
	public String getDeliveryPwd() {
		return this.deliveryPwd;
	}

	/**
	 * 设置回单状态#可选值：0-无需回单；1-未回单；2-回单中；3-已回单
	 *
	 * @param backBillState 回单状态#可选值：0-无需回单；1-未回单；2-回单中；3-已回单
	 */
	public void setBackBillState(Integer backBillState) {
		this.backBillState = backBillState;
	}

	/**
	 * 获取回单状态#可选值：0-无需回单；1-未回单；2-回单中；3-已回单
	 *
	 * @return backBillState 回单状态#可选值：0-无需回单；1-未回单；2-回单中；3-已回单
	 */
	public Integer getBackBillState() {
		return this.backBillState;
	}

	/**
	 * 设置回单号#回单状态为1未回单时有效
	 *
	 * @param backBillNo 回单号#回单状态为1未回单时有效
	 */
	public void setBackBillNo(String backBillNo) {
		this.backBillNo = backBillNo;
	}

	/**
	 * 获取回单号#回单状态为1未回单时有效
	 *
	 * @return backBillNo 回单号#回单状态为1未回单时有效
	 */
	public String getBackBillNo() {
		return this.backBillNo;
	}

	/**
	 * 设置回单备注##回单状态为1未回单时有效，记录回单类型及特殊要求
	 *
	 * @param backBillRemark 回单备注##回单状态为1未回单时有效，记录回单类型及特殊要求
	 */
	public void setBackBillRemark(String backBillRemark) {
		this.backBillRemark = backBillRemark;
	}

	/**
	 * 获取回单备注##回单状态为1未回单时有效，记录回单类型及特殊要求
	 *
	 * @return backBillRemark 回单备注##回单状态为1未回单时有效，记录回单类型及特殊要求
	 */
	public String getBackBillRemark() {
		return this.backBillRemark;
	}

	/**
	 * 设置子单号
	 *
	 * @param subBackBillNo 子单号
	 */
	public void setSubBackBillNo(String subBackBillNo) {
		this.subBackBillNo = subBackBillNo;
	}

	/**
	 * 获取子单号
	 *
	 * @return subBackBillNo 子单号
	 */
	public String getSubBackBillNo() {
		return this.subBackBillNo;
	}

	/**
	 * 设置总件数#运单明细表的货物件数总和
	 *
	 * @param totalQuantity 总件数#运单明细表的货物件数总和
	 */
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	/**
	 * 获取总件数#运单明细表的货物件数总和
	 *
	 * @return totalQuantity 总件数#运单明细表的货物件数总和
	 */
	public Integer getTotalQuantity() {
		return this.totalQuantity;
	}

	/**
	 * 设置总重量#运单明细表的货物重量总和
	 *
	 * @param totalWeight 总重量#运单明细表的货物重量总和
	 */
	public void setTotalWeight(Double totalWeight) {
		this.totalWeight = totalWeight;
	}

	/**
	 * 获取总重量#运单明细表的货物重量总和
	 *
	 * @return totalWeight 总重量#运单明细表的货物重量总和
	 */
	public Double getTotalWeight() {
		return this.totalWeight;
	}

	/**
	 * 设置总体积#运单明细表的货物体积总和
	 *
	 * @param totalVolume 总体积#运单明细表的货物体积总和
	 */
	public void setTotalVolume(Double totalVolume) {
		this.totalVolume = totalVolume;
	}

	/**
	 * 获取总体积#运单明细表的货物体积总和
	 *
	 * @return totalVolume 总体积#运单明细表的货物体积总和
	 */
	public Double getTotalVolume() {
		return this.totalVolume;
	}

	/**
	 * 设置总保价#运单明细表的货物价值总和
	 *
	 * @param totalGoodsValue 总保价#运单明细表的货物价值总和
	 */
	public void setTotalGoodsValue(Double totalGoodsValue) {
		this.totalGoodsValue = totalGoodsValue;
	}

	/**
	 * 获取总保价#运单明细表的货物价值总和
	 *
	 * @return totalGoodsValue 总保价#运单明细表的货物价值总和
	 */
	public Double getTotalGoodsValue() {
		return this.totalGoodsValue;
	}

	/**
	 * 设置总运费#运单明细表的运费总和
	 *
	 * @param totalFreight 总运费#运单明细表的运费总和
	 */
	public void setTotalFreight(Double totalFreight) {
		this.totalFreight = totalFreight;
	}

	/**
	 * 获取总运费#运单明细表的运费总和
	 *
	 * @return totalFreight 总运费#运单明细表的运费总和
	 */
	public Double getTotalFreight() {
		return this.totalFreight;
	}

	/**
	 * 设置其它费用#运单明细表中除运费、中转费、派件费之外的费用总和
	 *
	 * @param otherFee 其它费用#运单明细表中除运费、中转费、派件费之外的费用总和
	 */
	public void setOtherFee(Double otherFee) {
		this.otherFee = otherFee;
	}

	/**
	 * 获取其它费用#运单明细表中除运费、中转费、派件费之外的费用总和
	 *
	 * @return otherFee 其它费用#运单明细表中除运费、中转费、派件费之外的费用总和
	 */
	public Double getOtherFee() {
		return this.otherFee;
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
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return this.remark;
	}

	/**
	 * 设置当前所在网点编号
	 *
	 * @param branchCode 当前所在网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取当前所在网点编号
	 *
	 * @return branchCode 当前所在网点编号
	 */
	public String getBranchCode() {
		return this.branchCode;
	}

	/**
	 * 设置创建人
	 *
	 * @param creatorCode 创建人
	 */
	public void setCreatorCode(String creatorCode) {
		this.creatorCode = creatorCode;
	}

	/**
	 * 获取创建人
	 *
	 * @return creatorCode 创建人
	 */
	public String getCreatorCode() {
		return this.creatorCode;
	}

	/**
	 * 设置创建时间
	 *
	 * @param createTime 创建时间
	 */
	public void setCreateTime(java.util.Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取创建时间
	 *
	 * @return createTime 创建时间
	 */
	public java.util.Date getCreateTime() {
		return this.createTime;
	}

	/**
	 * 设置运单状态#可选值：10-已入库，20-运输中，30-短驳中，40-配送中，50-已签收
	 *
	 * @param state 运单状态#可选值：10-已入库，20-运输中，30-短驳中，40-配送中，50-已签收
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取运单状态#可选值：10-已入库，20-运输中，30-短驳中，40-配送中，50-已签收
	 *
	 * @return state 运单状态#可选值：10-已入库，20-运输中，30-短驳中，40-配送中，50-已签收
	 */
	public Integer getState() {
		return this.state;
	}

	/**
	 * 设置审核状态#可选值：0-未审核； 1-已审核
	 *
	 * @param auditState 审核状态#可选值：0-未审核； 1-已审核
	 */
	public void setAuditState(Integer auditState) {
		this.auditState = auditState;
	}

	/**
	 * 获取审核状态#可选值：0-未审核； 1-已审核
	 *
	 * @return auditState 审核状态#可选值：0-未审核； 1-已审核
	 */
	public Integer getAuditState() {
		return this.auditState;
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
	 * 获取寄付金额审核状态#可选值：0-未审核； 1-已审核
	 *
	 * @return prepaidAuditState 寄付金额审核状态#可选值：0-未审核； 1-已审核
	 */
	public Integer getPrepaidAuditState() {
		return this.prepaidAuditState;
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
	 * 获取到付金额审核状态#可选值：0-未审核； 1-已审核
	 *
	 * @return collectAuditState 到付金额审核状态#可选值：0-未审核； 1-已审核
	 */
	public Integer getCollectAuditState() {
		return this.collectAuditState;
	}

	/**
	 * 设置问题件处理件数#登记时加1； 处理时减1，最小为0；签收时直接置为0
	 *
	 * @param troublecount 问题件处理件数#登记时加1； 处理时减1，最小为0；签收时直接置为0
	 */
	public void setTroublecount(Integer troublecount) {
		this.troublecount = troublecount;
	}

	/**
	 * 获取问题件处理件数#登记时加1； 处理时减1，最小为0；签收时直接置为0
	 *
	 * @return troublecount 问题件处理件数#登记时加1； 处理时减1，最小为0；签收时直接置为0
	 */
	public Integer getTroublecount() {
		return this.troublecount;
	}

	/**
	 * 设置版本号#每次更新成功后加1
	 *
	 * @param version 版本号#每次更新成功后加1
	 */
	public void setVersion(Integer version) {
		this.version = version;
	}

	/**
	 * 获取版本号#每次更新成功后加1
	 *
	 * @return version 版本号#每次更新成功后加1
	 */
	public Integer getVersion() {
		return this.version;
	}

	/**
	 * 设置创建网点
	 *
	 * @param createBranch 创建网点
	 */
	public void setCreateBranch(String createBranch) {
		this.createBranch = createBranch;
	}

	/**
	 * 获取创建网点
	 *
	 * @return createBranch 创建网点
	 */
	public String getCreateBranch() {
		return this.createBranch;
	}

	/**
	 * 设置保价金额
	 *
	 * @param insuremoney 保价金额
	 */
	public void setInsureMoney(Double insureMoney) {
		this.insureMoney = insureMoney;
	}

	/**
	 * 获取保价金额
	 *
	 * @return insuremoney 保价金额
	 */
	public Double getInsureMoney() {
		return this.insureMoney;
	}

	/**
	 * 设置保费
	 *
	 * @param premium 保费
	 */
	public void setPremium(Double premium) {
		this.premium = premium;
	}

	/**
	 * 获取保费
	 *
	 * @return premium 保费
	 */
	public Double getPremium() {
		return this.premium;
	}

	/**
	 * 设置班次
	 *
	 * @param routeNo 班次
	 */
	public void setRouteNo(String routeNo) {
		this.routeNo = routeNo;
	}

	/**
	 * 获取班次
	 *
	 * @return routeNo 班次
	 */
	public String getRouteNo() {
		return this.routeNo;
	}

	/**
	 * 设置运费付款方式
	 *
	 * @param freightPaymethod 运费付款方式
	 */
	public void setFreightPaymethod(String freightPaymethod) {
		this.freightPaymethod = freightPaymethod;
	}

	/**
	 * 获取运费付款方式
	 *
	 * @return freightPaymethod 运费付款方式
	 */
	public String getFreightPaymethod() {
		return this.freightPaymethod;
	}

	/**
	 * 设置代收货款付款方式
	 *
	 * @param goodsPaymethod 代收货款付款方式
	 */
	public void setGoodsPaymethod(String goodsPaymethod) {
		this.goodsPaymethod = goodsPaymethod;
	}

	/**
	 * 获取代收货款付款方式
	 *
	 * @return goodsPaymethod 代收货款付款方式
	 */
	public String getGoodsPaymethod() {
		return this.goodsPaymethod;
	}

	/**
	 * 设置计费重量
	 *
	 * @param calWeight 计费重量
	 */
	public void setCalWeight(Double calWeight) {
		this.calWeight = calWeight;
	}

	/**
	 * 获取计费重量
	 *
	 * @return calWeight 计费重量
	 */
	public Double getCalWeight() {
		return this.calWeight;
	}

	/**
	 * 设置寄件时间
	 *
	 * @param sendTime 寄件时间
	 */
	public void setSendTime(java.util.Date sendTime) {
		this.sendTime = sendTime;
	}

	/**
	 * 获取寄件时间
	 *
	 * @return sendTime 寄件时间
	 */
	public java.util.Date getSendTime() {
		return this.sendTime;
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
	 * 获取货物名称
	 *
	 * @return goodsName 货物名称
	 */
	public String getGoodsName() {
		return this.goodsName;
	}

	/**
	 * 设置货物类型
	 *
	 * @param goodsType 货物类型
	 */
	public void setGoodsType(String goodsType) {
		this.goodsType = goodsType;
	}

	/**
	 * 获取货物类型
	 *
	 * @return goodsType 货物类型
	 */
	public String getGoodsType() {
		return this.goodsType;
	}

	/**
	 * 获取财务网点编码
	 *
	 * @return settlementCenter 财务网点编码
	 */
	public String getSettlementCenter() {
		return settlementCenter;
	}

	/**
	 * 设置财务网点编码
	 * 
	 * @param settlementCenter 财务网点编码
	 */
	public void setSettlementCenter(String settlementCenter) {
		this.settlementCenter = settlementCenter;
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
	 * 获取派件费
	 *
	 * @return apDeliveryFee 派件费
	 */
	public Double getApDeliveryFee() {
		return apDeliveryFee;
	}

	/**
	 * 设置派件费
	 * 
	 * @param apDeliveryFee 派件费
	 */
	public void setApDeliveryFee(Double apDeliveryFee) {
		this.apDeliveryFee = apDeliveryFee;
	}

	/**
	 * 获取货款手续费
	 *
	 * @return arGoodsPaymentFee 货款手续费
	 */
	public Double getArGoodsPaymentFee() {
		return arGoodsPaymentFee;
	}

	/**
	 * 设置货款手续费
	 * 
	 * @param arGoodsPaymentFee 货款手续费
	 */
	public void setArGoodsPaymentFee(Double arGoodsPaymentFee) {
		this.arGoodsPaymentFee = arGoodsPaymentFee;
	}

	/**
	 * 获取到付款手续费
	 *
	 * @return arCollectFee 到付款手续费
	 */
	public Double getArCollectFee() {
		return arCollectFee;
	}

	/**
	 * 设置到付款手续费
	 * 
	 * @param arCollectFee 到付款手续费
	 */
	public void setArCollectFee(Double arCollectFee) {
		this.arCollectFee = arCollectFee;
	}

	/**
	 * 获取中转费
	 *
	 * @return arTransferFee 中转费
	 */
	public Double getArTransferFee() {
		return arTransferFee;
	}

	/**
	 * 设置中转费
	 * 
	 * @param arTransferFee 中转费
	 */
	public void setArTransferFee(Double arTransferFee) {
		this.arTransferFee = arTransferFee;
	}
}
