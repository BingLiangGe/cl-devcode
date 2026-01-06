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
	 * 查找规则定义明细
	 *
	 * @param tenantId - 租户ID
	 * @param boCode - 业务对象
	 * @param fieldCode - 字段名
	 * @return List<SequenceRuleItem>
	 */
	public List<SequenceRuleItem> find(Integer tenantId, String boCode, String fieldCode, String productCode);

	/**
	 *
	 * 查询单号规则校验码
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象
	 * @param fieldCode 字段名
	 *
	 * @return List<SequenceRuleItem>
	 */
	public String findCheckCodeExp(Integer tenantId, String boCode, String fieldCode, String productCode);

	/**
	 * 新增一条规则定义明细项
	 *
	 * @param sequenceRule - 规则项明细列表
	 * @param tenantId - 租户ID
	 * @param boCode - 业务对象
	 * @param fieldCode - 字段编码
	 */
	public void save(StaticExchangeEntity<SequenceRuleItem> entity, Integer tenantId, String boCode, String fieldCode, String productCode);

	/**
	 * 查找该租户下所有单号规则
	 *
	 * @param tenantId - 租户ID
	 * @return List<SequenceRuleItem>
	 */
	public List<SequenceRuleItem> findAll(Integer tenantId, String productCode);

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
