/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.dms.quote;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.quote.service.IGroupManageService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 客户组维护控制器
 *
 * @author hardy.cui
 */
@RestController
@RequestMapping("/groupmanage")
public class GroupManageController {

	@Autowired
	private IGroupManageService groupManageService;

	private static Logger logger = LoggerFactory.getLogger(GroupManageController.class);

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity save(@RequestBody DynamicExchangeEntity entity) {
		if (logger.isInfoEnabled()) {
			logger.info("保存客户组信息");
		}
		Map<String, Object> resultMap = new HashMap<String, Object>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		//保存客户组信息
		try {
			groupManageService.save(tenantId, branchCode, entity.getMain());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("保存客户组信息出错:", e);
			entity.setErrorCode("保存失败");
			entity.setErrorMessage("客户组信息更新失败！");
			entity.setMain(null);
			return entity;
		}
		resultMap.put("info", "客户组信息更新成功！");
		entity.setExtraInfo(resultMap);
		return entity;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity) {
		if (logger.isInfoEnabled()) {
			logger.info("查询客户组信息");
		}
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Object customerName = null;
		if (simpleCriteria != null) {
			customerName = simpleCriteria.get("customerName");
		}
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		List<DynamicEntity> result = groupManageService.findGroupInfo(tenantId, branchCode, customerName);
		entity.setMain(result);
		return entity;
	}
}
