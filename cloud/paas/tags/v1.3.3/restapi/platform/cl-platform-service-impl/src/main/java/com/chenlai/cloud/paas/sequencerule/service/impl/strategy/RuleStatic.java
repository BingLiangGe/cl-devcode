/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.sequencerule.service.impl.strategy;


/**
 *  常量类型处理类
 * 
 * @author jerry.chen	
 */
public class RuleStatic implements ISequenceRuleStrategy{

	@Override
	public String genarate(SequenceRuleContext context) {
		return context.getRule().getItemArg();
	}

}

