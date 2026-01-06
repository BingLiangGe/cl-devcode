/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.permission.function.entity.OwnerType;
import com.chenlai.cloud.paas.permission.function.entity.Permission;
import com.chenlai.cloud.paas.permission.function.service.IPermissionService;

/**
 * 权限action
 *
 * @author swing.luo
 */
@RestController
@RequestMapping("/permission")
public class PermissionController {

	@Autowired
	private IPermissionService permissionService;

	private static String FIX_OBJECT = "O-";

	private static String FIX_ACTION = "A-";

	private static String FIX_USER = "U-";

	/**
	 *
	 * 保存用户授权信息
	 *
	 * @return
	 */
	@RequestMapping(value = "/saveuserauth", method = RequestMethod.POST)
	public Map<String, Object> saveUserAuth(String[] userIds, String[] bocodes, String[] actioncodes) {
		// userIds不为空时需要移动ID的前缀字符
		if (userIds != null && userIds.length > 0) {
			int size = userIds.length;
			for (int i = 0; i < size; i++) {
				userIds[i] = StringUtils.removeStart(userIds[i], FIX_USER);
			}
		}
		// bocodes为null时移除所有用户的权限
		if (bocodes != null && bocodes.length > 0) {
			int size = actioncodes.length;
			for (int i = 0; i < size; i++) {
				bocodes[i] = StringUtils.removeStart(bocodes[i], FIX_OBJECT);
				actioncodes[i] = splitActionCode(actioncodes[i]);
			}
		}
		// 读取会话信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		permissionService.save(tenantId, OwnerType.USER.getValue(), userIds, bocodes, actioncodes);
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("message", "保存成功");
		return resultMap;
	}

	/**
	 *
	 * 查找权限信息
	 *
	 * @return
	 */
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public Map<String, Object> find(String owner, Integer ownerType) {
		List<String> codes = null;

		// 读取会话信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<Permission> permissionList = permissionService.findByOwner(tenantId, ownerType, owner);
		if (permissionList != null && permissionList.size() > 0) {
			codes = new ArrayList<String>();
			for (Permission p : permissionList) {
				codes.add(FIX_ACTION + p.getBoCode() + "~" + p.getActionCode());
			}
		}
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("rows", codes);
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
