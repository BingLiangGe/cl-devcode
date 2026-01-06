/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.rule;

import java.util.List;

/**
 *  单号规则Service接口
 * 
 * @auther piano.pi	
 */
public interface IRuleService {

	/**
	 * 
	 * 单号规则查询方法.
	 *
	 * @param rule
	 * @return
	 */
	List<Rule> findAllRule(Rule rule);

	/**
	 * 
	 * 单号规则更新方法.
	 *
	 * @param list
	 */
	void saveOrUpdate(List<Rule> list);

	/**
	 * 
	 * 单号规则查询方法.
	 *
	 * @param rule
	 * @return
	 */
	List<Rule> findListRule(Rule rule);

}

