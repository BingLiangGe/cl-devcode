/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.user;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.entity.StaticExchangeEntity;
import com.chenlai.cloud.ems.tenant.ITenantService;
import com.chenlai.cloud.ems.util.CacheUtils;

/**
 * 用户管理控制器
 * 
 * @author infi.wang
 */
@RestController
public class UserController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IUserService userService;

	@Autowired
	private ITenantService tenantService;

	/**
	 * 
	 * 用户信息查询，关联了公司表、网点表（一对一关系表查询）
	 *
	 * @param user 用户对象
	 * @return 用户集合
	 */
	@RequestMapping(value = "/user/getuserpager", method = RequestMethod.POST)
	public StaticExchangeEntity<UserJoin> getUserPagerByWhere(@RequestBody StaticExchangeEntity<UserJoin> condition, HttpServletRequest request) {
		if (log.isInfoEnabled()) {
			log.info("用户信息查询：condition:" + condition.toString());
		}
		UserJoin user = new UserJoin();
		user.setTenantId(CacheUtils.getTenantId(request));// 加权限
		if (condition != null && condition.getSimpleCriteria() != null) {
			user.setUserCode((String) condition.getSimpleCriteria().get("userCodeOrName"));
			user.setTenantName((String) condition.getSimpleCriteria().get("tenantName"));
			user.setSiteCode((String) condition.getSimpleCriteria().get("siteCode"));
			user.setRoleName((String) condition.getSimpleCriteria().get("roleName"));
		}

		List<UserJoin> rows = userService.getUserInfoByWhere(user);
		StaticExchangeEntity<UserJoin> users = new StaticExchangeEntity<UserJoin>();
		users.setMain(rows);
		return users;
	}

	/**
	 * 
	 * 修稿用户角色和更新状态信息
	 *
	 * @param user 用户对象
	 * @return 用户集合
	 */
	@RequestMapping(value = "/user/update", method = RequestMethod.POST)
	public StaticExchangeEntity<UserJoin> update(@RequestBody StaticExchangeEntity<UserJoin> condition, HttpServletRequest request) {
		if (condition.getMain() != null && !condition.getMain().isEmpty()) {
			List<User> users = new ArrayList<User>();
			User user = null;
			for (UserJoin join : condition.getMain()) {
				user = new User();
				user.setUserCode(join.getUserCode());
				user.setRoleName(join.getRoleName());
				user.setUpdated(join.getUpdated());
				users.add(user);
			}
			userService.updateRoleAndUpdated(users);
		}
		return condition;
	}
}
