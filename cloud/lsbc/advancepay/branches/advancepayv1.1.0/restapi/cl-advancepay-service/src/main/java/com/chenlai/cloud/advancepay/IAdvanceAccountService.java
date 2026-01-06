/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.advancepay;

import java.util.List;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * TODO
 * 
 * @author chenlai0030
 * @param <IAdvanceAccountService>
 */
public interface IAdvanceAccountService {

	List<AdvanceAccount> findAdvanceAccount(AdvanceAccount advanceAccount);

	public List<AdvanceAccount> findAccountFeeType(AdvanceAccount advanceAccount);

	boolean save(Integer tanantId, List<? extends IDynamicEntity> main);

	boolean update(Integer tatentId, List<? extends IDynamicEntity> main);

	boolean shutAccountState(AdvanceAccount advanceAccount);

	/**
	 * 查找本财务中心下开通了预付款账户的网点
	 *
	 * @param branchCode
	 * @return
	 */
	public List<Branch> getAdvanceAccountBranch(String branchCode, Integer tenantId, String accountType);

	/**
	 * 
	 * 保存预付款设置项
	 *
	 * @param tenantId - 租户ID
	 * @param branchCode - 网点编号
	 * @param accountType - 账户类型
	 * @param feeTypies - 预付款设置项
	 */
	public void saveAccountFeeType(Integer tenantId, String branchCode, Integer accountType, List<AdvanceAccountFeeType> feeTypies);

	/**
	 * 删除预付款设置
	 *
	 * @param tenantId - 租户ID
	 * @param accountId - 账户ID
	 * @param feeCode - 费用类型
	 */
	public void delete(Integer tenantId, Integer accountId, String feeCode);

	/**
	 * 新增预付款设置
	 *
	 * @param feeType - 预付款设置实体类
	 */
	public void addFeeType(AdvanceAccountFeeType feeType);

	/**
	 * 查询预付款设置
	 *
	 * @param tenantId - 租户ID
	 * @param accountId - 账户ID
	 * @param feeCode - 费用类型
	 * 
	 * @return List<AdvanceAccountFeeType>
	 */
	public List<AdvanceAccountFeeType> findFeeType(Integer tenantId, Integer accountId, String feeCode);

	/**
	 * 根据网点查找设置的预付款费用
	 *
	 * @param tenantId - 租户ID
	 * @param branchCode - 网点编号
	 * @return List<AdvanceAccountFeeType>
	 */
	public List<AdvanceAccountFeeType> findFeeTypeByBranch(Integer tenantId, String branchCode);
}
