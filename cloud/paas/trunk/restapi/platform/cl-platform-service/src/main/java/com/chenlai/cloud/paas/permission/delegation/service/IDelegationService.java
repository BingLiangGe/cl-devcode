/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.delegation.service;

import java.util.List;

import com.chenlai.cloud.paas.permission.delegation.entity.Delegation;

/**
 * 权限指派的Service接口
 *
 * @author swing.luo
 */
public interface IDelegationService {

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
	public List<Delegation> findListByFromUserId(Integer fromUserId, Integer tenantId);

}
