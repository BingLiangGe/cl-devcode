/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.rule;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.entity.StaticExchangeEntity;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.util.CacheUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;
import com.chenlai.cloud.ems.util.message.MessageUtils;

/**
 * 单号规则控制类
 * 
 * @auther piano.pi
 */
@RestController
public class RuleController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IRuleService ruleService;

	@RequestMapping(value = "/rule/findAll")
	public StaticExchangeEntity<Rule> findAllRule(@RequestBody StaticExchangeEntity<Rule> condition, HttpServletRequest request) {
		StaticExchangeEntity<Rule> resp = new StaticExchangeEntity<Rule>();
		if (log.isInfoEnabled()) {
			log.info("查询参数验证" + condition.toString());
		}
		Rule rule = new Rule();
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();
			if (map.get("tenantId") != null) {
				rule.setTenantId(Integer.parseInt(map.get("tenantId").toString()));
			}
			if (map.get("ruleType") != null) {
				rule.setRuleType(Integer.parseInt(map.get("ruleType").toString()));
			}
		}
		List<Rule> list = ruleService.findAllRule(rule);
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("user", CacheUtils.getUser(request));
		resp.setExtraInfo(map);
		resp.setMain(list);
		return resp;
	}

	@RequestMapping(value = "/rule/saveRule")
	public StaticExchangeEntity<Rule> saveDevice(@RequestBody StaticExchangeEntity<Rule> condition) {
		StaticExchangeEntity<Rule> resp = new StaticExchangeEntity<Rule>();
		if (log.isInfoEnabled()) {
			log.info("传入参数(condition)验证" + condition.toString());
		}
		List<Rule> list = null;
		try {
			if (condition != null && condition.getMain() != null) {
				list = condition.getMain();
				ruleService.saveOrUpdate(list);
				if (log.isInfoEnabled()) {
					log.info("保存成功");
				}
			}
			resp.setMain(list);
		} catch (ChenLaiException e) {
			resp.setErrorCode(e.getCode());
			resp.setErrorMessage(e.getMessage());
		} catch (Exception e) {
			log.error("规则信息保存失败。", e);
			resp.setErrorCode(MessageConstant.CODE_20002);
			resp.setErrorMessage(MessageUtils.getMessage(MessageConstant.CODE_20002));
		}
		return resp;
	}

}
