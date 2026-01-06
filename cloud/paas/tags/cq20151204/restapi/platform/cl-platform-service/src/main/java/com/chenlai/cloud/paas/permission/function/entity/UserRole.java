/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 用户角色关联实体类
 * 
 * @author swing.luo
 */
public class UserRole extends AbstractStaticEntity {

	private static final long serialVersionUID = 60818598964305701L;

	private Integer roleId;

	private Integer userId;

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
	 * 获取用户id
	 *
	 * @return userid 用户id
	 */
	public Integer getUserId() {
		return userId;
	}

	/**
	 * 设置用户id
	 *
	 * @param userid 用户id
	 */
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
}
