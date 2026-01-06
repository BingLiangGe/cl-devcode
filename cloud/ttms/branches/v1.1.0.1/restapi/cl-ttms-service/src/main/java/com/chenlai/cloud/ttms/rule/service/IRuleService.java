/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.rule.service;

import java.util.List;

import com.chenlai.cloud.ttms.base.ITTMSBaseService;
import com.chenlai.cloud.ttms.rule.entity.Rule;

/**
 * 单号规则Service
 * 
 * @author swing.luo
 */
public interface IRuleService extends ITTMSBaseService {

	/**
	 * 
	 * 查询租户的单号规则
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Rule> findByTenantId(Integer tenantId);
}
