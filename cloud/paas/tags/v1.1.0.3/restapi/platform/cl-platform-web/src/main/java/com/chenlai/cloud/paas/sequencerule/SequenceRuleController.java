/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRuleItem;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleItemService;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;

/**
 * 单号规则定义Controller
 * 
 * @author jerry.chen
 */

@RestController
@RequestMapping("/sequencerule")
public class SequenceRuleController {

	@Autowired
	private ISequenceRuleItemService sequenceRuleItemService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<SequenceRuleItem> save(@RequestBody StaticExchangeEntity<SequenceRuleItem> entity, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("单号规则保存");
		}

		if (entity == null || entity.getMain() == null || entity.getMain().size() == 0 || entity.getExtraInfo() == null) {
			throw new CLException("t0002");
		}

		String boCode = (String) entity.getExtraInfo().get("boCode");
		String fieldCode = (String) entity.getExtraInfo().get("fieldCode");
		Integer tenantId = (Integer) entity.getExtraInfo().get("tenantId");

		sequenceRuleItemService.save(entity, tenantId, boCode, fieldCode);

		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		entity.setExtraInfo(success);
		return entity;
	}

	/**
	 * 查询所有单号规则
	 */
	@RequestMapping(value = "/findall", method = RequestMethod.POST)
	public StaticExchangeEntity<SequenceRuleItem> findAll(@RequestBody StaticExchangeEntity<SequenceRuleItem> condition, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("查询所有单号规则");
		}

		if (condition == null || condition.getSimpleCriteria() == null) {
			throw new CLException("t0002");
		}

		Integer tenant = (Integer) condition.getSimpleCriteria().get("tenant");

		StaticExchangeEntity<SequenceRuleItem> entity = new StaticExchangeEntity<SequenceRuleItem>();
		List<SequenceRuleItem> items = sequenceRuleItemService.findAll(tenant);
		entity.setMain(items);
		return entity;
	}

}
