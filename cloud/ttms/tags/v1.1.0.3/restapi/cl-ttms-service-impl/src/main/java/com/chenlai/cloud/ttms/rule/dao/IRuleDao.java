/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.rule.dao;

import java.util.List;

import com.chenlai.cloud.ttms.ITtmsMarker;
import com.chenlai.cloud.ttms.rule.entity.Rule;

/**
 * 单号规则Dao
 *
 * @author swing.luo
 */
public interface IRuleDao extends ITtmsMarker {

	/**
	 *
	 * 查询租户的单号规则
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Rule> findByTenantId(Integer tenantId);
}
