/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.advancepay;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.branch.Branch;

/**
 * 预付款账户管理Dao
 * 
 * @author elvis
 */
public interface IAdvanceAccountDao extends IAdvancePayMarker {

	List<AdvanceAccount> findAdvanceAccount(AdvanceAccount advanceAccount);

	public void saveAdvanceAccount(Object entity);

	public void updateAdvanceAccount(Object entity);

	public void shutAccountState(AdvanceAccount advanceAccount);

	public void updateCurrentBalance(AdvanceRecord advanceRecord);

	/**
	 * 查找本财务中心下开通了预付款账户的网点
	 *
	 * @param innerCode
	 * @return
	 */
	public List<Branch> getAdvanceAccountBranch(@Param("branchCode") String branchCode, @Param("tenantId") Integer tenantId,
			@Param("accountType") String accountType);

	public List<AdvanceAccount> findAccountFeeType(AdvanceAccount advanceAccount);

}
