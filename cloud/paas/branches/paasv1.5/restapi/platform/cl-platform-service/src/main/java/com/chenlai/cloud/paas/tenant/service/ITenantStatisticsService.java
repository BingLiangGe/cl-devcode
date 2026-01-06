/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.tenant.entity.TenantStatistics;

/**
 * 业务统计service接口
 *
 * @author tenny.peng
 */
public interface ITenantStatisticsService {

	/**
	 * 查询各省份租户数量
	 * 
	 * @param param
	 * @return
	 */
	public List<TenantStatistics> queryProvinceTenant(Map<String, Object> param);
	/**
	 * 查询各产品租户数量
	 * 
	 * @param param
	 * @return
	 */
	public List<TenantStatistics> queryProductTenant(Map<String, Object> param);
	
}
