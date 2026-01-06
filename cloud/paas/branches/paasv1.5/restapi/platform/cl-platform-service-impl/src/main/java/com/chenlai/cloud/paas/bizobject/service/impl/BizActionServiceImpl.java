/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.dao.IBizActionDao;
import com.chenlai.cloud.paas.bizobject.entity.BizAction;
import com.chenlai.cloud.paas.bizobject.service.IBizActionService;

/**
 * 业务动作实现类
 * 
 * @author swing.luo
 */
@Service("bizActionService")
public class BizActionServiceImpl implements IBizActionService {

	@Autowired
	private IBizActionDao bizActionDao;

	@Override
	public List<BizAction> findByOwner(Integer tenantId, Integer ownerType, String owner, String productCode) {
		return bizActionDao.findByOwner(tenantId, ownerType, owner, productCode);
	}

	@Override
	public List<BizAction> findUserMenuByUserId(Integer tenantId, Integer sysUserId, String productCode) {
		return bizActionDao.findUserMenuByUserId(tenantId, sysUserId, productCode);
	}

	@Override
	public List<BizAction> findByBoCode(String boCode, String productCode) {
		return bizActionDao.findByBoCode(boCode, productCode);
	}
}
