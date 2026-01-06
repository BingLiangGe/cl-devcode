/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.solution.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.solution.entity.TenantSolution;

/**
 * 解决方案与租户关系的Dao接口
 *
 * @author Terry.Zhong
 */
public interface ITenantSolutionDao extends IPaasMarker {
	/**
	 * 根据租户ID返回所有的解决方案
	 *
	 * @param tenantId 租户ID
	 * @return
	 */
	public List<TenantSolution> findTenantSolution(@Param(value = "tenantId") Integer tenantId);
}
