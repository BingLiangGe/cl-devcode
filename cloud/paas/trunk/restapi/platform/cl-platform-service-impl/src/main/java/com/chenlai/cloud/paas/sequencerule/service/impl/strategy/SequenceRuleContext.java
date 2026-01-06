/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.sequencerule.service.impl.strategy;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRuleItem;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceService;

/**
 * 策略模式上下文
 * 
 * @author jerry.chen
 */
public class SequenceRuleContext {

	private ISequenceService sequenceService;

	private SequenceRuleItem rule;

	private String prefixStr;

	private DynamicEntity entity;

	/**
	 * 获取流水号业务
	 *
	 * @return sequenceService 流水号业务
	 */
	public ISequenceService getSequenceService() {
		return sequenceService;
	}

	/**
	 * 设置流水号业务
	 *
	 * @param sequenceService 流水号业务
	 */
	public void setSequenceService(ISequenceService sequenceService) {
		this.sequenceService = sequenceService;
	}

	/**
	 * 获取规则明细项
	 *
	 * @return rule 规则明细项
	 */
	public SequenceRuleItem getRule() {
		return rule;
	}

	/**
	 * 设置规则明细项
	 *
	 * @param rule 规则明细项
	 */
	public void setRule(SequenceRuleItem rule) {
		this.rule = rule;
	}

	/**
	 * 获取流水号前缀
	 *
	 * @return prefixStr 流水号前缀
	 */
	public String getPrefixStr() {
		return prefixStr;
	}

	/**
	 * 设置流水号前缀
	 *
	 * @param prefixStr 流水号前缀
	 */
	public void setPrefixStr(String prefixStr) {
		this.prefixStr = prefixStr;
	}

	/**
	 * 获取动态实体类
	 *
	 * @return entity 动态实体类
	 */
	public DynamicEntity getEntity() {
		return entity;
	}

	/**
	 * 设置动态实体类
	 *
	 * @param entity 动态实体类
	 */
	public void setEntity(DynamicEntity entity) {
		this.entity = entity;
	}
}
