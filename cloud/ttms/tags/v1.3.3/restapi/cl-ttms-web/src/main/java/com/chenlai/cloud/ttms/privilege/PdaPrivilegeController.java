/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.ttms.privilege.entity.PdaPrivilege;
import com.chenlai.cloud.ttms.privilege.service.IPdaPrivilegeService;

/**
 * Pda权限Controller
 *
 * @author swing.luo
 */
@RestController
@RequestMapping("/pdaprivilege")
public class PdaPrivilegeController {

	@Autowired
	private IPdaPrivilegeService pdaPrivilegeService;

	/**
	 *
	 * 获取权限列表
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/datalist", method = RequestMethod.POST)
	public StaticExchangeEntity<PdaPrivilege> dataList(@RequestBody StaticExchangeEntity<PdaPrivilege> condition) {
		// 获取数据列表
		List<PdaPrivilege> rows = pdaPrivilegeService.findList();
		// 返回数据
		condition.setMain(rows);
		return condition;
	}

	/**
	 *
	 * 批量保存权限信息
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<PdaPrivilege> save(@RequestBody StaticExchangeEntity<PdaPrivilege> entities) {
		StaticExchangeEntity<PdaPrivilege> resp = new StaticExchangeEntity<PdaPrivilege>();
		this.pdaPrivilegeService.save(entities.getMain());
		resp.setMain(entities.getMain());
		return resp;
	}

	/**
	 *
	 * 获取租户的权限
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/listbytenant", method = RequestMethod.POST)
	public StaticExchangeEntity<PdaPrivilege> listbytenant(@RequestBody StaticExchangeEntity<PdaPrivilege> condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// 获取数据列表
		List<PdaPrivilege> rows = pdaPrivilegeService.findByTenant(tenantId);
		// 返回数据
		condition.setMain(rows);
		return condition;
	}

}
