/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.dao.IBizModuleDao;
import com.chenlai.cloud.paas.bizobject.entity.BizModule;
import com.chenlai.cloud.paas.bizobject.service.IBizModuleService;

/**
 * 模块Service接口实现
 * 
 * @auther Terry.Zhong
 */
@Service("bizModuleService")
public class BizModuleServiceImpl implements IBizModuleService {

	@Autowired
	private IBizModuleDao bizModuleDao;

	@Override
	public List<BizModule> find(List<String> productCodes) {
		return bizModuleDao.findBizModule(productCodes);
	}
}
