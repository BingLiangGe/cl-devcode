/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.permission.function.entity.Role;

/**
 * 角色的Dao接口
 *
 * @author swing.luo
 */
public interface IRoleDao extends IPaasMarker {

	/**
	 *
	 * 新增角色
	 *
	 * @param role
	 */
	public void insert(Role role);

	/**
	 *
	 * 修改角色
	 *
	 * @param role
	 */
	public void update(Role role);

	/**
	 *
	 * 删除角色
	 *
	 * @param tenantId 租户ID
	 * @param roleId 角色ID
	 */
	public void delete(@Param(value = "tenantId") Integer tenantId, @Param(value = "roleId") Integer roleId);

	/**
	 *
	 * 根据网点编号查询角色列表
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 */
	public List<Role> findRoleByBranch(@Param(value = "tenantId") Integer tenantId, @Param(value = "branchCode") String branchCode);

	/**
	 *
	 * 根据角色id批量查询
	 *
	 * @param tenantId 租户ID
	 * @param roleIds 角色编号集合
	 */
	public List<Role> findByRoleIds(@Param(value = "tenantId") Integer tenantId, @Param(value = "roleIds") List<Integer> roleIds);
}
