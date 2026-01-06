/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 接货派车实体类
 * 
 * @author Lance.Lin
 */
public class PickupDispatch extends AbstractStaticEntity {

	private static final long serialVersionUID = -624016202732979363L;

	private Integer dispatchId;

	private Integer tenantId;

	private String dispatchNo;

	private String branchCode;

	private Integer vehicleSupplierId;

	private String vehicleSupplier;

	private String vehicleNo;

	private String driver;

	private String driverTel;

	private Date departureTime;

	private Date returnTime;

	private String pickupAddress;

	private Integer calFeeMode;

	private Integer bindOrderState;

	private String remark;

	private Integer creator;

	private Date createTime;

	private List<String> dispatchNos;

	private Date departureStartTime;

	private Date departureEndTime;

	private Date returntStartTime;

	private Date returntEndTime;

	/**
	 * 获取接货派车ID，主键自增长
	 *
	 * @return dispatchId 接货派车ID，主键自增长
	 */
	public Integer getDispatchId() {
		return dispatchId;
	}

	/**
	 * 设置接货派车ID，主键自增长
	 *
	 * @param dispatchId 接货派车ID，主键自增长
	 */
	public void setDispatchId(Integer dispatchId) {
		this.dispatchId = dispatchId;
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
	 * 获取出车编号
	 *
	 * @return dispatchNo 出车编号
	 */
	public String getDispatchNo() {
		return dispatchNo;
	}

	/**
	 * 设置出车编号
	 *
	 * @param dispatchNo 出车编号
	 */
	public void setDispatchNo(String dispatchNo) {
		this.dispatchNo = dispatchNo;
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
	 * 获取出车时间
	 *
	 * @return departureTime 出车时间
	 */
	public Date getDepartureTime() {
		return departureTime;
	}

	/**
	 * 设置出车时间
	 *
	 * @param departureTime 出车时间
	 */
	public void setDepartureTime(Date departureTime) {
		this.departureTime = departureTime;
	}

	/**
	 * 获取返回时间
	 *
	 * @return returnTime 返回时间
	 */
	public Date getReturnTime() {
		return returnTime;
	}

	/**
	 * 设置返回时间
	 *
	 * @param returnTime 返回时间
	 */
	public void setReturnTime(Date returnTime) {
		this.returnTime = returnTime;
	}

	/**
	 * 获取接货地
	 *
	 * @return pickupAddress 接货地
	 */
	public String getPickupAddress() {
		return pickupAddress;
	}

	/**
	 * 设置接货地
	 *
	 * @param pickupAddress 接货地
	 */
	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}

	/**
	 * 获取计费方式：1：体积，2：重量，3：件数
	 *
	 * @return calFeeMode 计费方式：1：体积，2：重量，3：件数
	 */
	public Integer getCalFeeMode() {
		return calFeeMode;
	}

	/**
	 * 设置计费方式：1：体积，2：重量，3：件数
	 *
	 * @param calFeeMode 计费方式：1：体积，2：重量，3：件数
	 */
	public void setCalFeeMode(Integer calFeeMode) {
		this.calFeeMode = calFeeMode;
	}

	/**
	 * 获取绑定运单状态：0-未绑定； 1-已绑定
	 *
	 * @return bindOrderState 绑定运单状态：0-未绑定； 1-已绑定
	 */
	public Integer getBindOrderState() {
		return bindOrderState;
	}

	/**
	 * 设置绑定运单状态：0-未绑定； 1-已绑定
	 *
	 * @param bindOrderState 绑定运单状态：0-未绑定； 1-已绑定
	 */
	public void setBindOrderState(Integer bindOrderState) {
		this.bindOrderState = bindOrderState;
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
	 * 获取出车编号集合
	 *
	 * @return dispatchNos 出车编号集合
	 */
	public List<String> getDispatchNos() {
		return dispatchNos;
	}

	/**
	 * 设置出车编号集合
	 *
	 * @param dispatchNos 出车编号集合
	 */
	public void setDispatchNos(List<String> dispatchNos) {
		this.dispatchNos = dispatchNos;
	}

	/**
	 * 获取出车时间区间上限
	 *
	 * @return departureStartTime 出车时间区间上限
	 */
	public Date getDepartureStartTime() {
		return departureStartTime;
	}

	/**
	 * 设置出车时间区间上限
	 *
	 * @param departureStartTime 出车时间区间上限
	 */
	public void setDepartureStartTime(Date departureStartTime) {
		this.departureStartTime = departureStartTime;
	}

	/**
	 * 获取出车时间区间上限
	 *
	 * @return departureEndTime 出车时间区间上限
	 */
	public Date getDepartureEndTime() {
		return departureEndTime;
	}

	/**
	 * 设置出车时间区间上限
	 *
	 * @param departureEndTime 出车时间区间上限
	 */
	public void setDepartureEndTime(Date departureEndTime) {
		this.departureEndTime = departureEndTime;
	}

	/**
	 * 获取返回时间区间上限
	 *
	 * @return returntStartTime 返回时间区间上限
	 */
	public Date getReturntStartTime() {
		return returntStartTime;
	}

	/**
	 * 设置返回时间区间上限
	 *
	 * @param returntStartTime 返回时间区间上限
	 */
	public void setReturntStartTime(Date returntStartTime) {
		this.returntStartTime = returntStartTime;
	}

	/**
	 * 获取返回时间区间上限
	 *
	 * @return returntEndTime 返回时间区间上限
	 */
	public Date getReturntEndTime() {
		return returntEndTime;
	}

	/**
	 * 设置返回时间区间上限
	 *
	 * @param returntEndTime 返回时间区间上限
	 */
	public void setReturntEndTime(Date returntEndTime) {
		this.returntEndTime = returntEndTime;
	}
}
