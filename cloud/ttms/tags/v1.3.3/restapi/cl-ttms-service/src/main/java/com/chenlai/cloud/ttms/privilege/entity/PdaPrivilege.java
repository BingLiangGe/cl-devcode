/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 主菜单权限表
 * 
 * @author swing.luo
 */
public class PdaPrivilege extends AbstractStaticEntity {
	private static final long serialVersionUID = 8208699079260327808L;

	private Integer privilegeId;// 权限id

	private String privilegeCode;// 权限编码

	private String privilegeName;// 权限名称

	/**
	 * 获取 权限id
	 *
	 * @return privilegeId 权限id
	 */
	public Integer getPrivilegeId() {
		return privilegeId;
	}

	/**
	 * 设置 权限id
	 *
	 * @param privilegeId 权限id
	 */
	public void setPrivilegeId(Integer privilegeId) {
		this.privilegeId = privilegeId;
	}

	/**
	 * 获取 权限名称
	 *
	 * @return privilegeName 权限名称
	 */
	public String getPrivilegeName() {
		return privilegeName;
	}

	/**
	 * 设置 权限名称
	 *
	 * @param privilegeName 权限名称
	 */
	public void setPrivilegeName(String privilegeName) {
		this.privilegeName = privilegeName;
	}

	/**
	 * 
	 * 获取 权限编码
	 *
	 * @return
	 */
	public String getPrivilegeCode() {
		return privilegeCode;
	}

	/**
	 * 
	 * 设置 权限编码
	 *
	 * @param privilegeCode
	 */
	public void setPrivilegeCode(String privilegeCode) {
		this.privilegeCode = privilegeCode;
	}
}
