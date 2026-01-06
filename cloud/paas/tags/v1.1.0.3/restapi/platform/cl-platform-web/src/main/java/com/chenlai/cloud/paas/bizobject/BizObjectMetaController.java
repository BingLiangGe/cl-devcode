/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizObjectMetaService;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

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
	public StaticExchangeEntity<BizObjectMeta> query(@RequestBody StaticExchangeEntity<BizObjectMeta> condition, HttpServletRequest request) {

		/**
		 * 如果查询条件有传tenantid，则以传入的为准，没有传则从session中获取 modify by jerry 2015/06/24
		 */
		Integer tenantId = null;
		if (condition.getSimpleCriteria() != null) {
			tenantId = (Integer) condition.getSimpleCriteria().get("tenantid");
		}

		if (tenantId == null) {
			SessionUser sessionUser = RedisCacheUtils.getUser(request);
			tenantId = sessionUser.getTenantId();
		}

		// 查询对象
		BizObjectMeta query = new BizObjectMeta();
		query.setTenantId(tenantId);
		List<BizObjectMeta> rows = bizObjectMetaService.find(query);

		StaticExchangeEntity<BizObjectMeta> datas = new StaticExchangeEntity<BizObjectMeta>();
		datas.setMain(rows);

		return datas;
	}
}
