/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.quote;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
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

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity save(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		groupManageService.save(sessionUser.getTenantId(), sessionUser.getBranchCode(), entity.getMain());

		return entity;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Object customerName = null;
		if (simpleCriteria != null) {
			customerName = simpleCriteria.get("customerName");
		}
		List<DynamicEntity> result = groupManageService.findGroupInfo(sessionUser.getTenantId(), sessionUser.getBranchCode(), customerName);
		entity.setMain(result);
		return entity;
	}
}
