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

	/**
	 * 流水号业务
	 */
	private ISequenceService sequenceService;

	/**
	 * 规则明细项
	 */
	private SequenceRuleItem rule;

	/**
	 * 流水号前缀
	 */
	private String prefixStr;

	/**
	 * 动态实体类
	 */
	private DynamicEntity entity;

	public String getPrefixStr() {
		return prefixStr;
	}

	public void setPrefixStr(String prefixStr) {
		this.prefixStr = prefixStr;
	}

	public SequenceRuleItem getRule() {
		return rule;
	}

	public void setRule(SequenceRuleItem rule) {
		this.rule = rule;
	}

	public DynamicEntity getEntity() {
		return entity;
	}

	public void setEntity(DynamicEntity entity) {
		this.entity = entity;
	}

	public ISequenceService getSequenceService() {
		return sequenceService;
	}

	public void setSequenceService(ISequenceService sequenceService) {
		this.sequenceService = sequenceService;
	}

}
