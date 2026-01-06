/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.auth;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.IncorrectCredentialsException;
import org.apache.shiro.authc.LockedAccountException;
import org.apache.shiro.authc.UnknownAccountException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.message.MessageHelper;

/**
 * This class is used for authentication based on database for exception, we will use interceptor to handle it later.
 *
 * @author Bill Xu
 */
@Service("authentication")
public class AuthenticationImpl implements Authentication {
	private static Logger logger = LoggerFactory.getLogger(AuthenticationImpl.class);

	@Override
	public String login(Integer tenantId, String userCode, String password) {
		String result = "success";
		Subject currentUser = SecurityUtils.getSubject();
		UsernamePasswordToken token = new UsernamePasswordToken(tenantId + "-" + userCode, password);
		try {
			currentUser.login(token);
			logger.info("User [" + currentUser.getPrincipal() + "] logged in successfully.");
		} catch (UnknownAccountException uae) {
			result = MessageHelper.getMessage("p3000"); // 账号或密码不正确！;
			logger.error("password === > " + password);
			logger.error("UnknownAccountException", uae);
		} catch (IncorrectCredentialsException ice) {
			result = MessageHelper.getMessage("p3000"); // 账号或密码不正确！;
			logger.error("UnknownAccountException", ice);
		} catch (LockedAccountException lae) {
			result = MessageHelper.getMessage("p3001"); // 账号被锁定！;
			logger.error("UnknownAccountExeption", lae);
		} catch (AuthenticationException ae) {
			result = MessageHelper.getMessage("p3002"); // 认证失败";
			logger.error("UnknownAccountException", ae);
		}

		return result;
	}

	@Override
	public void logOut() {
		Subject currentUser = SecurityUtils.getSubject();
		logger.info("User [" + currentUser.getPrincipal() + "] logged out.");
		currentUser.logout();
	}

}
