/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.branchincome;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 网点营业收入统计的dao层
 *
 * @author arvin.yang
 */
public interface IBranchIncomeStatisticsDao extends ITbmsMarker {

	/**
	 *
	 * 根据条件查询运单通用类型费用的报表
	 *
	 * @return
	 */
	public List<BranchCommonFeeIncome> findBranchCommonFeeIncomes(Map<String, Object> params);

	/**
	 *
	 * 根据条件查询运单中用户自定义的费用的报表
	 *
	 * @return
	 */
	public List<BranchSpecialFeeIncome> findBranchSpecialFeeIncomes(Map<String, Object> params);

	/**
	 *
	 * 根据条件查询运单通用类型费用的报表 -------明细
	 *
	 * @return
	 */
	public List<BranchCommonFeeIncome> findDetailBranchCommonFeeIncomes(Map<String, Object> params);

	/**
	 *
	 * 根据条件查询运单中用户自定义的费用的报表-------明细
	 *
	 * @return
	 */
	public List<BranchSpecialFeeIncome> findDetailBranchSpecialFeeIncomes(Map<String, Object> params);

}
