/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.dao;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRule;

/**
 * 规则定义DAO接口
 */
public interface ISequenceRuleDao extends IPaasMarker {

	/**
	 * 新增规则定义项
	 *
	 * @param sequenceRule
	 */
	public void addSequenceRule(SequenceRule sequenceRule);

	/**
	 *
	 * 查询规则定义
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象
	 * @param fieldCode 字段名
	 * @return SequenceRule
	 */
	public SequenceRule find(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode, @Param("fieldCode") String fieldCode,
			@Param("productCode") String productCode);
}
