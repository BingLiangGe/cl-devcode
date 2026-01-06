/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.entity;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 租户权限
 * 
 * @author swing.luo
 */
public class PdaTenantPrivilege extends AbstractStaticEntity {

	private static final long serialVersionUID = -6357234834527344265L;

	private Integer tenantId;

	private List<Integer> privilegeIds;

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
	 * 获取 权限编号
	 *
	 * @return privilegeIds 权限编号
	 */
	public List<Integer> getPrivilegeIds() {
		return privilegeIds;
	}

	/**
	 * 设置 权限编号
	 *
	 * @param privilegeIds 权限编号
	 */
	public void setPrivilegeIds(List<Integer> privilegeIds) {
		this.privilegeIds = privilegeIds;
	}
}
