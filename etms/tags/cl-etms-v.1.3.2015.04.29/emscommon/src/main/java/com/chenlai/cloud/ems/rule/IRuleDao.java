/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.rule;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 *  单号规则DAO接口
 * 
 * @auther piano.pi	
 */
public interface IRuleDao extends IMybatisDao {
	
	/**
	 * 
	 * 根据规则单号,租户ID,单号类型查询.
	 *
	 * @param ruleId
	 * @param tenantId
	 * @param ruleType
	 * @return
	 */
	public List<Rule> findRuleListByQueryForm(@Param("ruleId")Integer ruleId,@Param("tenantId")Integer tenantId,@Param("ruleType")Integer ruleType);
	
	
	/**
	 * 
	 * 根据条件查询.
	 *
	 * @param rule
	 * @return
	 */
	public List<Rule> findRuleListByQueryForms(Rule rule);
	
	/**
	 * 
	 * 修改单号规则.
	 *
	 * @param rule
	 */
	public void updateRule(Rule rule);
	
	/**
	 * 
	 * 添加单号规则.
	 *
	 * @param rule
	 * @return
	 */
	public Integer insertRule(Rule rule);

}

