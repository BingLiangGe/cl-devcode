/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.role;

import java.util.List;

/**
 * 租户角色授权Service
 * 
 * @author swing.luo
 */
public interface IRoleService {

	/**
	 * 
	 * 查询租户角色列表
	 *
	 * @param tenantId 租户id
	 * @param isAppendPrivilege 是否需要设置 附加权限id
	 * @return
	 */
	public List<Role> findByTenant(Integer tenantId, boolean isAppendPrivilege);

	/**
	 * 
	 * 批量保存角色信息
	 *
	 * @param role
	 */
	public void save(List<Role> roles);

	/**
	 * 
	 * 根据角色名称查询
	 *
	 * @param roleId
	 * @return
	 */
	public Role findByName(Integer tenantId, String roleName);
}
