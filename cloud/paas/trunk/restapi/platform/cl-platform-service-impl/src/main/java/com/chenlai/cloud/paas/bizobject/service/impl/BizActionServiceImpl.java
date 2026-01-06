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
	public List<BizAction> findByOwner(Integer tenantId, Integer ownerType, String owner, List<String> productCodes) {
		return bizActionDao.findByOwner(tenantId, ownerType, owner, productCodes);
	}

	@Override
	public List<BizAction> findUserMenuByUserId(Integer tenantId, Integer sysUserId, List<String> productCodes) {
		return bizActionDao.findUserMenuByUserId(tenantId, sysUserId, productCodes);
	}

	@Override
	public List<BizAction> findByBoCode(String boCode, List<String> productCodes) {
		return bizActionDao.findByBoCode(boCode, productCodes);
	}
}
