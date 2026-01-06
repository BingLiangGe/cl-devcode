/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.quote;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.tms.quote.quoteprice.IQuotePriceService;

/**
 * 费用报价试算控制器
 * 
 * @author Wolf.lang
 */
@RestController
@RequestMapping(value = "/trycalculation")
public class TryCalculationController {

	@Autowired
	private IQuotePriceService quotePriceService;

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		SessionUser user = RedisCacheUtils.getUser(request);
		simpleCriteria.put("tenantId", user.getTenantId());
		List<Map<String, Object>> result = quotePriceService.findCalFormula(simpleCriteria);
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("formulas", result);
		entity.setExtraInfo(map);
		return entity;
	}

	@RequestMapping(value = "/queryformula", method = RequestMethod.POST)
	public List<Map<String, Object>> queryformula(HttpServletRequest request) {
		JSONObject json = JSONObject.parseObject(request.getParameter("params"));
		SessionUser user = RedisCacheUtils.getUser(request);
		json.put("tenantId", user.getTenantId());
		List<Map<String, Object>> result = quotePriceService.findCalFormulaByWayBill(json);
		return result;
	}

	@RequestMapping(value = "/queryservicefee", method = RequestMethod.POST)
	public List<String> queryServiceFee(HttpServletRequest request, @RequestBody String params) {
		SessionUser user = RedisCacheUtils.getUser(request);

		Map<String, Object> paramsMap = JSONObject.parseObject(params);
		return quotePriceService.findServiceFee(paramsMap, user.getTenantId(), user.getBranchCode());
	}
}
