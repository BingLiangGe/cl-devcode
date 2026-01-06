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
import com.chenlai.cloud.ttms.privilege.entity.PdaRole;
import com.chenlai.cloud.ttms.privilege.service.IPdaRoleService;

/**
 * 角色Controller
 *
 * @author swing.luo
 */
@RestController
@RequestMapping("/pdarole")
public class PdaPdaRoleController {

	@Autowired
	private IPdaRoleService roleService;

	/**
	 *
	 * 获取权限列表
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/datalist", method = RequestMethod.POST)
	public StaticExchangeEntity<PdaRole> dataList(@RequestBody StaticExchangeEntity<PdaRole> condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// 获取数据列表
		List<PdaRole> rows = roleService.findByTenant(tenantId, true);
		// 返回数据
		condition.setMain(rows);
		return condition;
	}

	/**
	 *
	 * 获取权限列表
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/rolelist", method = RequestMethod.POST)
	public StaticExchangeEntity<PdaRole> rolelist(@RequestBody StaticExchangeEntity<PdaRole> condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// 获取数据列表
		List<PdaRole> rows = roleService.findByTenant(tenantId, false);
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
	public StaticExchangeEntity<PdaRole> save(@RequestBody StaticExchangeEntity<PdaRole> entities) {
		StaticExchangeEntity<PdaRole> resp = new StaticExchangeEntity<PdaRole>();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		if (entities.getMain() != null && !entities.getMain().isEmpty()) {
			// 设置租户id
			for (PdaRole role : entities.getMain()) {
				role.setTenantId(tenantId);
			}
		}
		this.roleService.save(entities.getMain());
		resp.setMain(entities.getMain());
		return resp;
	}
}
