/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.tenant.entity.Tenant;
import com.chenlai.cloud.paas.tenant.service.ITenantService;

/**
 * 租户控制器
 *
 * @author Lance.Lin
 *
 */
@RestController
@RequestMapping("/tenant")
public class TenantController {

	@Autowired
	private ITenantService tenantService;

	/**
	 * 添、删、改
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<Tenant> save(@RequestBody StaticExchangeEntity<Tenant> condition) {
		try {
			// 从会话中读取登录信息
			UserSession userSession = UserSessionContext.getSessionContext();

			List<Tenant> tenantList = condition.getMain();
			boolean result = tenantService.save(tenantList, userSession.getProductCode());
			if (result) {
				condition.setErrorMessage(MessageHelper.getMessage("p1007"));
			} else {
				condition.setErrorMessage(MessageHelper.getMessage("p1008"));
				condition.setErrorCode("p1008");
			}
		} catch (CLException e) {
			e.printStackTrace();

			condition.setErrorCode(e.getCode());
			condition.setErrorMessage(e.getMessage());
		}

		return condition;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public StaticExchangeEntity<Tenant> update(HttpServletRequest request, @RequestBody StaticExchangeEntity<Tenant> condition) {
		// 返回结果
		condition.setErrorMessage(MessageHelper.getMessage("p1010"));
		condition.setErrorCode("p1010");

		// 取出租户信息
		List<Tenant> tenantList = condition.getMain();
		if (tenantList != null && tenantList.size() > 0) {
			Tenant tenant = tenantList.get(0);
			// 调用接口更新租户图标信息
			boolean result = tenantService.updateTenantLogoById(tenant);
			if (result) {
				condition.setErrorCode(null);
				condition.setErrorMessage(MessageHelper.getMessage("p1009"));
			}
		}

		return condition;
	}

	@RequestMapping(value = "/getTenantById", method = RequestMethod.POST)
	public StaticExchangeEntity<Tenant> getTenantById(HttpServletRequest request, Integer tenantId) {
		// 保存返回的结果
		StaticExchangeEntity<Tenant> condition = new StaticExchangeEntity<Tenant>();

		// 取得租户的信息
		Tenant tenant = tenantService.findById(tenantId);
		List<Tenant> rows = new ArrayList<Tenant>();
		rows.add(tenant);

		condition.setMain(rows);
		return condition;
	}

	/**
	 * 查询
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Tenant> query(HttpServletRequest request, @RequestBody StaticExchangeEntity<Tenant> condition) {
		// 查询对象
		Tenant query = new Tenant();

		// 租户名称
		String tenantName = "";

		// 租户状态
		Integer status = 0;
		String state = null;

		// 参数对象
		Map<String, Object> map = condition.getSimpleCriteria();
		if (map != null) {
			tenantName = (String) map.get("tenantName");
			state = (String) map.get("status");
			query.setTenantCode((String) map.get("tenantCode"));
		}
		query.setTenantName(tenantName);
		if (state != null) {
			status = Integer.parseInt(state);
			query.setStatus(status);
		}
		List<Tenant> rows = tenantService.findByTenant(query);

		StaticExchangeEntity<Tenant> datas = new StaticExchangeEntity<Tenant>();
		datas.setMain(rows);

		return datas;
	}

	/**
	 * 菜单表的租户名称查询
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/queryname", method = RequestMethod.POST)
	public StaticExchangeEntity<Tenant> queryName() {
		// 从会话中读取登录信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 查询对象
		Tenant query = new Tenant();
		query.setTenantId(tenantId);

		List<Tenant> rows = tenantService.findByTenant(query);

		StaticExchangeEntity<Tenant> datas = new StaticExchangeEntity<Tenant>();
		datas.setMain(rows);

		return datas;
	}
}
