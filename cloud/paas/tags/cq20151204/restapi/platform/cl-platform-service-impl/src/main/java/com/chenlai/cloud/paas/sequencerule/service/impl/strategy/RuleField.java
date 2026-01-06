/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.sequencerule.service.impl.strategy;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRuleItem;

/**
 * 字段类型处理类
 * 
 * @author jerry.chen
 */
public class RuleField implements ISequenceRuleStrategy {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	private static final String DATE_FIELD = "1";

	private static final String FIELD_VALUE_CONCAT = ",";

	private static final String FIELD_SUBSTRING_CONCAT = "-";

	@Override
	public String genarate(SequenceRuleContext context) {

		if (log.isInfoEnabled()) {
			log.info("字段规则生成");
		}

		try {
			SequenceRuleItem rule = context.getRule();
			DynamicEntity entity = context.getEntity();

			String ruleValue = rule.getItemArg();
			String ruleItemValues[] = ruleValue.split(FIELD_VALUE_CONCAT);
			String fieldName = ruleItemValues[0];
			boolean isDate = DATE_FIELD.equals(ruleItemValues[1]) ? true : false; // 0表示普通字段，1表示日期字段

			if (!isDate) {
				String fieldValue = entity.getValue(fieldName);
				if (ruleItemValues.length > 2) {
					String subtringArg = ruleItemValues[2];
					if (StringUtils.isNotBlank(subtringArg) && subtringArg.indexOf(FIELD_SUBSTRING_CONCAT) > -1) {
						int start = Integer.valueOf(subtringArg.split(FIELD_SUBSTRING_CONCAT)[0]);
						int end = Integer.valueOf(subtringArg.split(FIELD_SUBSTRING_CONCAT)[1]);
						fieldValue = fieldValue.substring(start, end);
					}
				}
				return fieldValue;
			} else {
				Date fieldValue = entity.getValue(fieldName);
				String dateFormat = ruleItemValues[2];
				SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
				return sdf.format(fieldValue);
			}
		} catch (Exception e) {
			throw new CLException("p0004");// 字段规则生成错误
		}

	}

}
