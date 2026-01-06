/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.delivery;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;
import com.chenlai.cloud.tms.delivery.fee.DeliveryFee;
import com.chenlai.cloud.tms.stock.Stock;

/**
 * 送货实体类
 * 
 * @author jerry.chen
 */
public class Delivery extends AbstractStaticEntity {

	private static final long serialVersionUID = 9045334742642761477L;

	private Integer tenantId;

	private String deliveryNo;

	private Integer vehicleSupplierId;

	private String vehicleSupplier;

	private String driver;

	private String vehicleNo;

	private String driverTel;

	private Date deliveryTime;

	private Date backBillTime;

	private String branchCode;

	private String remark;

	private Integer creator;

	private Date createTime;

	private Integer state;

	private String truckNo;

	private Date deliveryTimeStart;

	private Date deliveryTimeEnd;

	private List<Stock> deliveryDetails;

	private List<DeliveryFee> deliveryFees;

	/**
	 * 获取送货费用明细
	 *
	 * @return deliveryFees 送货费用明细
	 */
	public List<DeliveryFee> getDeliveryFees() {
		return deliveryFees;
	}

	/**
	 * 设置送货费用明细
	 * 
	 * @param deliveryFees 送货费用明细
	 */
	public void setDeliveryFees(List<DeliveryFee> deliveryFees) {
		this.deliveryFees = deliveryFees;
	}

	/**
	 * 获取送货明细子数据集
	 *
	 * @return deliveryDetails 送货明细子数据集
	 */
	public List<Stock> getDeliveryDetails() {
		return deliveryDetails;
	}

	/**
	 * 设置送货明细子数据集
	 * 
	 * @param deliveryDetails 送货明细子数据集
	 */
	public void setDeliveryDetails(List<Stock> deliveryDetails) {
		this.deliveryDetails = deliveryDetails;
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
	 * 获取车辆编号
	 *
	 * @return truckNo 车辆编号
	 */
	public String getTruckNo() {
		return truckNo;
	}

	/**
	 * 设置车辆编号
	 * 
	 * @param deliveryNo 车辆编号
	 */
	public void setTruckNo(String truckNo) {
		this.truckNo = truckNo;
	}

	/**
	 * 获取送货编号,根据单号规则产生
	 *
	 * @return deliveryNo 送货编号,根据单号规则产生
	 */
	public String getDeliveryNo() {
		return deliveryNo;
	}

	/**
	 * 设置送货编号,根据单号规则产生
	 * 
	 * @param deliveryNo 送货编号,根据单号规则产生
	 */
	public void setDeliveryNo(String deliveryNo) {
		this.deliveryNo = deliveryNo;
	}

	/**
	 * 获取车辆供应商ID
	 *
	 * @return vehicleSupplierId 车辆供应商ID
	 */
	public Integer getVehicleSupplierId() {
		return vehicleSupplierId;
	}

	/**
	 * 设置车辆供应商ID
	 * 
	 * @param vehicleSupplierId 车辆供应商ID
	 */
	public void setVehicleSupplierId(Integer vehicleSupplierId) {
		this.vehicleSupplierId = vehicleSupplierId;
	}

	/**
	 * 获取车辆供应商名称
	 *
	 * @return vehicleSupplier 车辆供应商名称
	 */
	public String getVehicleSupplier() {
		return vehicleSupplier;
	}

	/**
	 * 设置车辆供应商名称
	 * 
	 * @param vehicleSupplier 车辆供应商名称
	 */
	public void setVehicleSupplier(String vehicleSupplier) {
		this.vehicleSupplier = vehicleSupplier;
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
	 * 获取回单时间
	 *
	 * @return backBillTime 回单时间
	 */
	public Date getBackBillTime() {
		return backBillTime;
	}

	/**
	 * 设置回单时间
	 * 
	 * @param backBillTime 回单时间
	 */
	public void setBackBillTime(Date backBillTime) {
		this.backBillTime = backBillTime;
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
	 * @return creatTime 创建时间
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
	 * 获取送货状态
	 *
	 * @return state 1:已登记,2:已确认
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置送货状态
	 * 
	 * @param state 1:已登记,2:已确认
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
}
