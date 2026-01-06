/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.auth.shiro;

import java.util.ArrayList;
import java.util.List;

import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.chenlai.cloud.paas.common.util.MD5Util;
import com.chenlai.cloud.paas.user.IUserService;
import com.chenlai.cloud.paas.user.User;

/**
 * 权限认证
 *
 * @author Henry.liu
 */
public class ShiroDbRealm extends AuthorizingRealm {
	private static Logger log = LoggerFactory.getLogger(ShiroDbRealm.class);

	@Autowired
	private IUserService userService;

	@SuppressWarnings("unused")
	@Override
	protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
		SimpleAuthorizationInfo info = new SimpleAuthorizationInfo();

		// 获取当前登录的用户名
		String account = (String) super.getAvailablePrincipal(principals);

		List<String> roles = new ArrayList<String>();
		List<String> permissions = new ArrayList<String>();

		// 给当前用户设置角色
		info.addRoles(roles);

		// 给当前用户设置权限
		info.addStringPermissions(permissions);
		return info;
	}

	/**
	 * 认证回调函数,登录时调用.
	 */
	@Override
	protected AuthenticationInfo doGetAuthenticationInfo(org.apache.shiro.authc.AuthenticationToken authToken) throws AuthenticationException {
		if (log.isInfoEnabled()) {
			log.info("登录回调查询数据库进行shiro验证！");
		}
		UsernamePasswordToken token = (UsernamePasswordToken) authToken;
		String userName = token.getUsername();
		String[] info = userName.split("-");
		String tenantId = info[0];
		String userCode = info[1];
		String password = new String(token.getPassword());
		try {
			User user = userService.findByUserName(Integer.parseInt(tenantId), userCode);
			if (user == null) {
				return null;
			}

			if (user.getPassword().equals(MD5Util.md5(password))) {
				return new SimpleAuthenticationInfo(user.getUserCode(), password, user.getUserCode());
			}
		} catch (Exception e) {
			log.warn("登录查询用户信息出错！" + e);
		}
		return null;
	}
}
