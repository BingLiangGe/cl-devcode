/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.solution.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.solution.entity.SolutionProduct;

/**
 * 解决方案与产品编码关系的Dao接口
 *
 * @author Terry.Zhong
 */
public interface ISolutionProductDao extends IPaasMarker {

	/**
	 * 返回解决方案及产品编码下的所有菜单项
	 *
	 * @param solutionCodes 解决方案编码集合
	 * @param productCodes 产品编码集合
	 * @return
	 */
	public List<SolutionProduct> findSolutionProduct(@Param(value = "solutionCodes") List<String> solutionCodes,
			@Param(value = "productCodes") List<String> productCodes);
}
