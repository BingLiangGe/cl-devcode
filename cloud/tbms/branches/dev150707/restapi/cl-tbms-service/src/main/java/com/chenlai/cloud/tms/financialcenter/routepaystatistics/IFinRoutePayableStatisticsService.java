/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.routepaystatistics;

import java.util.Map;

/**
 * 干线费统计业务接口
 *
 * @author arvin.yang
 */
public interface IFinRoutePayableStatisticsService {

	/**
	 *
	 * 查询干线费用统计数据
	 *
	 * @return
	 */
	public Map<String, Object> findFinRoutePayableStatistics(Map<String, Object> params);

	/**
	 *
	 * 查询干线费用统计明细数据
	 *
	 * @param params
	 * @return
	 */
	public Map<String, Object> findFinRoutePayableStatisticsDetail(Map<String, Object> params);
}
