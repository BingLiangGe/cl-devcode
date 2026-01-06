/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.delegation.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.permission.delegation.entity.Delegation;

/**
 * 权限指派Dao接口
 *
 * @author swing.luo
 */
public interface IDelegationDao extends IPaasMarker {

	/**
	 *
	 * 指派用户权限
	 *
	 * @param delegation
	 */
	public void delegateUser(Delegation delegation);

	/**
	 *
	 * 停止指派用户权限
	 *
	 * @param delegationId
	 */
	public void stopDelegation(Integer delegationId);

	/**
	 *
	 * 查询用户所有的指派列表
	 *
	 * @return
	 */
	public List<Delegation> findListByFromUserId(@Param("fromUserId") Integer fromUserId, @Param("tenantId") Integer tenantId);

}
