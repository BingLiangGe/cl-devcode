/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 配载单明细查询实体(也包括预配载确认实体)
 * 
 * @author infi.wang
 */
public class StowageMonitorDetail extends AbstractStaticEntity implements Serializable {
	private static final long serialVersionUID = 4350866781571183825L;

	private Integer tenantId;

	private String preStowageNo;

	private String truckNo;

	private String stowageType;

	private String jobType;

	private String stowageNo;

	private String transportJobNo;

	private Date etd;

	private Date eta;

	private String depatureBranch;

	private String viaBranch;

	private String targetBranch;

	private String vehicleSupplier;

	private String contactor;

	private String tel;

	private String vehicleNo;

	private String vehicleLicense;

	private String vehicleLicenseAttach;

	private String driver;

	private String drivingLicenseName;

	private String branchCode;

	private String remark;

	private int creator;

	private Date createTime;

	private Date startTime;

	private Date endTime;

	private List<String> depatureBranchs;

	private List<String> targetBranchs;

	private List<String> viaBranchs;

	private List<String> stowageNos;

	private Integer stowageAmount;

	private Integer transitAmount;

	private Integer stowageNotTransit;

	private Integer transitNotStowage;

	private String receiverCustomer;

	private String goodsName;

	private Integer totalQuantity;

	private Integer totalVolume;

	private Integer totalWeight;

	private String senderBranch;

	private String receiverDestination;

	private String receiverBranch;

	private String transPortTypeId;

	private String transPortTypeName;

	private String pickupMethodId;

	private String pickupMethodName;

	private String shippingMethodId;

	private String shippingMethodName;

	private String destinationName;

	private String wayBillNo;

	private Integer senderCustomerId;

	private String senderTel;

	private String pickupAddress;

	private Integer receiverCustomerId;

	private String receiverTel;

	private String receiverAddress;

	private String totalGoodsValue;

	private Date arrivalTime;

	private Date operateTimeConvert;

	private String staffCode;

	private List<String> billDetailIds;

	private String orderNo;

	public String getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public String getPreStowageNo() {
		return preStowageNo;
	}

	public void setPreStowageNo(String preStowageNo) {
		this.preStowageNo = preStowageNo;
	}

	public String getTruckNo() {
		return truckNo;
	}

	public void setTruckNo(String truckNo) {
		this.truckNo = truckNo;
	}

	public String getStowageType() {
		return stowageType;
	}

	public void setStowageType(String stowageType) {
		this.stowageType = stowageType;
	}

	public String getJobType() {
		return jobType;
	}

	public void setJobType(String jobType) {
		this.jobType = jobType;
	}

	public String getStowageNo() {
		return stowageNo;
	}

	public void setStowageNo(String stowageNo) {
		this.stowageNo = stowageNo;
	}

	public String getTransportJobNo() {
		return transportJobNo;
	}

	public void setTransportJobNo(String transportJobNo) {
		this.transportJobNo = transportJobNo;
	}

	public Date getEtd() {
		return etd;
	}

	public void setEtd(Date etd) {
		this.etd = etd;
	}

	public Date getEta() {
		return eta;
	}

	public void setEta(Date eta) {
		this.eta = eta;
	}

	public String getDepatureBranch() {
		return depatureBranch;
	}

	public void setDepatureBranch(String depatureBranch) {
		this.depatureBranch = depatureBranch;
	}

	public String getViaBranch() {
		return viaBranch;
	}

	public void setViaBranch(String viaBranch) {
		this.viaBranch = viaBranch;
	}

	public String getTargetBranch() {
		return targetBranch;
	}

	public void setTargetBranch(String targetBranch) {
		this.targetBranch = targetBranch;
	}

	public String getVehicleSupplier() {
		return vehicleSupplier;
	}

	public void setVehicleSupplier(String vehicleSupplier) {
		this.vehicleSupplier = vehicleSupplier;
	}

	public String getContactor() {
		return contactor;
	}

	public void setContactor(String contactor) {
		this.contactor = contactor;
	}

	public String getTel() {
		return tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public String getVehicleNo() {
		return vehicleNo;
	}

	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
	}

	public String getVehicleLicense() {
		return vehicleLicense;
	}

	public void setVehicleLicense(String vehicleLicense) {
		this.vehicleLicense = vehicleLicense;
	}

	public String getVehicleLicenseAttach() {
		return vehicleLicenseAttach;
	}

	public void setVehicleLicenseAttach(String vehicleLicenseAttach) {
		this.vehicleLicenseAttach = vehicleLicenseAttach;
	}

	public String getDriver() {
		return driver;
	}

	public void setDriver(String driver) {
		this.driver = driver;
	}

	public String getDrivingLicenseName() {
		return drivingLicenseName;
	}

