/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizObjectMetaService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 业务对象的操作入口类
 *
 * @auther Terry.Zhong
 */
@RestController
@RequestMapping("/bizobjectmeta")
public class BizObjectMetaController {
	@Autowired
	private IBizObjectMetaService bizObjectMetaService;

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<BizObjectMeta> save(@RequestBody StaticExchangeEntity<BizObjectMeta> condition) {
		List<BizObjectMeta> list = condition.getMain();
		boolean result = bizObjectMetaService.save(list);
		if (result) {
			condition.setErrorMessage(MessageHelper.getMessage("p1002"));
		} else {
			condition.setErrorCode("p1003");
			condition.setErrorMessage(MessageHelper.getMessage("p1003"));
		}
		return condition;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<BizObjectMeta> query(@RequestBody StaticExchangeEntity<BizObjectMeta> condition) {
		// 租户ID
		Integer tenantId = null;
		String productCode = null;
		String boCode = null;

		if (condition.getSimpleCriteria() != null) {
			tenantId = (Integer) condition.getSimpleCriteria().get("tenantId");
			productCode = (String) condition.getSimpleCriteria().get("productCode");
			boCode = (String) condition.getSimpleCriteria().get("boCode");
		}

		// 查询对象
		BizObjectMeta query = new BizObjectMeta();
		query.setBoCode(boCode);

		// 获取用户会话信息
		UserSession userSession = UserSessionContext.getSessionContext();

		// 设置租户ID参数
		if (tenantId == null) {
			tenantId = userSession.getTenantId();
		}
		query.setTenantId(tenantId);

		// 设置产品代码参数
		query.setProductCode(productCode);
		if (productCode == null) {
			query.setProductCodes(userSession.getProductCodes());
		}

		List<BizObjectMeta> rows = bizObjectMetaService.find(query);
		StaticExchangeEntity<BizObjectMeta> datas = new StaticExchangeEntity<BizObjectMeta>();
		datas.setMain(rows);

		return datas;
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public StaticExchangeEntity<BizObjectMeta> queryList(@RequestBody StaticExchangeEntity<BizObjectMeta> condition) {
		// 租户ID
		Integer tenantId = null;
		if (condition.getSimpleCriteria() != null) {
			tenantId = (Integer) condition.getSimpleCriteria().get("tenantId");
		}

		// 获取用户会话信息
		UserSession userSession = UserSessionContext.getSessionContext();
		if (tenantId == null) {
			tenantId = userSession.getTenantId();
		}

		// 查询对象
		BizObjectMeta query = new BizObjectMeta();
		query.setTenantId(tenantId);
		query.setProductCodes(userSession.getProductCodes());

		List<BizObjectMeta> rows = bizObjectMetaService.find(query);
		StaticExchangeEntity<BizObjectMeta> datas = new StaticExchangeEntity<BizObjectMeta>();
		datas.setMain(rows);

		return datas;
	}
}
