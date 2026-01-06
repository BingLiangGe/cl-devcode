/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.ui.userpref;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.ui.userpref.entity.UserPref;
import com.chenlai.cloud.paas.ui.userpref.service.IUserPrefService;

/**
 * 用户偏好控制层
 *
 * @author sandy.li
 */
@RestController
@RequestMapping("/userpref")
public class UserPrefController {
	@Autowired
	private IUserPrefService userprefService;
	/**
	 * 保存用户偏好
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<UserPref> save(@RequestBody StaticExchangeEntity<UserPref> condition) {
		// 从会话中读取登录信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();
		List<UserPref> userprefList = condition.getMain();
		userprefService.save(userprefList,tenantId,userId);		
		return condition;
	}
	/**
	 * 查询用户偏好
	 * @param condition
	 * @return
	 */
	
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<UserPref> query(@RequestBody StaticExchangeEntity<UserPref> condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();
		Map<String,Object> user =condition.getSimpleCriteria();
		Integer menuId =(Integer) user.get("menuId");
		List<UserPref> userPref = userprefService.query(menuId, tenantId, userId);	
		condition.setMain(userPref);
		return condition;
	}
}
