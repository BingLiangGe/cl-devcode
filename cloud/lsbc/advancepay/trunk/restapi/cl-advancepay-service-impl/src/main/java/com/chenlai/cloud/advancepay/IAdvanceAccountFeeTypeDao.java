/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.advancepay;

import java.util.List;

import org.apache.ibatis.annotations.Param;

/**
 * 预付款账户费用类型
 * 
 * @author jerry.chen
 */
public interface IAdvanceAccountFeeTypeDao extends IAdvancePayMarker {

	/**
	 * 新增预付款设置
	 *
	 * @param feeType - 预付款设置实体类
	 */
	public void addFeeType(AdvanceAccountFeeType feeType);

	/**
	 * 更新预付款费用设置
	 *
	 * @param feeType- 预付款设置实体类
	 */
	public void updateFeeType(AdvanceAccountFeeType feeType);

	/**
	 * 删除预付款设置
	 *
	 * @param tenantId - 租户ID
	 * @param accountId - 账户ID
	 * @param feeCode - 费用类型
	 */
	public void delete(@Param("tenantId") Integer tenantId, @Param("accountId") Integer accountId, @Param("feeCode") String feeCode);

	/**
	 * 查询预付款设置
	 *
	 * @param tenantId - 租户ID
	 * @param accountId - 账户ID
	 * @param feeCode - 费用类型
	 * 
	 * @return List<AdvanceAccountFeeType>
	 */
	public List<AdvanceAccountFeeType> findFeeType(@Param("tenantId") Integer tenantId, @Param("accountId") Integer accountId,
			@Param("feeCode") String feeCode);

	/**
	 * 根据网点查找设置的预付款费用
	 *
	 * @param tenantId - 租户ID
	 * @param branchCode - 网点编号
	 * @return List<AdvanceAccountFeeType>
	 */
	public List<AdvanceAccountFeeType> findFeeTypeByBranch(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

}
