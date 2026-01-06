/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.routepaystatistics;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 干线费用统计明细的持久层
 *
 * @author arvin.yang
 */
public interface IFinRoutePayableStatisticsDetailDao extends ITbmsMarker {

	/**
	 *
	 * 根据已知财务网点，查询该财务网点以及子网点的干线费用合计
	 *
	 * @return
	 */
	public List<FinRoutePayableStatisticsDetail> findFinRoutePayableStatisticsDetail(Map<String, Object> params);
}
