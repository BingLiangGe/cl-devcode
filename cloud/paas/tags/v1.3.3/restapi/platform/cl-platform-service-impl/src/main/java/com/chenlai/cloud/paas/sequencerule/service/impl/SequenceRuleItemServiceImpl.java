/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.sequencerule.dao.ISequenceRuleItemDao;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRule;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRuleItem;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleItemService;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceService;

/**
 * 规则定义明细接口实现
 * 
 * @author jerry.chen
 */
@Service("sequenceRuleItemService")
public class SequenceRuleItemServiceImpl implements ISequenceRuleItemService {

	@Autowired
	private ISequenceRuleItemDao sequenceRuleItemDao;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private ISequenceService sequenceService;

	@Override
	public void save(StaticExchangeEntity<SequenceRuleItem> entity, Integer tenantId, String boCode, String fieldCode) {

		List<SequenceRuleItem> insertList = ChangedEntitySplitter.getInsertedEntity(entity.getMain());
		List<SequenceRuleItem> deleteList = ChangedEntitySplitter.getDeletedEntity(entity.getMain());

		// 删除操作
		if (deleteList != null && deleteList.size() > 0) {
			for (SequenceRuleItem detail : deleteList) {
				this.deleteRuleItem(tenantId, detail.getRuleItemId());
			}
		}

		// 新增操作
		if (insertList != null && insertList.size() > 0 && StringUtils.isNotBlank(boCode) && StringUtils.isNotBlank(fieldCode)) {

			List<String> boCodes = new ArrayList<String>();

			Map<String, Integer> ruleIdMap = new HashMap<String, Integer>();

			// 先添加主表信息，得到ruleid存到Map里,避免重复的bocode和fieldcode发起数据库查询
			for (SequenceRuleItem detail : insertList) {
				String key = detail.getBoCode() + "," + detail.getFieldCode();
				if (boCodes.contains(key)) {
					continue;
				}

				boCodes.add(key);

				SequenceRule rule = sequenceRuleService.exists(tenantId, detail.getBoCode(), detail.getFieldCode());
				if (rule == null) {
					rule = new SequenceRule();
					rule.setBoCode(detail.getBoCode());
					rule.setFieldCode(detail.getFieldCode());
					rule.setTenantId(tenantId);
					sequenceRuleService.insert(rule);
				}
				ruleIdMap.put(key, rule.getRuleId());
			}

			for (SequenceRuleItem detail : insertList) {

				String key = detail.getBoCode() + "," + detail.getFieldCode();

				Integer ruleId = ruleIdMap.get(key);
				if (ruleId != null && ruleId > 0) {
					detail.setRuleId(ruleId);
				}

				detail.setTenantId(tenantId);

				// 针对字段类型进行拼装处理
				if ("F".equals(detail.getRuleItem())) {
					String arg = detail.getRuleFieldName() + "," + detail.getRuleFieldType();
					if (detail.getRuleFieldType() == 0) {
						// 如果字段类型为普通类型，且没有指定截取的长度
						if (StringUtils.isNotBlank(detail.getItemArg())) {
							arg += "," + detail.getItemArg();
						}
					} else if (detail.getRuleFieldType() == 1) {
						arg += "," + detail.getRuleDateFormat();
					}
					detail.setItemArg(arg);
				}
				insert(detail);
			}
		}
	}

	@Override
	public List<SequenceRuleItem> find(Integer tenantId, String boCode, String fieldCode) {
		return sequenceRuleItemDao.find(tenantId, boCode, fieldCode);
	}

	@Override
	public void insert(SequenceRuleItem detail) {
		sequenceRuleItemDao.addSequenceRuleItem(detail);
	}

	@Override
	public List<SequenceRuleItem> findAll(Integer tenantId) {
		return sequenceRuleItemDao.findAll(tenantId);
	}

	@Override
	public void deleteRuleItem(Integer tenantId, Integer ruleItemId) {
		sequenceRuleItemDao.deleteRuleItem(tenantId, ruleItemId);
	}

	@Override
	public String findCheckCodeExp(Integer tenantId, String boCode, String fieldCode) {
		String checkCode = null;
		List<SequenceRuleItem> sequenceRuleItem = sequenceRuleItemDao.findCheckCodeExp(tenantId, boCode, fieldCode);
		if (sequenceRuleItem != null && sequenceRuleItem.size() > 0) {
			checkCode = sequenceRuleItem.get(0).getItemArg();
		}
		return checkCode;
	}

}
