/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.express.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 签收件扫描
 * 
 * @author swing.luo
 */
public class CollectBill extends AbstractStaticEntity {

	private static final long serialVersionUID = 1815742466949780681L;

	private Integer collectBillId;

	private Integer tenantId;

	private String staffCode;

	private String branchCode;

	private Date operationTime;

	private String deviceNo;

	private String billCode;

	private String childBillCode;

	private String senderBranch;

	private String receiverBranch;

	private String receiverDestination;

	private String senderCustomer;

	private String senderCustomerName;

	private String sender;

	private String senderTel;

	private String senderAddress;

	private String receiverCustomer;

	private String receiverCustomerName;

	private String receiver;

	private String receiverTel;

	private String receiverAddress;

	private String goodsName;

	private Integer packageTypeId;

	private String packageTypeCode;

	private Integer quantity;

	private Double totalWeight;

	private Double totalVolume;

	private Double goodsValue;

	private Double insurance;

	private Integer pickupMethodId;

	private String pickupMethodCode;

	private Integer payMethodId;

	private String payMethodCode;

	private Integer transportTypeId;

	private String transportTypeCode;

	private Integer currencyId;

	private String currencyCode;

	private Double totalFreight;

	private Double goodsPayment;

	private String backBillNo;

	private String waitforNotion;

	private String remarks;

	private Date updateTime;

	private Date operateTimeStart;

	private Date operateTimeEnd;

	private List<String> waybillNos;

	private Integer settlementTypeId;

	private String settlementTypeCode;

	private Integer shippingMethodId;

	private String shippingMethodCode;

	private String innerCode;
	
	private List<String> branchCodes;

	/**
	 * 获取内部编码
	 *
	 * @return innerCode 内部编码
	 */
	public String getInnerCode() {
		return innerCode;
	}

	/**
	 * 设置内部编码
	 *
	 * @param innerCode 内部编码
	 */
	public void setInnerCode(String innerCode) {
		this.innerCode = innerCode;
	}

	/**
	 * 获取[shippingMethodCode]
	 *
	 * @return shippingMethodCode [送货方式Code]
	 */
	public String getShippingMethodCode() {
		return shippingMethodCode;
	}

	/**
	 * 获取[settlementTypeCode]
	 *
	 * @return settlementTypeCode [结算类型编号]
	 */
	public String getSettlementTypeCode() {
		return settlementTypeCode;
	}

	/**
	 * 设置[settlementTypeCode]
	 * 
	 * @param settlementTypeCode [结算类型编号]
	 */
	public void setSettlementTypeCode(String settlementTypeCode) {
		this.settlementTypeCode = settlementTypeCode;
	}

	/**
	 * 设置[shippingMethodCode]
	 * 
	 * @param shippingMethodCode [送货方式Code]
	 */
	public void setShippingMethodCode(String shippingMethodCode) {
		this.shippingMethodCode = shippingMethodCode;
	}

	/**
	 * 获取[operateTimeStart]
	 *
	 * @return operateTimeStart [operateTimeStart]
	 */
	public Date getOperateTimeStart() {
		return operateTimeStart;
	}

	/**
	 * 设置[operateTimeStart]
	 * 
	 * @param operateTimeStart [operateTimeStart]
	 */
	public void setOperateTimeStart(Date operateTimeStart) {
		this.operateTimeStart = operateTimeStart;
	}

	/**
	 * 获取[operateTimeEnd]
	 *
	 * @return operateTimeEnd [operateTimeEnd]
	 */
	public Date getOperateTimeEnd() {
		return operateTimeEnd;
	}

	/**
	 * 设置[operateTimeEnd]
	 * 
	 * @param operateTimeEnd [operateTimeEnd]
	 */
	public void setOperateTimeEnd(Date operateTimeEnd) {
		this.operateTimeEnd = operateTimeEnd;
	}

	/**
	 * 获取[waybillNos]
	 *
	 * @return waybillNos [waybillNos]
	 */
	public List<String> getWaybillNos() {
		return waybillNos;
	}

	/**
	 * 设置[waybillNos]
	 * 
	 * @param waybillNos [waybillNos]
	 */
	public void setWaybillNos(List<String> waybillNos) {
		this.waybillNos = waybillNos;
	}

	/**
	 * 获取[子单号]
	 *
	 * @return childBillCode [子单号]
	 */
	public String getChildBillCode() {
		return childBillCode;
	}

