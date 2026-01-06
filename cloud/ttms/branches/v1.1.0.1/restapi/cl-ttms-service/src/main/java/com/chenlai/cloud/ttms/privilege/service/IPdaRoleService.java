/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.service;

import java.util.List;

import com.chenlai.cloud.ttms.base.ITTMSBaseService;
import com.chenlai.cloud.ttms.privilege.entity.PdaRole;

/**
 * 租户角色授权Service
 * 
 * @author swing.luo
 */
public interface IPdaRoleService extends ITTMSBaseService {

	/**
	 * 
	 * 查询租户角色列表
	 *
	 * @param tenantId 租户id
	 * @param isAppendPrivilege 是否需要设置 附加权限id
	 * @return
	 */
	public List<PdaRole> findByTenant(Integer tenantId, boolean isAppendPrivilege);

	/**
	 * 
	 * 批量保存角色信息
	 *
	 * @param role
	 */
	public void save(List<PdaRole> roles);

	/**
	 * 
	 * 根据角色名称查询
	 *
	 * @param roleId
	 * @return
	 */
	public PdaRole findByName(Integer tenantId, String roleName);
}
