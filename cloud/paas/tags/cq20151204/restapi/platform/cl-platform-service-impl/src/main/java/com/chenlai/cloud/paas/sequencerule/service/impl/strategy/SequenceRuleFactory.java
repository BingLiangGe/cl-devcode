/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.sequencerule.service.impl.strategy;

import java.util.HashMap;
import java.util.Map;

/**
 * 实例工厂类
 * 
 * @author jerry.chen
 */
public class SequenceRuleFactory {

	private static final String STATIC_STR = "T"; // 常量

	private static final String PREFIX_STR = "P"; // 连接符

	private static final String FIELD_NAME = "F"; // 字段

	private static final String SEQUENCE_NO = "S"; // 流水号

	private static final String CHECK_CODE = "C"; // 校验码

	static Map<String, ISequenceRuleStrategy> strategyManager = new HashMap<String, ISequenceRuleStrategy>();

	static {
		strategyManager.put(STATIC_STR, new RuleStatic());
		strategyManager.put(PREFIX_STR, new RulePrefix());
		strategyManager.put(FIELD_NAME, new RuleField());
		strategyManager.put(SEQUENCE_NO, new RuleSequence());
		strategyManager.put(CHECK_CODE, new RuleCheckCode());
	}

	public static ISequenceRuleStrategy getInstance(String type) {
		return strategyManager.get(type);
	}
}
