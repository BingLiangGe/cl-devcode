/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.delegation.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.permission.delegation.dao.IDelegationDao;
import com.chenlai.cloud.paas.permission.delegation.entity.Delegation;
import com.chenlai.cloud.paas.permission.delegation.service.IDelegationService;

/**
 * 权限指派service实现类
 * 
 * @author swing.luo
 */
@Service("delegationService")
public class DelegationServiceImpl implements IDelegationService {

	@Autowired
	private IDelegationDao delegationDao;

	@Override
	public void delegateUser(Delegation delegation) {
		delegationDao.delegateUser(delegation);
	}

	@Override
	public void stopDelegation(Integer delegationId) {
		delegationDao.stopDelegation(delegationId);
	}

	@Override
	public List<Delegation> findListByFromUserId(Integer fromUserId, Integer tenantId) {
		return delegationDao.findListByFromUserId(fromUserId, tenantId);
	}

}
