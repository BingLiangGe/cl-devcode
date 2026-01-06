/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.delivery.detail;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 送货登记明细
 * 
 * @author jerry.chen
 */
public class DeliveryDetail extends AbstractStaticEntity {

	private static final long serialVersionUID = 7940590841171106642L;

	private Integer tenantId;

	private String deliveryNo;

	private String wayBillNo;

	private Integer billDetailId;

	private Integer quantity;

	private double volume;

	private double weight;

	private List<String> wayBillNos;

	/***** 送货主信息 *****/

	private Integer vehicleSupplierId;

	private String driver;

	private String vehicleNo;

	private String driverTel;

	private Date deliveryTime;

	private String branchCode;

	private Date deliveryTimeStart;

	private Date deliveryTimeEnd;

	/***** 运单信息 *****/

	private Integer receiverCustomerId;

	private String receiverCustomer;

	private String receiver;

	private String receiverTel;

	private String receiverProvince;

	private String receiverCity;

	private String receiverAddress;

	private Integer senderCustomerId;

	private String receiverDestination;

	private String senderCustomer;

	private Date senderTime;

	private String sender;

	private String senderTel;

	private String senderProvince;

	private String senderCity;

	private String senderBranch;

	private String pickupAddress;

	private Integer state;

	private double goodsPayment;

	private double collectAmount;

	private double totalAmount;

	private String backBillNo;

	private String backBillRemark;

	/***** 运单货物明细信息 *****/

	private String goodsName;

	private Integer packageType;

	private Date goodsArrivalDate;

	private String vehicleSupplier;

	private Integer currStock;

	/**
	 * 获取 当前库存
	 *
	 * @return currStock 当前库存
	 */
	public Integer getCurrStock() {
		return currStock;
	}

	/**
	 * 设置 当前库存
	 *
	 * @param currStock 当前库存
	 */
	public void setCurrStock(Integer currStock) {
		this.currStock = currStock;
	}

	/**
	 * 获取车辆供应商
	 *
	 * @return vehicleSupplier 车辆供应商
	 */
	public String getVehicleSupplier() {
		return vehicleSupplier;
	}

	/**
	 * 设置车辆供应商
	 *
	 * @param vehicleSupplier 车辆供应商
	 */
	public void setVehicleSupplier(String vehicleSupplier) {
		this.vehicleSupplier = vehicleSupplier;
	}

	/**
	 * 获取费用总和
	 *
	 * @return totalAmount 费用总和
	 */
	public double getTotalAmount() {
		return totalAmount;
	}

	/**
	 * 设置费用总和
	 *
	 * @param totalAmount 费用总和
	 */
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	/**
	 * 获取回单备注
	 *
	 * @return backBillRemark 回单备注
	 */
	public String getBackBillRemark() {
		return backBillRemark;
	}

