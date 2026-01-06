/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.service.impl;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.sequencerule.dao.ISequenceRuleDao;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRule;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRuleItem;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleItemService;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceService;
import com.chenlai.cloud.paas.sequencerule.service.impl.strategy.SequenceRuleContext;
import com.chenlai.cloud.paas.sequencerule.service.impl.strategy.SequenceRuleFactory;

/**
 * 规则定义接口实现
 */
@Service("sequenceRuleService")
public class SequenceRuleServiceImpl implements ISequenceRuleService {

	@Autowired
	private ISequenceRuleDao sequenceRuleDao;

	@Autowired
	private ISequenceRuleItemService sequenceRuleItemService;

	@Autowired
	private ISequenceService sequenceService;

	@Override
	public String generateSeqRuleNumber(Integer tenantId, String boCode, String fieldCode, DynamicEntity entity) {

		if (tenantId == null || StringUtils.isBlank(boCode) || StringUtils.isBlank(fieldCode)) {
			throw new CLException("p4002");
		}

		String productCode = null;
		if (UserSessionContext.getSessionContext() != null && StringUtils.isNotBlank(UserSessionContext.getSessionContext().getProductCode())) {
			productCode = UserSessionContext.getSessionContext().getProductCode();
		} else {
			productCode = "DBMS";// 临时解决方案，后期要改
		}

		List<SequenceRuleItem> rules = sequenceRuleItemService.find(tenantId, boCode, fieldCode, productCode);

		if (rules == null || rules.size() == 0) {
			throw new CLException("p4001");// 未找到相关单号规则！
		}

		StringBuffer sequence = new StringBuffer();
		SequenceRuleContext context = null;
		String sequenceNumber = null;

		try {

			for (SequenceRuleItem rule : rules) {
				rule.setBoCode(boCode);
				rule.setTenantId(tenantId);
				rule.setFieldCode(fieldCode);

				context = new SequenceRuleContext();
				context.setEntity(entity);
				context.setRule(rule);
				context.setPrefixStr(sequence.toString());
				context.setSequenceService(sequenceService);

				// 策略模式+工厂模式
				String value = SequenceRuleFactory.getInstance(rule.getRuleItem()).genarate(context);
				if (StringUtils.isNotBlank(value)) {
					sequence.append(value);
				}
			}
			sequenceNumber = sequence.toString();
			if (entity != null) {
				entity.setValue("sequenceNumber", sequenceNumber);
			}
		} catch (CLException e) {
			throw new CLException(e.getCode());
		} catch (Exception e) {
			throw new CLException("p0003");// 产生单号发生错误！
		}
		return sequenceNumber;
	}

	@Override
	public void insert(SequenceRule sequenceRule) {
		sequenceRuleDao.addSequenceRule(sequenceRule);
	}

	@Override
	public SequenceRule exists(Integer tenantId, String boCode, String fieldCode, String productCode) {
		return sequenceRuleDao.find(tenantId, boCode, fieldCode, productCode);
	}
}