	public void setDrivingLicenseName(String drivingLicenseName) {
		this.drivingLicenseName = drivingLicenseName;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public int getCreator() {
		return creator;
	}

	public void setCreator(int creator) {
		this.creator = creator;
	}

	public Date getCreateTime() {
		return createTime;
	}

	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	public List<String> getDepatureBranchs() {
		return depatureBranchs;
	}

	public void setDepatureBranchs(List<String> depatureBranchs) {
		this.depatureBranchs = depatureBranchs;
	}

	public List<String> getStowageNos() {
		return stowageNos;
	}

	public void setStowageNos(List<String> stowageNos) {
		this.stowageNos = stowageNos;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndTime() {
		return endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public Integer getStowageAmount() {
		return stowageAmount;
	}

	public void setStowageAmount(Integer stowageAmount) {
		this.stowageAmount = stowageAmount;
	}

	public Integer getTransitAmount() {
		return transitAmount;
	}

	public void setTransitAmount(Integer transitAmount) {
		this.transitAmount = transitAmount;
	}

	public Integer getStowageNotTransit() {
		return stowageNotTransit;
	}

	public void setStowageNotTransit(Integer stowageNotTransit) {
		this.stowageNotTransit = stowageNotTransit;
	}

	public Integer getTransitNotStowage() {
		return transitNotStowage;
	}

	public void setTransitNotStowage(Integer transitNotStowage) {
		this.transitNotStowage = transitNotStowage;
	}

	public String getReceiverCustomer() {
		return receiverCustomer;
	}

	public void setReceiverCustomer(String receiverCustomer) {
		this.receiverCustomer = receiverCustomer;
	}

	public String getGoodsName() {
		return goodsName;
	}

	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	public Integer getTotalVolume() {
		return totalVolume;
	}

	public void setTotalVolume(Integer totalVolume) {
		this.totalVolume = totalVolume;
	}

	public Integer getTotalWeight() {
		return totalWeight;
	}

	public void setTotalWeight(Integer totalWeight) {
		this.totalWeight = totalWeight;
	}

	public String getSenderBranch() {
		return senderBranch;
	}

	public void setSenderBranch(String senderBranch) {
		this.senderBranch = senderBranch;
	}

	public String getReceiverDestination() {
		return receiverDestination;
	}

	public void setReceiverDestination(String receiverDestination) {
		this.receiverDestination = receiverDestination;
	}

	public String getReceiverBranch() {
		return receiverBranch;
	}

	public void setReceiverBranch(String receiverBranch) {
		this.receiverBranch = receiverBranch;
	}

	public String getTransPortTypeId() {
		return transPortTypeId;
	}

	public void setTransPortTypeId(String transPortTypeId) {
		this.transPortTypeId = transPortTypeId;
	}

	public String getTransPortTypeName() {
		return transPortTypeName;
	}

	public void setTransPortTypeName(String transPortTypeName) {
		this.transPortTypeName = transPortTypeName;
	}

	public String getPickupMethodId() {
		return pickupMethodId;
	}

	public void setPickupMethodId(String pickupMethodId) {
		this.pickupMethodId = pickupMethodId;
	}

	public String getPickupMethodName() {
		return pickupMethodName;
	}

	public void setPickupMethodName(String pickupMethodName) {
		this.pickupMethodName = pickupMethodName;
	}

	public String getShippingMethodId() {
		return shippingMethodId;
	}

	public void setShippingMethodId(String shippingMethodId) {
		this.shippingMethodId = shippingMethodId;
	}

	public String getShippingMethodName() {
		return shippingMethodName;
	}

	public void setShippingMethodName(String shippingMethodName) {
		this.shippingMethodName = shippingMethodName;
	}

	public String getDestinationName() {
		return destinationName;
	}

	public void setDestinationName(String destinationName) {
		this.destinationName = destinationName;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getWayBillNo() {
		return wayBillNo;
	}

	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}

	public List<String> getTargetBranchs() {
		return targetBranchs;
	}

	public void setTargetBranchs(List<String> targetBranchs) {
		this.targetBranchs = targetBranchs;
	}

	public List<String> getViaBranchs() {
		return viaBranchs;
	}

	public void setViaBranchs(List<String> viaBranchs) {
		this.viaBranchs = viaBranchs;
	}

	public Integer getSenderCustomerId() {
		return senderCustomerId;
	}

	public void setSenderCustomerId(Integer senderCustomerId) {
		this.senderCustomerId = senderCustomerId;
	}

	public String getSenderTel() {
		return senderTel;
	}

	public void setSenderTel(String senderTel) {
		this.senderTel = senderTel;
	}

	public String getPickupAddress() {
		return pickupAddress;
	}

	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}

	public Integer getReceiverCustomerId() {
		return receiverCustomerId;
	}

	public void setReceiverCustomerId(Integer receiverCustomerId) {
		this.receiverCustomerId = receiverCustomerId;
	}

	public String getReceiverTel() {
		return receiverTel;
	}

	public void setReceiverTel(String receiverTel) {
		this.receiverTel = receiverTel;
	}

	public String getReceiverAddress() {
		return receiverAddress;
	}

	public void setReceiverAddress(String receiverAddress) {
		this.receiverAddress = receiverAddress;
	}

	public String getTotalGoodsValue() {
		return totalGoodsValue;
	}

	public void setTotalGoodsValue(String totalGoodsValue) {
		this.totalGoodsValue = totalGoodsValue;
	}

	public Date getArrivalTime() {
		return arrivalTime;
	}

	public void setArrivalTime(Date arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	public Date getOperateTimeConvert() {
		return operateTimeConvert;
	}

	public void setOperateTimeConvert(Date operateTimeConvert) {
		this.operateTimeConvert = operateTimeConvert;
	}

	public String getStaffCode() {
		return staffCode;
	}

	public void setStaffCode(String staffCode) {
		this.staffCode = staffCode;
	}

	public List<String> getBillDetailIds() {
		return billDetailIds;
	}

	public void setBillDetailIds(List<String> billDetailIds) {
		this.billDetailIds = billDetailIds;
	}

}
