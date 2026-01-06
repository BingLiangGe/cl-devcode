/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 角色
 * 
 * @author swing.luo
 */
public class PdaRole extends AbstractStaticEntity {
	private static final long serialVersionUID = 18524815402743531L;

	private Integer roleId;

	private String roleName;

	private Integer tenantId;

	private Integer[] privilegeIds;

	/**
	 * 获取角色id
	 *
	 * @return roleId 角色id
	 */
	public Integer getRoleId() {
		return roleId;
	}

	/**
	 * 设置角色id
	 *
	 * @param roleId 角色id
	 */
	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}

	/**
	 * 获取角色名
	 *
	 * @return roleName 角色名
	 */
	public String getRoleName() {
		return roleName;
	}

	/**
	 * 设置角色名
	 *
	 * @param roleName 角色名
	 */
	public void setRoleName(String roleName) {
		this.roleName = roleName;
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

	public Integer[] getPrivilegeIds() {
		return privilegeIds;
	}

	public void setPrivilegeIds(Integer[] privilegeIds) {
		this.privilegeIds = privilegeIds;
	}

}
