/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.sequencerule.service.impl.strategy;


/**
 *  TODO
 * 
 * @auther jerry.chen	
 */
public class RulePrefix implements ISequenceRuleStrategy{

	@Override
	public String genarate(SequenceRuleContext context) {
		return context.getRule().getItemArg();
	}

}

