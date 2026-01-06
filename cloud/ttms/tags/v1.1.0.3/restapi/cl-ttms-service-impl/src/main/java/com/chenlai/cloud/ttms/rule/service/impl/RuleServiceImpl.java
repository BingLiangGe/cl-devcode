/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.rule.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ttms.rule.dao.IRuleDao;
import com.chenlai.cloud.ttms.rule.entity.Rule;
import com.chenlai.cloud.ttms.rule.service.IRuleService;

/**
 * 单号规则设置
 * 
 * @author swing.luo
 */
@Service("ruleService")
public class RuleServiceImpl implements IRuleService {

	@Autowired
	private IRuleDao ruleDao;

	@Override
	public List<Rule> findByTenantId(Integer tenantId) {
		return ruleDao.findByTenantId(tenantId);
	}

}
