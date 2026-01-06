/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.service;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRule;

/**
 * 规则定义接口
 *
 * @author jerry.chen
 */
public interface ISequenceRuleService {

	/**
	 * 新增一条规则定义项
	 *
	 * @param sequenceRule
	 */
	public void insert(SequenceRule sequenceRule);

	/**
	 * 判断规则定义是否存在
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象
	 * @param fieldCode 字段名
	 *
	 * @return true： 主键重复 false 主键不重复
	 */
	public SequenceRule exists(Integer tenantId, String boCode, String fieldCode, String productCode);

	/**
	 *
	 * 根据规则生成单号
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象
	 * @param fieldCode 字段名
	 * @return String
	 */
	public String generateSeqRuleNumber(Integer tenantId, String boCode, String fieldCode, DynamicEntity entity);
}
