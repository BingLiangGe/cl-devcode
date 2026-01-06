/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.quote;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizlog.IBizLogService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.tms.quote.customergroup.IGroupManageService;

/**
 * 费用报价试算控制器
 *
 * @author Wolf.lang
 */
@RestController
@RequestMapping(value = "/groupmanage")
public class GroupManageController {

	@Autowired
	private IGroupManageService groupManageService;

	@Autowired
	private IBizLogService bizLogService;

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity save(@RequestBody DynamicExchangeEntity entity) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		entity.getMain();

		// 代理记录操作日志
		groupManageService.save(userSession.getTenantId(), userSession.getBranchCode(), entity.getMain());

		return entity;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Object customerName = null;
		if (simpleCriteria != null) {
			customerName = simpleCriteria.get("customerName");
		}
		List<DynamicEntity> result = groupManageService.findGroupInfo(userSession.getTenantId(), userSession.getBranchCode(), customerName);
		entity.setMain(result);
		return entity;
	}
}
