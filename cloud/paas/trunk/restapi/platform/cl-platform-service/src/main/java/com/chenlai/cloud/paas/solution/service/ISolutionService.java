/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.solution.service;

import java.util.List;

import com.chenlai.cloud.paas.solution.entity.Solution;

/**
 * 解决方案的Service接口
 *
 * @author Terry.Zhong
 */
public interface ISolutionService {

	/**
	 * 查询所有的解决方案
	 *
	 * @return
	 */
	public List<Solution> find();

	/**
	 * 查询唯一的解决方案
	 *
	 * @param solutionCode 解决方案编码
	 * @return
	 */
	public List<Solution> find(List<String> solutionCodes);

	/**
	 * 查询唯一的解决方案
	 *
	 * @param solutionCode 解决方案编码
	 * @return
	 */
	public Solution find(String solutionCode);

	/**
	 * 根据租户ID返回所有的菜单ID集合
	 *
	 * @param tenantId 租户ID
	 * @return
	 */
	public List<Integer> findMenu(Integer tenantId);

	/**
	 * 根据租户ID返回产品编码集合
	 *
	 * @param tenantId 租户ID
	 * @return
	 */
	public List<String> findProduct(Integer tenantId);
}
