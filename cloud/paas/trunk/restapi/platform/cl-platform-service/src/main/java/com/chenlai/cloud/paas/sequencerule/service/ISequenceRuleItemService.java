/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.service;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRuleItem;

/**
 * 规则定义明细接口
 *
 * @author jerry.chen
 */
public interface ISequenceRuleItemService {

	/**
	 * 插入单号规则明细
	 *
	 * @param detail - 规则明细对象
	 */
	public void insert(SequenceRuleItem detail);

	/**
	 * 查询规则项明细
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 业务属性编码
	 * @param productCodes 产品编码列表
	 * @return List<SequenceRuleItem>
	 */
	public List<SequenceRuleItem> find(Integer tenantId, String boCode, String fieldCode, List<String> productCodes);

	/**
	 * 查询单号规则校验码
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 业务属性编码
	 * @param productCodes 产品编码列表
	 * @return
	 */
	public String findCheckCodeExp(Integer tenantId, String boCode, String fieldCode, List<String> productCodes);

	/**
	 * 新增规则定义明细项
	 *
	 * @param tenantId - 租户ID
	 * @param entity - 规则项明细列表
	 */
	public void save(Integer tenantId, StaticExchangeEntity<SequenceRuleItem> entity);

	/**
	 * 查找该租户下所有单号规则
	 *
	 * @param tenantId 租户ID
	 * @param productCodes 产品编码列表
	 * @return
	 */
	public List<SequenceRuleItem> findAll(Integer tenantId, List<String> productCodes);

	/**
	 * 删除某个单号规则项
	 *
	 * @param tenantId - 租户ID
	 * @param ruleItemId - 规则项主键
	 */
	public void deleteRuleItem(Integer tenantId, Integer ruleItemId);

	/**
	 * 查找子单号规则
	 *
	 * @param tenantId- 租户ID
	 */
	public String findWaybillChildNoRule(Integer tenantId);
}
