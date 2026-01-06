/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.tenant.dao.ITenantModuleDao;
import com.chenlai.cloud.paas.tenant.entity.TenantModule;
import com.chenlai.cloud.paas.tenant.service.ITenantModuleSerivce;

/**
 * 租户模块service实现类
 * 
 * @author swing.luo
 */
@Service("tenantModuleSerivce")
public class TenantModuleServiceImpl implements ITenantModuleSerivce {

	@Autowired
	private ITenantModuleDao tenantModuleDao;

	@Override
	public void saveModules(List<TenantModule> modules) {
		// 数据为空则直接返回
		if (modules == null || modules.isEmpty()) {
			return;
		}
		for (TenantModule module : modules) {
			tenantModuleDao.insertModule(module);
		}
	}

	@Override
	public List<TenantModule> findByTenantId(Integer tenantId) {
		return tenantModuleDao.findByTenantId(tenantId);
	}

	@Override
	public void deleteByTenantId(Integer tenantId) {
		tenantModuleDao.deleteByTenantId(tenantId);
	}

}
