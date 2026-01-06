/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.solution.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.solution.entity.Solution;

/**
 * 解决方案Dao接口
 *
 * @author Terry.Zhong
 */
public interface ISolutionDao extends IPaasMarker {
	/**
	 * 查询所有的解决方案
	 *
	 * @return
	 */
	public List<Solution> findSolution();

	/**
	 * 查询唯一的解决方案
	 *
	 * @param solutionCode 解决方案编码
	 * @return
	 */
	public Solution findSolutionByCode(@Param(value = "solutionCode") String solutionCode);

	/**
	 * 根据租户ID返回所有的菜单ID集合
	 *
	 * @param tenantId 租户ID
	 * @return
	 */
	public List<Integer> findMenu(@Param(value = "tenantId") Integer tenantId);
}
