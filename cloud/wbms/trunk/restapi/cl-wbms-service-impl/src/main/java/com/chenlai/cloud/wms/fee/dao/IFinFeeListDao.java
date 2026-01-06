/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.fee.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.fee.entity.FinFeeList;

/**
 * 财务查询dao
 *
 * @author gavinzhou
 */
public interface IFinFeeListDao extends IWbmsMarker {
	/**
	 *
	 * 查询指定客户的财务数据
	 *
	 * @param tenantId 租户id
	 * @param customerId 客户id
	 * @return
	 */
	List<FinFeeList> findFinFeeByCustomerId(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") Integer customerId);

	/**
	 *
	 * 根据租户ID查询费用基础表用于动态生成列头
	 *
	 * @param tenantId 租户id
	 * @return
	 */
	List<FinFeeList> findFeeByTenantId(@Param("tenantId") Integer tenantId);

	/**
	 *
	 * 添加财务费用登记信息
	 *
	 * @param feeList
	 */
	void insert(FinFeeList feeList);

	/**
	 *
	 * 根据所属客户ID、所属仓库删除财务费用登记记录
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param customerId 所属客户ID
	 */
	void delete(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("customerId") Integer customerId);

	/**
	 *
	 * 判断货主是否存在
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param customerId 所属客户ID
	 * @return
	 */
	public Integer findFeeListByCustomerIdCount(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") Integer customerId);
}
