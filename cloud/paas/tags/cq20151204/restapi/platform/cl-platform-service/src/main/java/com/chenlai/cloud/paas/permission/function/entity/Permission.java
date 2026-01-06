/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 权限实体
 * 
 * @author swing.luo
 */
public class Permission extends AbstractStaticEntity {

	private static final long serialVersionUID = -166411124276746753L;

	private Integer permissionId;

	private Integer tenantId;

	private Integer ownerType;

	private String owner;

	private String boCode;

	private String actionCode;

	private Integer state;

	private String productCode;

	/**
	 * 获取权限id
	 *
	 * @return permissionId 权限id
	 */
	public Integer getPermissionId() {
		return permissionId;
	}

	/**
	 * 设置权限id
	 *
	 * @param permissionId 权限id
	 */
	public void setPermissionId(Integer permissionId) {
		this.permissionId = permissionId;
	}

	/**
	 * 获取租户id
	 *
	 * @return tenantId 租户id
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantId 租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取所属对象:1=user、2=role、3=网点编号
	 *
	 * @return ownerType 所属对象:1=user、2=role、3=网点编号
	 */
	public Integer getOwnerType() {
		return ownerType;
	}

	/**
	 * 设置所属对象:1=user、2=role、3=网点编号
	 *
	 * @param ownerType 所属对象:1=user、2=role、3=网点编号
	 */
	public void setOwnerType(Integer ownerType) {
		this.ownerType = ownerType;
	}

	/**
	 * 获取用户ID或角色ID或网点编号
	 *
	 * @return owner 用户ID或角色ID或网点编号
	 */
	public String getOwner() {
		return owner;
	}

	/**
	 * 设置用户ID或角色ID或网点编号
	 *
	 * @param owner 用户ID或角色ID或网点编号
	 */
	public void setOwner(String owner) {
		this.owner = owner;
	}

	/**
	 * 获取业务对象编码
	 *
	 * @return boCode 业务对象编码
	 */
	public String getBoCode() {
		return boCode;
	}

	/**
	 * 设置业务对象编码
	 *
	 * @param boCode 业务对象编码
	 */
	public void setBoCode(String boCode) {
		this.boCode = boCode;
	}

	/**
	 * 获取业务动作编码
	 *
	 * @return actionCode 业务动作编码
	 */
	public String getActionCode() {
		return actionCode;
	}

	/**
	 * 设置业务动作编码
	 *
	 * @param actionCode 业务动作编码
	 */
	public void setActionCode(String actionCode) {
		this.actionCode = actionCode;
	}

	/**
	 * 获取 状态 1=可用，0=禁用
	 *
	 * @return state 状态 1=可用，0=禁用
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置 状态 1=可用，0=禁用
	 *
	 * @param state 状态 1=可用，0=禁用
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取产品代码
	 *
	 * @return productCode 产品代码
	 */
	public String getProductCode() {
		return productCode;
	}

	/**
	 * 设置产品代码
	 * 
	 * @param productCode 产品代码
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}
}
