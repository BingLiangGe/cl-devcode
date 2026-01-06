/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.report.dao;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.report.entity.CustomerOtherFee;
import com.chenlai.cloud.dms.report.entity.Fee;

/**
 * 客户费用统计
 * 
 * @author infi.wang
 */
public interface ICustomerCostSumDao extends IDbmsMarker {

	/**
	 * 
	 * 按客户统计客户费用
	 *
	 * @param tenantId 租户id
	 * @param senderCustomerId 寄件客户id
	 * @param startTime 开始时间（查询条件）
	 * @param endTime 结束时间（查询条件）
	 * @param branchCodes 本网点以及子网点
	 * @author infi.wang 2015-09-07
	 * @return 客户费用
	 */
	public List<HashMap<String, Object>> findCustomerFeeSum(@Param("tenantId") Integer tenantId, @Param("senderCustomerId") Integer senderCustomerId,
			@Param("startTime") Date startTime, @Param("endTime") Date endTime, @Param("branchCodes") List<String> branchCodes);

	/**
	 * 
	 * 按客户统计客户其他费用
	 *
	 * @param tenantId 租户id
	 * @param senderCustomerId 寄件客户id
	 * @param startTime 开始时间（查询条件）
	 * @param endTime 结束时间（查询条件）
	 * @param branchCodes 本网点及其子网点
	 * @author infi.wang 2015-09-07
	 * @return 客户其他费用
	 */
	public List<CustomerOtherFee> findCustomerOtherFee(@Param("tenantId") Integer tenantId, @Param("senderCustomerId") Integer senderCustomerId,
			@Param("startTime") Date startTime, @Param("endTime") Date endTime, @Param("branchCodes") List<String> branchCodes);

	/**
	 * 
	 * 查询登录用户租户下的费用类型
	 *
	 * @param tenantId 租户id
	 * @author infi.wang 2015-09-07
	 * @return 费用类型
	 */
	public List<Fee> findFee(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 按时间统计客户费用
	 *
	 * @param tenantId 租户id
	 * @param senderCustomerId 寄件客户id
	 * @param startTime 开始时间（查询条件）
	 * @param endTime 结束时间（查询条件）
	 * @param branchCodes 本网点以及子网点
	 * @author infi.wang 2015-09-07
	 * @return 客户费用
	 */
	public List<HashMap<String, Object>> findCustomerFeeSumByDate(@Param("tenantId") Integer tenantId,
			@Param("senderCustomerId") Integer senderCustomerId, @Param("startTime") Date startTime, @Param("endTime") Date endTime,
			@Param("branchCodes") List<String> branchCodes);

	/**
	 * 
	 * 按时间统计客户其他费用
	 *
	 * @param tenantId 租户id
	 * @param senderCustomerId 寄件客户id
	 * @param startTime 开始时间（查询条件）
	 * @param endTime 结束时间（查询条件）
	 * @param branchCodes 本网点及其子网点
	 * @author infi.wang 2015-09-07
	 * @return 客户其他费用
	 */
	public List<CustomerOtherFee> findCustomerOtherFeeByDate(@Param("tenantId") Integer tenantId,
			@Param("senderCustomerId") Integer senderCustomerId, @Param("startTime") Date startTime, @Param("endTime") Date endTime,
			@Param("branchCodes") List<String> branchCodes);
}
