/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.billsset;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 单据设置
 *
 * @author wolf.lang
 */
@RestController
@RequestMapping("/billsset")
public class BillsSetController {

	@Autowired
	private IBillsSetService billsSetService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	/**
	 *
	 * @param entity
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity findBillsSetInfo(@RequestBody DynamicExchangeEntity entity) throws Exception {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		if (simpleCriteria != null) {
			tenantId = (Integer) simpleCriteria.get("tenantId");
		}

		List<IDynamicEntity> result = billsSetService.findBills(tenantId);
		entity.setMain(result);
		return entity;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public boolean saveBillsSetInfo(@RequestBody DynamicExchangeEntity entity) throws Exception {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> simpleCriteria = entity.getExtraInfo();
		if (simpleCriteria != null) {
			tenantId = (Integer) simpleCriteria.get("tenantId");
		}

		billsSetService.saveBillsSetInfo(tenantId, entity.getMain());
		return true;
	}

	@RequestMapping(value = "/queryfields", method = RequestMethod.POST)
	public Map<String, Object> findQueryfields(String tenantId) throws Exception {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer intTenantId = userSession.getTenantId();

		if (StringUtils.isNotEmpty(tenantId)) {
			intTenantId = Integer.valueOf(tenantId);
		}

		Map<String, Object> result = new HashMap<String, Object>();
		String[] boCodes = { "pub_pickupmethod", "pub_paymethod", "pub_settlementtype", "pub_shippingmethod", "pub_transporttype",
				"pub_weighingmethod", "pub_goodstype", "pub_packagetype" };
		for (String boCode : boCodes) {
			result.put(boCode, dynamicEntityService.find(intTenantId, boCode));
		}

		return result;
	}
}
