/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.service;

import java.util.List;

import com.chenlai.cloud.ttms.base.ITTMSBaseService;

/**
 * 租户权限Service接口
 * 
 * @author swing.luo
 */
public interface IPdaTenantPrivilegeService extends ITTMSBaseService {

	/**
	 * 
	 * 保存租户的权限
	 *
	 * @param tenantId
	 * @param privileges
	 */
	public void save(Integer tenantId, List<Integer> privilegeIds);

	/**
	 * 
	 * 根据租户查询已有的权限id
	 *
	 * @param tenantId
	 * @return 权限ID
	 */
	public List<Integer> findByTenant(Integer tenantId);

	/**
	 * 
	 * 根据权限id删除关联关系
	 *
	 * @param privilegeId
	 */
	public void deleteByPrivilegeId(Integer privilegeId);

}
