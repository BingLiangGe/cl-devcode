/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.branchincome;

import java.util.Map;

/**
 * 网点营业收入统计的业务接口
 *
 * @author arvin.yang
 */
public interface IBranchIncomeStatisticsService {
	/**
	 *
	 * 根据已知网点，以及时间查询该网点以及子网点的营业收入报表
	 *
	 * @return
	 */
	public Map<String, Object> findBranchIncomesStatistics(Map<String, Object> params);

	/**
	 *
	 * 根据已知网点和时间，查询明细营业收入数据
	 *
	 * @return
	 */
	public Map<String, Object> findBranchIncomesStatisticsDetail(Map<String, Object> params);
}
