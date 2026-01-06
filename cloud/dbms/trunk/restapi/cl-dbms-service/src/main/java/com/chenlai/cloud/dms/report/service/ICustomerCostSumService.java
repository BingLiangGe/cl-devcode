/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.report.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

import com.chenlai.cloud.dms.report.entity.Fee;

/**
 * 客户费用统计服务层
 * 
 * @author infi.wang
 */
public interface ICustomerCostSumService {

	/**
	 * 
	 * 查询客户费用
	 *
	 * @param tenantId 租户id
	 * @param senderCustomerId 寄件客户id
	 * @param startTime 开始时间（查询条件）
	 * @param endTime 结束时间（查询条件）
	 * @param branchCodes 本网点及其子网点
	 * @author infi.wang 2015-09-07
	 * @return 客户费用
	 */
	public List<HashMap<String, Object>> findCustomerFeeSum(Integer tenantId, Integer senderCustomerId, Date startTime, Date endTime,
			List<String> branchCodes);

	/**
	 * 
	 * 查询登录用户租户下的费用类型
	 *
	 * @param tenantId 租户id
	 * @author infi.wang 2015-09-07
	 * @return 费用类型
	 */
	public List<Fee> findFee(Integer tenantId);

	/**
	 * 
	 * 按时间统计客户费用
	 *
	 * @param tenantId 租户id
	 * @param senderCustomerId 寄件客户id
	 * @param startTime 开始时间（查询条件）
	 * @param endTime 结束时间（查询条件）
	 * @param branchCodes 本网点及其子网点
	 * @author infi.wang 2015-09-07
	 * @return 客户费用
	 */
	public List<HashMap<String, Object>> findCustomerFeeSumByDate(Integer tenantId, Integer senderCustomerId, Date startTime, Date endTime,
			List<String> branchCodes);

}