	/**
	 * 设置回单备注
	 *
	 * @param backBillRemark 回单备注
	 */
	public void setBackBillRemark(String backBillRemark) {
		this.backBillRemark = backBillRemark;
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
	 * 获取代收
	 *
	 * @return goodsPayment 代收
	 */
	public double getGoodsPayment() {
		return goodsPayment;
	}

	/**
	 * 设置代收
	 *
	 * @param goodsPayment 代收
	 */
	public void setGoodsPayment(double goodsPayment) {
		this.goodsPayment = goodsPayment;
	}

	/**
	 * 获取到付
	 *
	 * @return collectAmount 到付
	 */
	public double getCollectAmount() {
		return collectAmount;
	}

	/**
	 * 设置到付
	 *
	 * @param collectAmount 到付
	 */
	public void setCollectAmount(double collectAmount) {
		this.collectAmount = collectAmount;
	}

	/**
	 * 获取包装类型
	 *
	 * @return packageType 包装类型
	 */
	public Integer getPackageType() {
		return packageType;
	}

	/**
	 * 设置包装类型
	 *
	 * @param packageType 包装类型
	 */
	public void setPackageType(Integer packageType) {
		this.packageType = packageType;
	}

	/**
	 * 获取寄件时间
	 *
	 * @return senderTime 寄件时间
	 */
	public Date getSenderTime() {
		return senderTime;
	}

	/**
	 * 设置寄件时间
	 *
	 * @param senderTime 寄件时间
	 */
	public void setSenderTime(Date senderTime) {
		this.senderTime = senderTime;
	}

	/**
	 * 获取运单状态
	 *
	 * @return state 运单状态
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置运单状态
	 *
	 * @param state 运单状态
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取送货开始时间
	 *
	 * @return deliveryTimeStart 送货开始时间
	 */
	public Date getDeliveryTimeStart() {
		return deliveryTimeStart;
	}

	/**
	 * 设置送货开始时间
	 *
	 * @param deliveryTimeStart 送货开始时间
	 */
	public void setDeliveryTimeStart(Date deliveryTimeStart) {
		this.deliveryTimeStart = deliveryTimeStart;
	}

	/**
	 * 获取送货结束时间
	 *
	 * @return deliveryTimeEnd 送货结束时间
	 */
	public Date getDeliveryTimeEnd() {
		return deliveryTimeEnd;
	}

	/**
	 * 设置送货结束时间
	 *
	 * @param deliveryTimeEnd 送货结束时间
	 */
	public void setDeliveryTimeEnd(Date deliveryTimeEnd) {
		this.deliveryTimeEnd = deliveryTimeEnd;
	}

	/**
	 * 获取到达时间
	 *
	 * @return goodsArrivalDate 到达时间
	 */
	public Date getGoodsArrivalDate() {
		return goodsArrivalDate;
	}

	/**
	 * 设置到达时间
	 *
	 * @param goodsArrivalDate 到达时间
	 */
	public void setGoodsArrivalDate(Date goodsArrivalDate) {
		this.goodsArrivalDate = goodsArrivalDate;
	}

	/**
	 * 获取批量运单号
	 *
	 * @return wayBillNos 批量运单号
	 */
	public List<String> getWayBillNos() {
		return wayBillNos;
	}

	/**
	 * 设置批量运单号
	 *
	 * @param wayBillNos 批量运单号
	 */
	public void setWayBillNos(List<String> wayBillNos) {
		this.wayBillNos = wayBillNos;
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
	 * 获取收件客户
	 *
	 * @return receiverCustomerId 收件客户
	 */
	public Integer getReceiverCustomerId() {
		return receiverCustomerId;
	}

	/**
	 * 设置收件客户
	 *
	 * @param receiverCustomerId 收件客户
	 */
	public void setReceiverCustomerId(Integer receiverCustomerId) {
		this.receiverCustomerId = receiverCustomerId;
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
	 * 获取收件人
	 *
	 * @return receiver 收件人
	 */
	public String getReceiver() {
		return receiver;
	}

	/**
	 * 设置收件人
	 *
	 * @param receiver 收件人
	 */
	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}

	/**
	 * 获取收件人电话
	 *
	 * @return receiverTel 收件人电话
	 */
	public String getReceiverTel() {
		return receiverTel;
	}

	/**
	 * 设置收件人电话
	 *
	 * @param receiverTel 收件人电话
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
	 * 获取收件城市
	 *
	 * @return receiverCity 收件城市
	 */
	public String getReceiverCity() {
		return receiverCity;
	}

	/**
	 * 设置收件城市
	 *
	 * @param receiverCity 收件城市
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
	 * 获取寄件客户
	 *
	 * @return senderCustomerId 寄件客户
	 */
	public Integer getSenderCustomerId() {
		return senderCustomerId;
	}

	/**
	 * 设置寄件客户
	 *
	 * @param senderCustomerId 寄件客户
	 */
	public void setSenderCustomerId(Integer senderCustomerId) {
		this.senderCustomerId = senderCustomerId;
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
	 * 获取寄件人电话
	 *
	 * @return senderTel 寄件人电话
	 */
	public String getSenderTel() {
		return senderTel;
	}

	/**
	 * 设置寄件人电话
	 *
	 * @param senderTel 寄件人电话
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
	 * 获取寄件城市
	 *
	 * @return senderCity 寄件城市
	 */
	public String getSenderCity() {
		return senderCity;
	}

	/**
	 * 设置寄件城市
	 *
	 * @param senderCity 寄件城市
	 */
	public void setSenderCity(String senderCity) {
		this.senderCity = senderCity;
	}

	/**
	 * 获取寄件网点
	 *
	 * @return senderBranch 寄件网点
	 */
	public String getSenderBranch() {
		return senderBranch;
	}

	/**
	 * 设置寄件网点
	 *
	 * @param senderBranch 寄件网点
	 */
	public void setSenderBranch(String senderBranch) {
		this.senderBranch = senderBranch;
	}

	/**
	 * 获取寄件地址
	 *
	 * @return pickupAddress 寄件地址
	 */
	public String getPickupAddress() {
		return pickupAddress;
	}

	/**
	 * 设置寄件地址
	 *
	 * @param pickupAddress 寄件地址
	 */
	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}

	/**
	 * 获取车辆供应商
	 *
	 * @return vehicleSupplierId 车辆供应商
	 */
	public Integer getVehicleSupplierId() {
		return vehicleSupplierId;
	}

	/**
	 * 设置车辆供应商
	 *
	 * @param vehicleSupplierId 车辆供应商
	 */
	public void setVehicleSupplierId(Integer vehicleSupplierId) {
		this.vehicleSupplierId = vehicleSupplierId;
	}

	/**
	 * 获取司机
	 *
	 * @return driver 司机
	 */
	public String getDriver() {
		return driver;
	}

	/**
	 * 设置司机
	 *
	 * @param driver 司机
	 */
	public void setDriver(String driver) {
		this.driver = driver;
	}

	/**
	 * 获取车牌号
	 *
	 * @return vehicleNo 车牌号
	 */
	public String getVehicleNo() {
		return vehicleNo;
	}

	/**
	 * 设置车牌号
	 *
	 * @param vehicleNo 车牌号
	 */
	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
	}

	/**
	 * 获取司机电话
	 *
	 * @return driverTel 司机电话
	 */
	public String getDriverTel() {
		return driverTel;
	}

	/**
	 * 设置司机电话
	 *
	 * @param driverTel 司机电话
	 */
	public void setDriverTel(String driverTel) {
		this.driverTel = driverTel;
	}

	/**
	 * 获取送货时间
	 *
	 * @return deliveryTime 送货时间
	 */
	public Date getDeliveryTime() {
		return deliveryTime;
	}

	/**
	 * 设置送货时间
	 *
	 * @param deliveryTime 送货时间
	 */
	public void setDeliveryTime(Date deliveryTime) {
		this.deliveryTime = deliveryTime;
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
	 * 获取送货编号
	 *
	 * @return deliveryNo 送货编号
	 */
	public String getDeliveryNo() {
		return deliveryNo;
	}

	/**
	 * 设置送货编号
	 * 
	 * @param deliveryNo 送货编号
	 */
	public void setDeliveryNo(String deliveryNo) {
		this.deliveryNo = deliveryNo;
	}

	/**
	 * 获取运单编号
	 *
	 * @return wayBillNo 运单编号
	 */
	public String getWayBillNo() {
		return wayBillNo;
	}

	/**
	 * 设置运单编号
	 * 
	 * @param wayBillNo 运单编号
	 */
	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}

	/**
	 * 获取运单明细ID
	 *
	 * @return billDetailId 运单明细ID
	 */
	public Integer getBillDetailId() {
		return billDetailId;
	}

	/**
	 * 设置运单明细ID
	 * 
	 * @param billdetailid 运单明细ID
	 */
	public void setBillDetailId(Integer billDetailId) {
		this.billDetailId = billDetailId;
	}

	/**
	 * 获取件数
	 *
	 * @return quantity 件数
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置件数
	 * 
	 * @param quantity 件数
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取体积
	 *
	 * @return volume 体积
	 */
	public double getVolume() {
		return volume;
	}

	/**
	 * 设置体积
	 * 
	 * @param volume 体积
	 */
	public void setVolume(double volume) {
		this.volume = volume;
	}

	/**
	 * 获取重量
	 *
	 * @return weight 重量
	 */
	public double getWeight() {
		return weight;
	}

	/**
	 * 设置重量
	 * 
	 * @param weight 重量
	 */
	public void setWeight(double weight) {
		this.weight = weight;
	}

	/**
	 * 获取 网点编号
	 *
	 * @return branchCode 网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置 网点编号
	 *
	 * @param branchCode 网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}
}
