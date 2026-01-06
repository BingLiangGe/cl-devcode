/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.service;

import java.util.List;

import com.chenlai.cloud.ttms.base.ITTMSBaseService;

/**
 * 租户角色授权Service
 * 
 * @author swing.luo
 */
public interface IPdaRolePrivilegeService extends ITTMSBaseService {

	/**
	 * 
	 * 根据角色id查询权限编号
	 *
	 * @param roleId
	 * @return privilegeIds 权限id集合
	 */
	public List<Integer> findByRole(Integer roleId);

	/**
	 * 
	 * 根据角色id删除
	 *
	 * @param roleId
	 */
	public void deleteByRole(Integer roleId);

	/**
	 * 
	 * 根据权限id删除
	 *
	 * @param privilegeId
	 */
	public void deleteByPrivilege(Integer privilegeId);

	/**
	 * 
	 * 删除租户下指定的权限
	 *
	 * @param tenantId
	 * @param privilegeId
	 */
	public void deleteTenantPrivilege(Integer tenantId, Integer privilegeId);

	/**
	 * 
	 * 保存角色的权限
	 *
	 * @param roleId
	 * @param privilegeId
	 */
	public void save(Integer roleId, Integer[] privilegeIds);

}
