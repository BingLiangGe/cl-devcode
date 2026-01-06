/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.routepaystatistics;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 干线费用统计的持久层
 *
 * @author arvin.yang
 */
public interface IFinRoutePayableStatisticsDao extends ITbmsMarker {

	/**
	 *
	 * 根据已知财务网点，查询该财务网点以及子网点的配载费用统计数据
	 *
	 * @return
	 */
	public List<FinRoutePayableStatistics> findFinRoutePayableStatistics(Map<String, Object> params);
}
