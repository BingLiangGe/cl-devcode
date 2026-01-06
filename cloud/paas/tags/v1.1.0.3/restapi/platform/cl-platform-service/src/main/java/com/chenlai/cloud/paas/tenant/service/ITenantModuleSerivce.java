/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.service;

import java.util.List;

import com.chenlai.cloud.paas.tenant.entity.TenantModule;

/**
 * 租户模块service接口
 *
 * @author swing.luo
 */
public interface ITenantModuleSerivce {

	/**
	 *
	 * 批量保存租户模块
	 *
	 * @param modules
	 */
	public void saveModules(List<TenantModule> modules);

	/**
	 *
	 * 查询租户已有的模块
	 *
	 * @param tenantId
	 * @return 租户已有的模块
	 */
	public List<TenantModule> findByTenantId(Integer tenantId);

	/**
	 *
	 * 根据租户id删除模块
	 *
	 * @param tenantId
	 */
	public void deleteByTenantId(Integer tenantId);

}
