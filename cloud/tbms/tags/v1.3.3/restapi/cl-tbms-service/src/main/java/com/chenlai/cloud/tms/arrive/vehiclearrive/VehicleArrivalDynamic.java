/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.vehiclearrive;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 车辆到达表动态实体类
 * 
 * @author infi.wang
 */
public class VehicleArrivalDynamic extends DynamicEntity {

	private static final long serialVersionUID = -1967097384704593390L;

	/**
	 * 获取[忽略车辆到达状态]
	 *
	 * @return ignoreArrivalState [忽略车辆到达状态]
	 */
	public Integer getIgnoreArrivalState() {
		return getValue("ignoreArrivalState");
	}

	/**
	 * 设置[忽略车辆到达状态]
	 * 
	 * @param ignoreArrivalState [忽略车辆到达状态]
	 */
	public void setIgnoreArrivalState(Integer ignoreArrivalState) {
		this.setValue("ignoreArrivalState", ignoreArrivalState);
	}

	/**
	 * 获取 [备注]
	 *
	 * @return remark [备注]
	 */
	public String getRemark() {
		return getValue("remark");
	}

	/**
	 * 设置 [备注]
	 *
	 * @param remark [备注]
	 */
	public void setRemark(String remark) {
		this.setValue("remark", remark);
	}

	/**
	 * 获取 [创建人]
	 *
	 * @return creator [创建人]
	 */
	public Integer getCreator() {
		return getValue("creator");
	}

	/**
	 * 设置 [创建人]
	 *
	 * @param creator [创建人]
	 */
	public void setCreator(Integer creator) {
		this.setValue("creator", creator);
	}

	/**
	 * 获取 [操作人]
	 *
	 * @return operator [操作人]
	 */
	public String getOperator() {
		return getValue("operator");
	}

	/**
	 * 设置 [操作人]
	 *
	 * @param operator [操作人]
	 */
	public void setOperator(String operator) {
		this.setValue("operator", operator);
	}

	/**
	 * 获取 [租户ID]
	 *
	 * @return tenantId [租户ID]
	 */
	public Integer getTenantId() {
		return getValue("tenantId");
	}

	/**
	 * 设置 [租户ID]
	 *
	 * @param tenantId [租户ID]
	 */
	public void setTenantId(Integer tenantId) {
		this.setValue("tenantId", tenantId);
	}

	/**
	 * 获取 [配载单号]
	 *
	 * @return stowageNo [配载单号]
	 */
	public String getStowageNo() {
		return getValue("stowageNo");
	}

	/**
	 * 设置 [配载单号]
	 *
	 * @param stowageNo [配载单号]
	 */
	public void setStowageNo(String stowageNo) {
		this.setValue("stowageNo", stowageNo);
	}

	/**
	 * 获取 [确认网点编号]
	 *
	 * @return branchCode [确认网点编号]
	 */
	public String getBranchCode() {
		return getValue("branchCode");
	}

	/**
	 * 设置 [确认网点编号]
	 *
	 * @param branchCode [确认网点编号]
	 */
	public void setBranchCode(String branchCode) {
		this.setValue("branchCode", branchCode);
	}

	/**
	 * 获取[创建时间]
	 *
	 * @return createTime [创建时间]
	 */
	public Date getCreateTime() {
		return getValue("createTime");
	}

	/**
	 * 设置[创建时间]
	 *
	 * @param createTime [创建时间]
	 */
	public void setCreateTime(Date createTime) {
		this.setValue("createTime", createTime);
	}

	/**
	 * 获取[到达时间]
	 *
	 * @return arrivalTime [到达时间]
	 */
	public Date getArrivalTime() {
		return getValue("arrivalTime");
	}

	/**
	 * 设置[到达时间]
	 *
	 * @param arrivalTime [到达时间]
	 */
	public void setArrivalTime(Date arrivalTime) {
		this.setValue("arrivalTime", arrivalTime);
	}

	/**
	 * 获取[操作时间]
	 *
	 * @return operateTime [操作时间]
	 */
	public Date getOperateTime() {
		return getValue("operateTime");
	}

	/**
	 * 设置[操作时间]
	 *
	 * @param operateTime [操作时间]
	 */
	public void setOperateTime(Date operateTime) {
		this.setValue("operateTime", operateTime);
	}

	/**
	 * 获取 [到达状态]
	 *
	 * @return arrivalState [到达状态]
	 */
	public Integer getArrivalState() {
		return getValue("arrivalState");
	}

	/**
	 * 设置 [到达状态]
	 *
	 * @param arrivalState [到达状态]
	 */
	public void setArrivalState(Integer arrivalState) {
		this.setValue("arrivalState", arrivalState);
	}

	/**
	 * 获取 [车辆到达ID]
	 *
	 * @return vehicleArrivalId [车辆到达ID]
	 */
	public Integer getVehicleArrivalId() {
		return getValue("vehicleArrivalId");
	}

	/**
	 * 设置 [车辆到达ID]
	 *
	 * @param vehicleArrivalId [车辆到达ID]
	 */
	public void setVehicleArrivalId(Integer vehicleArrivalId) {
		this.setValue("vehicleArrivalId", vehicleArrivalId);
	}
}
