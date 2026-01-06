/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.tenant.dao.ITenantStatisticsDao;
import com.chenlai.cloud.paas.tenant.entity.TenantStatistics;
import com.chenlai.cloud.paas.tenant.service.ITenantStatisticsService;

/**
 * businessStatisticsService实现
 * 
 * @author tenny.peng
 */
@Service("tenantstatisticsService")
public class TenantStatisticsServiceImpl implements ITenantStatisticsService {
	@Autowired
	private ITenantStatisticsDao tenantStatisticsDao;

	@Override
	public List<TenantStatistics> queryProvinceTenant(Map<String, Object> param) {
		return tenantStatisticsDao.queryProvinceTenant(param);
	}

	@Override
	public List<TenantStatistics> queryProductTenant(Map<String, Object> param) {
		return tenantStatisticsDao.queryProductTenant(param);
	}

}
