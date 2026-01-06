/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.permission.function.entity.Role;
import com.chenlai.cloud.paas.permission.function.service.IRoleService;

/**
 * 角色action
 *
 * @author swing.luo
 */
@RestController
@RequestMapping("/role")
public class RoleController {

	@Autowired
	private IRoleService roleService;

	private static String FIX_OBJECT = "O-";

	/**
	 * 查询网点下的角色
	 *
	 * @param condition
	 * @return StaticExchangeEntity<Branch>
	 */
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity<Role> findRoleByBranch(@RequestBody StaticExchangeEntity<Role> condition) {
		// 读取会话信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		StaticExchangeEntity<Role> result = new StaticExchangeEntity<Role>();
		String branchCode = null;
		List<Role> roleList = null;
		if (condition.getSimpleCriteria() != null) {
			branchCode = (String) condition.getSimpleCriteria().get("branchCode");
		}
		if (StringUtils.isNotBlank(branchCode)) {
			roleList = roleService.findRoleByBranch(tenantId, branchCode);
		}
		result.setMain(roleList);
		return result;
	}

	/**
	 * 保存角色信息
	 *
	 * @param condition
	 * @return StaticExchangeEntity<Branch>
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<Role> save(@RequestBody StaticExchangeEntity<Role> condition) {
		// 读取会话信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();
		// 读取角色列表数据
		List<Role> roleList = condition.getMain();

		// 填充租户ID及操作人
		if (roleList != null && roleList.size() > 0) {
			for (Role role : roleList) {
				role.setTenantId(tenantId);
				role.setCreator(userId);
			}
		}

		roleService.save(roleList);
		return condition;
	}

	/**
	 *
	 * 保存角色权限以及用户关联数据
	 *
	 * @return
	 */
	@RequestMapping(value = "/saveroledata", method = RequestMethod.POST)
	public Map<String, Object> saveRoleData(Integer roleId, String[] bocodes, String[] actioncodes, Integer[] userIds) {
		// 读取会话信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		for (int i = 0; i < actioncodes.length; i++) {
			bocodes[i] = StringUtils.removeStart(bocodes[i], FIX_OBJECT);
			actioncodes[i] = splitActionCode(actioncodes[i]);
		}

		// 读取会话信息
		roleService.saveRoleData(tenantId, roleId, bocodes, actioncodes, userIds);
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("message", "保存成功");

		return resultMap;
	}

	/**
	 *
	 *
	 * @param actionCdoe
	 * @return
	 */
	private static String splitActionCode(String actionCdoe) {
		return StringUtils.split(actionCdoe, "~")[1];
	}
}
