/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizcache.dao.IChangeVersionDao;
import com.chenlai.cloud.paas.bizcache.entity.ChangeVersion;

/**
 * 版本变更的Service接口实现
 * 
 * @auther Terry.Zhong
 */
@Service("changeVersionService")
public class ChangeVersionServiceImpl implements IChangeVersionService {
	@Autowired
	private IChangeVersionDao changeVersionDao;

	@Override
	public List<ChangeVersion> find(Integer tenantId, List<String> productCodes, String location) {
		return changeVersionDao.findChangeVersion(tenantId, productCodes, location);
	}

	@Override
	public Integer findByBoCode(Integer tenantId, String boCode) {
		return changeVersionDao.findChangeVersionByBocode(tenantId, boCode);
	}
}