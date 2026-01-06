/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.dao;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.tenant.entity.TenantStatistics;

/**
 * 租户统计Dao接口
 *
 * @author tenny.peng
 */
public interface ITenantStatisticsDao extends IPaasMarker {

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
