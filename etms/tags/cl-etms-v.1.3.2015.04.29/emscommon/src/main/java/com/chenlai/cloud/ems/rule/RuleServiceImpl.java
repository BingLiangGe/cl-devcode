/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.rule;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.tenant.ITenantDao;
import com.chenlai.cloud.ems.tenant.Tenant;

/**
 * 单号规则业务类，保存和查询单号规则，同时更新租户表的单号规则版本
 * 
 * @auther piano.pi
 */
@Service
public class RuleServiceImpl implements IRuleService {

	@Autowired
	private IRuleDao ruleDao;

	@Autowired
	private ITenantDao iTenantDao;

	public List<Rule> findAllRule(Rule rule) {
		return ruleDao.findRuleListByQueryForm(rule.getRuleId(), rule.getTenantId(), rule.getRuleType());
	}

	public List<Rule> findListRule(Rule rule) {
		rule.setRuleType(null);
		return ruleDao.findRuleListByQueryForms(rule);
	}

	public void saveOrUpdate(List<Rule> list) {

		for (Rule rule : list) {
			List<Rule> rules = ruleDao.findRuleListByQueryForms(rule);
			if (rules != null && rules.size() > 0) {
				if (rule.getRuleType().intValue() != rules.get(0).getRuleType()) {
					throw new ChenLaiException("12000");
				} else {
					throw new ChenLaiException("12001");
				}
			} else {
				if (rule.getRuleId() != null) {
					ruleDao.updateRule(rule);
				} else {
					ruleDao.insertRule(rule);
				}
			}
			Tenant tenant = iTenantDao.getById(rule.getTenantId());
			tenant.setRuleVersion(tenant.getRuleVersion() + 1);
			iTenantDao.updateTenant(tenant);
		}
	}

}
