/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.service;

import java.util.List;

import com.chenlai.cloud.paas.permission.function.entity.Role;

/**
 * 角色Service接口
 *
 * @author swing.luo
 */
public interface IRoleService {

	/**
	 *
	 * 新增角色
	 *
	 * @param role
	 */
	public void save(List<Role> roles);

	/**
	 *
	 * 根据网点编号查询
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编码
	 */
	public List<Role> findRoleByBranch(Integer tenantId, String branchCode);

	/**
	 *
	 * 根据角色id批量查询
	 *
	 * @param tenantId 租户ID
	 * @param roleId 角色ID
	 */
	public List<Role> findByRoleIds(Integer tenantId, List<Integer> roleIds);

	/**
	 *
	 * 保存角色的权限信息，角色与用户关联信息
	 *
	 * @param tenantId 租户id
	 * @param roleId 角色id
	 * @param bocodes 业务对象编号
	 * @param actioncodes 业务动作编号
	 * @param userIds 用户编号
	 */
	public void saveRoleData(Integer tenantId, Integer roleId, String[] bocodes, String[] actioncodes, Integer[] userIds);

}
