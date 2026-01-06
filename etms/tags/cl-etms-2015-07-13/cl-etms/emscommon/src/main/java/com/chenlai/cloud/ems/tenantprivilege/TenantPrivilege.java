/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.tenantprivilege;

/**
 * 租户权限
 * 
 * @author swing.luo
 */
public class TenantPrivilege {

	private Integer tenantPrivilegeId;

	private Integer tenantId;

	private Integer privilegeId;

	private Integer accessable;

	/**
	 * 获取主键
	 *
	 * @return tenantPrivilegeId 主键
	 */
	public Integer getTenantPrivilegeId() {
		return tenantPrivilegeId;
	}

	/**
	 * 设置主键
	 *
	 * @param tenantPrivilegeId 主键
	 */
	public void setTenantPrivilegeId(Integer tenantPrivilegeId) {
		this.tenantPrivilegeId = tenantPrivilegeId;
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
	 * 获取权限ID
	 *
	 * @return privilegeId 权限ID
	 */
	public Integer getPrivilegeId() {
		return privilegeId;
	}

	/**
	 * 设置权限ID
	 *
	 * @param privilegeId 权限ID
	 */
	public void setPrivilegeId(Integer privilegeId) {
		this.privilegeId = privilegeId;
	}

	/**
	 * 获取是否可见
	 *
	 * @return accessable 是否可见
	 */
	public Integer getAccessable() {
		return accessable;
	}

	/**
	 * 设置是否可见
	 *
	 * @param accessable 是否可见
	 */
	public void setAccessable(Integer accessable) {
		this.accessable = accessable;
	}
}
