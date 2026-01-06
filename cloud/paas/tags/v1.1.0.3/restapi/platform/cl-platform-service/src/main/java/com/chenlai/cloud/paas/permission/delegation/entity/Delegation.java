/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.delegation.entity;

/**
 * 
 * 权限指派实体类
 * 
 * @author swing.luo
 */
public class Delegation {

	private Integer tenantId;

	private Integer delegationId;

	private Integer fromUserId;

	private Integer toUserId;

	private java.util.Date startTime;

	private java.util.Date endTime;

	private Integer state;

	private java.util.Date createTime;

	/**
	 * 获取租户Id
	 *
	 * @return tenantId 租户Id
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户Id
	 *
	 * @param tenantId 租户Id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取流水号
	 *
	 * @return delegationId 流水号
	 */
	public Integer getDelegationId() {
		return delegationId;
	}

	/**
	 * 设置流水号
	 *
	 * @param delegationId 流水号
	 */
	public void setDelegationId(Integer delegationId) {
		this.delegationId = delegationId;
	}

	/**
	 * 获取来自用户Id
	 *
	 * @return fromUserId 来自用户Id
	 */
	public Integer getFromUserId() {
		return fromUserId;
	}

	/**
	 * 设置来自用户Id
	 *
	 * @param fromUserId 来自用户Id
	 */
	public void setFromUserId(Integer fromUserId) {
		this.fromUserId = fromUserId;
	}

	/**
	 * 获取指定用户Id
	 *
	 * @return toUserId 指定用户Id
	 */
	public Integer getToUserId() {
		return toUserId;
	}

	/**
	 * 设置指定用户Id
	 *
	 * @param toUserId 指定用户Id
	 */
	public void setToUserId(Integer toUserId) {
		this.toUserId = toUserId;
	}

	/**
	 * 获取开始时间
	 *
	 * @return startTime 开始时间
	 */
	public java.util.Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置开始时间
	 *
	 * @param startTime 开始时间
	 */
	public void setStartTime(java.util.Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 获取结束时间
	 *
	 * @return endTime 结束时间
	 */
	public java.util.Date getEndTime() {
		return endTime;
	}

	/**
	 * 设置结束时间
	 *
	 * @param endTime 结束时间
	 */
	public void setEndTime(java.util.Date endTime) {
		this.endTime = endTime;
	}

	/**
	 * 获取状态(1=可用，0=禁用)
	 *
	 * @return state 状态(1=可用，0=禁用)
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置状态(1=可用，0=禁用)
	 *
	 * @param state 状态(1=可用，0=禁用)
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取创建时间
	 *
	 * @return createTime 创建时间
	 */
	public java.util.Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置创建时间
	 *
	 * @param createTime 创建时间
	 */
	public void setCreateTime(java.util.Date createTime) {
		this.createTime = createTime;
	}
}
