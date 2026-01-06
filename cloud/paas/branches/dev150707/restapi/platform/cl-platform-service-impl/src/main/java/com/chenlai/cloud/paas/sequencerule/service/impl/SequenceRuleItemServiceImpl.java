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

import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;
import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizFieldMetaService;
import com.chenlai.cloud.paas.bizobject.service.IBizObjectMetaService;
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

	@Autowired
	private IBizObjectMetaService bizObjectMetaService;

	@Autowired
	private IBizFieldMetaService bizFieldMetaService;

	static Map<String, String> splitMap = new HashMap<String, String>();

	static {
		splitMap.put("/", "L");// 分隔符
		splitMap.put("-", "M");// 分隔符
		splitMap.put("Q", "Q");// 总件数
		splitMap.put("N", "N");// 子单流水号
	};

	@Override
	public void save(Integer tenantId, StaticExchangeEntity<SequenceRuleItem> entity) {
		List<SequenceRuleItem> insertList = ChangedEntitySplitter.getInsertedEntity(entity.getMain());
		List<SequenceRuleItem> deleteList = ChangedEntitySplitter.getDeletedEntity(entity.getMain());

		// 删除操作
		if (deleteList != null && deleteList.size() > 0) {
			for (SequenceRuleItem detail : deleteList) {
				this.deleteRuleItem(tenantId, detail.getRuleItemId());
			}
		}

		// 新增操作
		if (insertList != null && !insertList.isEmpty()) {

			List<String> boCodes = new ArrayList<String>();
			Map<String, Integer> ruleIdMap = new HashMap<String, Integer>();

			// 先添加主表信息，得到ruleid存到Map里,避免重复的bocode和fieldcode发起数据库查询
			for (SequenceRuleItem detail : insertList) {
				String key = detail.getBoCode() + "," + detail.getFieldCode();
				if (boCodes.contains(key)) {
					continue;
				}

				boCodes.add(key);

				SequenceRule rule = sequenceRuleService.exists(tenantId, detail.getBoCode(), detail.getFieldCode(), detail.getProductCode());
				if (rule == null) {
					rule = new SequenceRule();
					rule.setBoCode(detail.getBoCode());
					rule.setFieldCode(detail.getFieldCode());
					rule.setTenantId(tenantId);
					rule.setProductCode(detail.getProductCode());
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
	public List<SequenceRuleItem> find(Integer tenantId, String boCode, String fieldCode, List<String> productCodes) {
		return sequenceRuleItemDao.find(tenantId, boCode, fieldCode, productCodes);
	}

	@Override
	public void insert(SequenceRuleItem detail) {
		sequenceRuleItemDao.addSequenceRuleItem(detail);
	}

	@Override
	public List<SequenceRuleItem> findAll(Integer tenantId, List<String> productCodes) {
		List<SequenceRuleItem> list = sequenceRuleItemDao.findAll(tenantId, productCodes);
		if (list != null && !list.isEmpty()) {
			// 业务对象编码及业务属性编码
			String boCode = null;
			String fieldCode = null;

			// 业务对象及业务属性
			BizObjectMeta bizObjectMeta = null;
			BizFieldMeta bizFieldMeta = null;

			// 业务对象缓存到map对象中
			Map<String, BizObjectMeta> objectMap = new HashMap<String, BizObjectMeta>();
			Map<String, BizFieldMeta> fieldMap = new HashMap<String, BizFieldMeta>();

			for (SequenceRuleItem item : list) {
				boCode = item.getBoCode();
				fieldCode = item.getFieldCode();

				// 业务对象逻辑
				bizObjectMeta = objectMap.get(boCode);
				if (bizObjectMeta == null) {
					bizObjectMeta = bizObjectMetaService.find(tenantId, boCode);
					objectMap.put(boCode, bizObjectMeta);
				}
				if (bizObjectMeta != null) {
					item.setBoName(bizObjectMeta.getBoName());
				}

				// 业务属性逻辑
				bizFieldMeta = fieldMap.get(boCode + "_" + fieldCode);
				if (bizFieldMeta == null) {
					bizFieldMeta = bizFieldMetaService.find(tenantId, boCode, fieldCode, 0);
					fieldMap.put(boCode + "_" + fieldCode, bizFieldMeta);
				}
				if (bizFieldMeta != null) {
					item.setFieldName(bizFieldMeta.getFieldName());
				}
			}
		}

		return list;
	}

	@Override
	public void deleteRuleItem(Integer tenantId, Integer ruleItemId) {
		sequenceRuleItemDao.deleteRuleItem(tenantId, ruleItemId);
	}

	@Override
	public String findCheckCodeExp(Integer tenantId, String boCode, String fieldCode, List<String> productCodes) {
		String checkCode = null;
		List<SequenceRuleItem> sequenceRuleItem = sequenceRuleItemDao.findCheckCodeExp(tenantId, boCode, fieldCode, productCodes);
		if (sequenceRuleItem != null && sequenceRuleItem.size() > 0) {
			checkCode = sequenceRuleItem.get(0).getItemArg();
		}
		return checkCode;
	}

	@Override
	public String findWaybillChildNoRule(Integer tenantId) {
		StringBuffer sb = new StringBuffer();
		try {
			// 产品编码
			List<String> productCodes = new ArrayList<String>();
			productCodes.add("TMS");
			List<SequenceRuleItem> rules = this.find(tenantId, "wb_waybill_childbill", "childbill", productCodes);
			if (rules != null && rules.size() > 0) {
				String fieldValue = "";
				for (SequenceRuleItem item : rules) {
					String argType = item.getRuleItem();
					String itemArg = item.getItemArg();

					if ("F".equals(argType)) {
						fieldValue = itemArg.substring(0, itemArg.indexOf(","));
					} else if ("T".equals(argType)) {
						fieldValue = splitMap.get(itemArg);
					}
					sb.append(fieldValue);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sb.toString();
	}
}
