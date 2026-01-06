/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.entity.BizModule;
import com.chenlai.cloud.paas.bizobject.service.IBizModuleService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 业务模块对象的操作入口类
 *
 * @auther Terry.Zhong
 */
@RestController
@RequestMapping("/bizmodule")
public class BizModuleController {
	@Autowired
	private IBizModuleService bizModuleService;

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<BizModule> query() {
		// 从会话中获取租户ID
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<BizModule> rows = bizModuleService.find(tenantId);
		StaticExchangeEntity<BizModule> datas = new StaticExchangeEntity<BizModule>();
		datas.setMain(rows);

		return datas;
	}
}
