/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.sequencerule.service.impl.strategy;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.sequencerule.entity.Sequence;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRuleItem;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceService;

/**
 * 流水号处理类
 * 
 * @author jerry.chen
 */
public class RuleSequence implements ISequenceRuleStrategy {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Override
	public String genarate(SequenceRuleContext context) {

		if (log.isInfoEnabled()) {
			log.info("流水号规则生成");
		}

		StringBuffer makeUp = new StringBuffer();

		try {
			SequenceRuleItem rule = context.getRule();
			String ruleValue = rule.getItemArg();

			// 流水号前缀
			String prefixStr = context.getPrefixStr();
			// 流水号业务类
			ISequenceService seqService = context.getSequenceService();

			String productCode = null;
			if (UserSessionContext.getSessionContext() != null && StringUtils.isNotBlank(UserSessionContext.getSessionContext().getProductCode())) {
				productCode = UserSessionContext.getSessionContext().getProductCode();
			} else {
				productCode = "DBMS";// 临时解决方案，后期要改
			}
			// 依据流水号前缀查找
			Sequence sequence = new Sequence();
			sequence.setTenantId(rule.getTenantId());
			sequence.setBoCode(rule.getBoCode());
			sequence.setFieldCode(rule.getFieldCode());
			sequence.setPrefixStr(prefixStr);
			sequence.setProductCode(productCode);

			Sequence seq = seqService.find(sequence);

			int maxNum = 0;
			if (seq == null) {
				maxNum = 1;
				sequence.setMaxSequence(maxNum);
				seqService.save(sequence);
			} else {
				maxNum = seqService.getMaxSequence(rule.getTenantId(), rule.getBoCode(), rule.getFieldCode(), prefixStr, productCode);
			}

			// 根据单号规则设置的流水号长度生成流水号，不满位数的后面补0
			int length = Integer.valueOf(ruleValue);
			int remain = length - String.valueOf(maxNum).length();

			if (remain < 0) {
				throw new CLException("p4000");
			}

			for (int j = 0; j < remain; j++) {
				makeUp.append("0");
			}

			makeUp.append(maxNum);
		} catch (CLException e) {
			throw new CLException(e.getCode());
		} catch (Exception e) {
			throw new CLException("t0007");
		}

		return makeUp.toString();
	}

}
