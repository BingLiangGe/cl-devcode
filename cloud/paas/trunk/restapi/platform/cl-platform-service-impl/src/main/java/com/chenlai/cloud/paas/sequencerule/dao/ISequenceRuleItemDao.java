/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRuleItem;

/**
 * 规则定义明细DAO接口
 */
public interface ISequenceRuleItemDao extends IPaasMarker {

	/**
	 * 新增规则定义项
	 *
	 * @param sequenceRuleItem
	 */
	public void addSequenceRuleItem(SequenceRuleItem sequenceRuleItem);

	/**
	 * 查询规则项明细
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 业务属性编码
	 * @param productCodes 产品编码列表
	 * @return List<SequenceRuleItem>
	 */
	public List<SequenceRuleItem> find(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode, @Param("fieldCode") String fieldCode,
			@Param("productCodes") List<String> productCodes);

	/**
	 * 查询单号规则校验码
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 业务属性编码
	 * @param productCodes 产品编码列表
	 * @return
	 */
	public List<SequenceRuleItem> findCheckCodeExp(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode,
			@Param("fieldCode") String fieldCode, @Param("productCodes") List<String> productCodes);

	/**
	 * 查找该租户下所有单号规则
	 *
	 * @param tenantId 租户ID
	 * @param productCodes 产品编码列表
	 * @return List<SequenceRuleItem>
	 */
	public List<SequenceRuleItem> findAll(@Param("tenantId") Integer tenantId, @Param("productCodes") List<String> productCodes);

	/**
	 * 删除某个单号规则项
	 *
	 * @param tenantId - 租户ID
	 * @param ruleItemId - 规则项主键
	 */
	public void deleteRuleItem(@Param("tenantId") Integer tenantId, @Param("ruleItemId") Integer ruleItemId);
}
