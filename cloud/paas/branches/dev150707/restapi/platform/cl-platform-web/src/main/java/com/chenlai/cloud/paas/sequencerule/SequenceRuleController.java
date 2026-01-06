/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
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
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.sequencerule.entity.SequenceRuleItem;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleItemService;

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

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 单号规则 保存功能
	 *
	 * @param entity - SequenceRuleItem静态实体类
	 * @param request - HttpServletRequest请求对象
	 * @return SequenceRuleItem静态实体类
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<SequenceRuleItem> save(@RequestBody StaticExchangeEntity<SequenceRuleItem> entity) {

		if (log.isInfoEnabled()) {
			log.info("单号规则保存");
		}

		if (entity == null || entity.getMain() == null || entity.getExtraInfo() == null) {
			throw new CLException("p5002");
		}

		Map<String, Object> extraInfo = entity.getExtraInfo();
		String boCode = (String) extraInfo.get("boCode");
		String fieldCode = (String) extraInfo.get("fieldCode");
		Integer tenantId = (Integer) extraInfo.get("tenantId");
		String productCode = (String) extraInfo.get("productCode");

		// 产品编码列表
		List<String> productCodes = new ArrayList<String>();
		productCodes.add(productCode);

		// sequenceRuleItemService.save(entity, tenantId, boCode, fieldCode, productCodes);
		sequenceRuleItemService.save(tenantId, entity);

		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("p5000"), MessageHelper.getMessage("p5001"));
		entity.setExtraInfo(success);
		return entity;
	}

	/**
	 * 查询所有单号规则
	 *
	 * @param condition - SequenceRuleItem静态实体查询条件
	 * @param request - HttpServletRequest请求对象
	 *
	 * @return SequenceRuleItem静态实体
	 */
	@RequestMapping(value = "/findall", method = RequestMethod.POST)
	public StaticExchangeEntity<SequenceRuleItem> findAll(@RequestBody StaticExchangeEntity<SequenceRuleItem> condition) {

		if (log.isInfoEnabled()) {
			log.info("查询所有单号规则");
		}

		if (condition == null || condition.getSimpleCriteria() == null) {
			throw new CLException("p5002");
		}

		Integer tenant = (Integer) condition.getSimpleCriteria().get("tenant");
		String productCode = (String) condition.getSimpleCriteria().get("productCode");

		// 产品编码列表
		List<String> productCodes = new ArrayList<String>();
		productCodes.add(productCode);

		StaticExchangeEntity<SequenceRuleItem> entity = new StaticExchangeEntity<SequenceRuleItem>();
		List<SequenceRuleItem> items = sequenceRuleItemService.findAll(tenant, productCodes);
		entity.setMain(items);
		return entity;
	}

	/**
	 * 查询单号规则校验码
	 *
	 * @param tenantId - 租户ID
	 * @param boCode - 业务对象
	 * @param fieldCode - 字段属性
	 * @param request - HttpServletRequest请求对象
	 *
	 * @return SequenceRuleItem静态实体
	 */
	@RequestMapping(value = "/findcheckcode", method = RequestMethod.POST)
	public StaticExchangeEntity<SequenceRuleItem> findCheckCodeExp(Integer tenantId, String boCode, String fieldCode) {

		if (log.isInfoEnabled()) {
			log.info("查询单号规则校验码");
		}

		if (tenantId == null || StringUtils.isBlank(boCode) || StringUtils.isBlank(fieldCode)) {
			throw new CLException("p5002");
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		StaticExchangeEntity<SequenceRuleItem> entity = new StaticExchangeEntity<SequenceRuleItem>();
		String checkCode = sequenceRuleItemService.findCheckCodeExp(tenantId, boCode, fieldCode, userSession.getProductCodes());
		Map<String, Object> extraInfo = new HashMap<String, Object>();
		extraInfo.put("checkCode", checkCode == null ? "" : checkCode);
		entity.setExtraInfo(extraInfo);
		return entity;
	}
}