	/**
	 * 设置[子单号]
	 * 
	 * @param childBillCode [子单号]
	 */
	public void setChildBillCode(String childBillCode) {
		this.childBillCode = childBillCode;
	}

	/**
	 * 获取[币种ID]
	 *
	 * @return currencyId [币种ID]
	 */
	public Integer getCurrencyId() {
		return currencyId;
	}

	/**
	 * 设置[币种ID]
	 * 
	 * @param currencyId [币种ID]
	 */
	public void setCurrencyId(Integer currencyId) {
		this.currencyId = currencyId;
	}

	/**
	 * 获取揽件表主键
	 *
	 * @return collectBillId 揽件表主键
	 */
	public Integer getCollectBillId() {
		return collectBillId;
	}

	/**
	 * 设置揽件表主键
	 *
	 * @param collectBillId 揽件表主键
	 */
	public void setCollectBillId(Integer collectBillId) {
		this.collectBillId = collectBillId;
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
	 * 获取操作人员编号
	 *
	 * @return staffCode 操作人员编号
	 */
	public String getStaffCode() {
		return staffCode;
	}

	/**
	 * 设置操作人员编号
	 *
	 * @param staffCode 操作人员编号
	 */
	public void setStaffCode(String staffCode) {
		this.staffCode = staffCode;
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
	 * 获取操作时间
	 *
	 * @return operationTime 操作时间
	 */
	public Date getOperationTime() {
		return operationTime;
	}

	/**
	 * 设置操作时间
	 *
	 * @param operationTime 操作时间
	 */
	public void setOperationTime(Date operationTime) {
		this.operationTime = operationTime;
	}

	/**
	 * 获取设备编号
	 *
	 * @return deviceNo 设备编号
	 */
	public String getDeviceNo() {
		return deviceNo;
	}

	/**
	 * 设置设备编号
	 *
	 * @param deviceNo 设备编号
	 */
	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}

	/**
	 * 获取运单号
	 *
	 * @return billCode 运单号
	 */
	public String getBillCode() {
		return billCode;
	}

	/**
	 * 设置运单号
	 *
	 * @param billCode 运单号
	 */
	public void setBillCode(String billCode) {
		this.billCode = billCode;
	}

	/**
	 * 获取寄件网点编号
	 *
	 * @return senderBranch 寄件网点编号
	 */
	public String getSenderBranch() {
		return senderBranch;
	}

	/**
	 * 设置寄件网点编号
	 *
	 * @param senderBranch 寄件网点编号
	 */
	public void setSenderBranch(String senderBranch) {
		this.senderBranch = senderBranch;
	}

	/**
	 * 获取目的网点编号
	 *
	 * @return receiverBranch 目的网点编号
	 */
	public String getReceiverBranch() {
		return receiverBranch;
	}

	/**
	 * 设置目的网点编号
	 *
	 * @param receiverBranch 目的网点编号
	 */
	public void setReceiverBranch(String receiverBranch) {
		this.receiverBranch = receiverBranch;
	}

	/**
	 * 获取目的地编号
	 *
	 * @return receiverDestination 目的地编号
	 */
	public String getReceiverDestination() {
		return receiverDestination;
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
	 * 获取寄件客户名称
	 *
	 * @return senderCustomerName 寄件客户名称
	 */
	public String getSenderCustomerName() {
		return senderCustomerName;
	}

	/**
	 * 设置寄件客户名称
	 *
	 * @param senderCustomerName 寄件客户名称
	 */
	public void setSenderCustomerName(String senderCustomerName) {
		this.senderCustomerName = senderCustomerName;
	}

	/**
	 * 获取寄件人
	 *
	 * @return sender 寄件人
	 */
	public String getSender() {
		return sender;
	}

	/**
	 * 设置寄件人
	 *
	 * @param sender 寄件人
	 */
	public void setSender(String sender) {
		this.sender = sender;
	}

	/**
	 * 获取寄件联系人电话
	 *
	 * @return senderTel 寄件联系人电话
	 */
	public String getSenderTel() {
		return senderTel;
	}

	/**
	 * 设置寄件联系人电话
	 *
	 * @param senderTel 寄件联系人电话
	 */
	public void setSenderTel(String senderTel) {
		this.senderTel = senderTel;
	}

	/**
	 * 获取寄件地址
	 *
	 * @return senderAddress 寄件地址
	 */
	public String getSenderAddress() {
		return senderAddress;
	}

	/**
	 * 设置寄件地址
	 *
	 * @param senderAddress 寄件地址
	 */
	public void setSenderAddress(String senderAddress) {
		this.senderAddress = senderAddress;
	}

	/**
	 * 获取收件客户
	 *
	 * @return receiverCustomer 收件客户
	 */
	public String getReceiverCustomer() {
		return receiverCustomer;
	}

	/**
	 * 设置收件客户
	 *
	 * @param receiverCustomer 收件客户
	 */
	public void setReceiverCustomer(String receiverCustomer) {
		this.receiverCustomer = receiverCustomer;
	}

	/**
	 * 获取收件客户名称
	 *
	 * @return receiverCustomerName 收件客户名称
	 */
	public String getReceiverCustomerName() {
		return receiverCustomerName;
	}

	/**
	 * 设置收件客户名称
	 *
	 * @param receiverCustomerName 收件客户名称
	 */
	public void setReceiverCustomerName(String receiverCustomerName) {
		this.receiverCustomerName = receiverCustomerName;
	}

	/**
	 * 获取收件联系人
	 *
	 * @return receiver 收件联系人
	 */
	public String getReceiver() {
		return receiver;
	}

	/**
	 * 设置收件联系人
	 *
	 * @param receiver 收件联系人
	 */
	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}

	/**
	 * 获取收件联系人电话
	 *
	 * @return receiverTel 收件联系人电话
	 */
	public String getReceiverTel() {
		return receiverTel;
	}

	/**
	 * 设置收件联系人电话
	 *
	 * @param receiverTel 收件联系人电话
	 */
	public void setReceiverTel(String receiverTel) {
		this.receiverTel = receiverTel;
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
	 * 获取包装类型ID
	 *
	 * @return packageTypeId 包装类型ID
	 */
	public Integer getPackageTypeId() {
		return packageTypeId;
	}

	/**
	 * 设置包装类型ID
	 *
	 * @param packageTypeId 包装类型ID
	 */
	public void setPackageTypeId(Integer packageTypeId) {
		this.packageTypeId = packageTypeId;
	}

	/**
	 * 获取总件数
	 *
	 * @return quantity 总件数
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置总件数
	 *
	 * @param quantity 总件数
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取总重量
	 *
	 * @return totalWeight 总重量
	 */
	public Double getTotalWeight() {
		return totalWeight;
	}

	/**
	 * 设置总重量
	 *
	 * @param totalWeight 总重量
	 */
	public void setTotalWeight(Double totalWeight) {
		this.totalWeight = totalWeight;
	}

	/**
	 * 获取总体积
	 *
	 * @return totalVolume 总体积
	 */
	public Double getTotalVolume() {
		return totalVolume;
	}

	/**
	 * 设置总体积
	 *
	 * @param totalVolume 总体积
	 */
	public void setTotalVolume(Double totalVolume) {
		this.totalVolume = totalVolume;
	}

	/**
	 * 获取保费
	 *
	 * @return insurance 保费
	 */
	public Double getInsurance() {
		return insurance;
	}

	/**
	 * 设置保费
	 *
	 * @param insurance 保费
	 */
	public void setInsurance(Double insurance) {
		this.insurance = insurance;
	}

	/**
	 * 获取收货方式
	 *
	 * @return pickupMethodId 收货方式
	 */
	public Integer getPickupMethodId() {
		return pickupMethodId;
	}

	/**
	 * 设置收货方式
	 *
	 * @param pickupMethodId 收货方式
	 */
	public void setPickupMethodId(Integer pickupMethodId) {
		this.pickupMethodId = pickupMethodId;
	}

	/**
	 * 获取支付方式
	 *
	 * @return payMethodId 支付方式
	 */
	public Integer getPayMethodId() {
		return payMethodId;
	}

	/**
	 * 设置支付方式
	 *
	 * @param payMethodId 支付方式
	 */
	public void setPayMethodId(Integer payMethodId) {
		this.payMethodId = payMethodId;
	}

	/**
	 * 获取运输类型
	 *
	 * @return transportTypeId 运输类型
	 */
	public Integer getTransportTypeId() {
		return transportTypeId;
	}

	/**
	 * 设置运输类型
	 *
	 * @param transportTypeId 运输类型
	 */
	public void setTransportTypeId(Integer transportTypeId) {
		this.transportTypeId = transportTypeId;
	}

	/**
	 * 获取币种
	 *
	 * @return currencyCode 币种
	 */
	public String getCurrencyCode() {
		return currencyCode;
	}

	/**
	 * 设置币种
	 *
	 * @param currencyCode 币种
	 */
	public void setCurrency(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	/**
	 * 获取总运费
	 *
	 * @return totalFreight 总运费
	 */
	public Double getTotalFreight() {
		return totalFreight;
	}

	/**
	 * 设置总运费
	 *
	 * @param totalFreight 总运费
	 */
	public void setTotalFreight(Double totalFreight) {
		this.totalFreight = totalFreight;
	}

	/**
	 * 获取代收货款
	 *
	 * @return goodsPayment 代收货款
	 */
	public Double getGoodsPayment() {
		return goodsPayment;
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
	 * 获取等通知放货
	 *
	 * @return waitforNotion 等通知放货
	 */
	public String getWaitforNotion() {
		return waitforNotion;
	}

	/**
	 * 设置等通知放货
	 *
	 * @param waitforNotion 等通知放货
	 */
	public void setWaitforNotion(String waitforNotion) {
		this.waitforNotion = waitforNotion;
	}

	/**
	 * 获取备注
	 *
	 * @return remarks 备注
	 */
	public String getRemarks() {
		return remarks;
	}

	/**
	 * 设置备注
	 *
	 * @param remarks 备注
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	/**
	 * 获取上传时间
	 *
	 * @return updateTime 上传时间
	 */
	public Date getUpdateTime() {
		return updateTime;
	}

	/**
	 * 设置上传时间
	 *
	 * @param updateTime 上传时间
	 */
	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	/**
	 * 获取包装类型编号
	 * 
	 * @return packageTypeCode 包装类型编号
	 */
	public String getPackageTypeCode() {
		return packageTypeCode;
	}

	/**
	 * 设置包装类型编号
	 * 
	 * @param packageTypeCode 包装类型编号
	 */
	public void setPackageTypeCode(String packageTypeCode) {
		this.packageTypeCode = packageTypeCode;
	}

	/**
	 * 获取报价金额
	 * 
	 * @return goodsValue 报价金额
	 */
	public Double getGoodsValue() {
		return goodsValue;
	}

	/**
	 * 设置报价金额
	 * 
	 * @param goodsValue 报价金额
	 */
	public void setGoodsValue(Double goodsValue) {
		this.goodsValue = goodsValue;
	}

	/**
	 * 获取收货方式编号
	 * 
	 * @return pickupMethodCode 收货方式编号
	 */
	public String getPickupMethodCode() {
		return pickupMethodCode;
	}

	/**
	 * 设置收货方式编号
	 * 
	 * @param pickupMethodCode 收货方式编号
	 */
	public void setPickupMethod(String pickupMethodCode) {
		this.pickupMethodCode = pickupMethodCode;
	}

	/**
	 * 获取支付方式编号
	 * 
	 * @return payMethodCode 支付方式编号
	 */
	public String getPayMethodCode() {
		return payMethodCode;
	}

	/**
	 * 设置支付方式编号
	 * 
	 * @param payMethodCode 支付方式编号
	 */
	public void setPayMethodCode(String payMethodCode) {
		this.payMethodCode = payMethodCode;
	}

	/**
	 * 获取运输方式编号
	 * 
	 * @return transportTypeCode 运输方式编号
	 */
	public String getTransportTypeCode() {
		return transportTypeCode;
	}

	/**
	 * 设置运输方式编号
	 * 
	 * @param transportTypeCode 运输方式编号
	 */
	public void setTransportTypeCode(String transportTypeCode) {
		this.transportTypeCode = transportTypeCode;
	}

	/**
	 * 获取结算类型Id
	 * 
	 * @return settlementTypeId 结算类型Id
	 */
	public Integer getSettlementTypeId() {
		return settlementTypeId;
	}

	/**
	 * 设置结算类型Id
	 * 
	 * @param settlementTypeId 结算类型Id
	 */
	public void setSettlementTypeId(Integer settlementTypeId) {
		this.settlementTypeId = settlementTypeId;
	}

	/**
	 * 获取送货方式Id
	 * 
	 * @return shippingMethodId 送货方式Id
	 */
	public Integer getShippingMethodId() {
		return shippingMethodId;
	}

	/**
	 * 设置送货方式Id
	 * 
	 * @param shippingMethodId 送货方式Id
	 */
	public void setShippingMethodId(Integer shippingMethodId) {
		this.shippingMethodId = shippingMethodId;
	}

	/**
	 * 查询条件限定两种branchCode
	 * 
	 * @return branchCodes 查询限定网点
	 */
	public List<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置 查询条件限定两种branchCode
	 * @param branchCodes 查询限定网点
	 */
	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}
	
}
