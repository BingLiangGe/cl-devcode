/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.sequencerule.service.impl.strategy;


/**
 *  单号规则策略模式接口
 *  
 * @author jerry.chen	
 */
public interface ISequenceRuleStrategy {

	/**
	 * 
	 * 根据规则项算法产生单号
	 *
	 * @return java.lang.String
	 */
	public String genarate(SequenceRuleContext context);
}

