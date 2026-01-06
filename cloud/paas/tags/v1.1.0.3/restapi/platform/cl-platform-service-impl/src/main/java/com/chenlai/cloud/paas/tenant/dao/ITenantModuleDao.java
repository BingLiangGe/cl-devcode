/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.dao;

import java.util.List;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.tenant.entity.TenantModule;

/**
 * 租户模块dao接口
 *
 * @author swing.luo
 */
public interface ITenantModuleDao extends IPaasMarker {

	/**
	 *
	 * 保存租户模块
	 *
	 * @param modules
	 */
	public void insertModule(TenantModule module);

	/**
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
