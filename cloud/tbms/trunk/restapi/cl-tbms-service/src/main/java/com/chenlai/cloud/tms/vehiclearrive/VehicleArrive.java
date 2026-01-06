/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.vehiclearrive;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 车辆到达确认实体
 * 
 * @author Henry.liu
 */

public class VehicleArrive extends AbstractStaticEntity {
	private static final long serialVersionUID = 2089838381655097559L;

	private Integer vehicleArrivalId;

	private Integer tenantId;

	private String branchCode;

	private String stowageNo;

	private Date arrivalTime;

	private Integer arrivalState;

	private String operator;

	private Date operateTime;

	private String remark;

	private Integer creator;

	private Date createTime;

	/**
	 * 获取车辆到达ID 主键自增长
	 *
	 * @return vehicleArrivalId 车辆到达ID 主键自增长
	 */
	public Integer getVehicleArrivalId() {
		return vehicleArrivalId;
	}

	/**
	 * 设置车辆到达ID 主键自增长
	 * 
	 * @param vehicleArrivalId 车辆到达ID 主键自增长
	 */
	public void setVehicleArrivalId(Integer vehicleArrivalId) {
		this.vehicleArrivalId = vehicleArrivalId;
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
	 * 获取确认网点编号
	 *
	 * @return branchCode 确认网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置确认网点编号
	 * 
	 * @param branchCode 确认网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取配载单号
	 *
	 * @return stowageNo 配载单号
	 */
	public String getStowageNo() {
		return stowageNo;
	}

	/**
	 * 设置配载单号
	 * 
	 * @param stowageNo 配载单号
	 */
	public void setStowageNo(String stowageNo) {
		this.stowageNo = stowageNo;
	}

	/**
	 * 获取到达时间
	 *
	 * @return arrivalTime 到达时间
	 */
	public Date getArrivalTime() {
		return arrivalTime;
	}

	/**
	 * 设置到达时间
	 * 
	 * @param arrivalTime 到达时间
	 */
	public void setArrivalTime(Date arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	/**
	 * 获取到达状态
	 *
	 * @return arrivalState 到达状态 0-未到达； 1-已到达
	 */
	public Integer getArrivalState() {
		return arrivalState;
	}

	/**
	 * 设置到达状态
	 * 
	 * @param arrivalState 到达状态 0-未到达； 1-已到达
	 */
	public void setArrivalState(Integer arrivalState) {
		this.arrivalState = arrivalState;
	}

	/**
	 * 获取操作人
	 *
	 * @return operator 操作人
	 */
	public String getOperator() {
		return operator;
	}

	/**
	 * 设置操作人
	 * 
	 * @param operator 操作人
	 */
	public void setOperator(String operator) {
		this.operator = operator;
	}

	/**
	 * 获取操作时间
	 *
	 * @return operateTime 操作时间
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置操作时间
	 * 
	 * @param operateTime 操作时间
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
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
	 * 获取创建人ID
	 *
	 * @return creator 创建人ID
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 设置创建人ID
	 * 
	 * @param creator 创建人ID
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

	@Override
	public String toString() {
		return "VehicleArrive [vehicleArrivalId=" + vehicleArrivalId + ", tenantId=" + tenantId + ", branchCode=" + branchCode + ", stowageNo="
				+ stowageNo + ", arrivalTime=" + arrivalTime + ", arrivalState=" + arrivalState + ", operator=" + operator + ", operateTime="
				+ operateTime + ", remark=" + remark + ", creator=" + creator + ", createTime=" + createTime + "]";
	}

}
