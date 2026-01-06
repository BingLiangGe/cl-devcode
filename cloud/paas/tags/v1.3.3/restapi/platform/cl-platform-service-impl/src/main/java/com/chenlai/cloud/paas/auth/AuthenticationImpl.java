/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.auth;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.util.MD5Util;
import com.chenlai.cloud.paas.tenant.entity.Tenant;
import com.chenlai.cloud.paas.tenant.service.ITenantService;
import com.chenlai.cloud.paas.user.IUserService;
import com.chenlai.cloud.paas.user.User;

/**
 * 登录认证.
 *
 * @author Bill Xu
 * @author Tony.Tong
 */
@Service("authentication")
public class AuthenticationImpl implements Authentication {

	@Autowired
	private IUserService userService;

	@Autowired
	private ITenantService tenantService;

	@Autowired
	private IBranchService branchService;

	@Override
	public UserSession login(String tenantCode, String branchCode, String userCode, String password) throws CLException {
		if (!StringUtils.hasText(password)) {
			throw new CLException("p3000", MessageHelper.getMessage("p3000")); // 无此账号或密码不正确信息
		}
		// 1.根据租户代号查询公司信息
		Tenant tenant = tenantService.findByTenantShortCode(tenantCode);
		if (tenant == null) {
			throw new CLException("p3004", MessageHelper.getMessage("p3004")); // 无此租户信息
		}
		if (tenant.getStatus() != 0) {
			throw new CLException("p3010", MessageHelper.getMessage("p3010")); // 租户已经被禁用
		}

		Integer tenantId = tenant.getTenantId();
		// 2.根据租户ID、用户名查询用户信息
		User user = userService.findByUserCode(tenantId, userCode);
		if (user == null) {
			throw new CLException("p3005", MessageHelper.getMessage("p3005")); // 无此用户信息
		}

		// 3.判断用户是否被禁用
		if (user.getIsEnabled() == 0) {
			throw new CLException("p3008", MessageHelper.getMessage("p3008")); // 用户被禁用
		}
		String encyptPassword = MD5Util.md5(password);
		String oldPassword = user.getPassword();
		if (!encyptPassword.equals(oldPassword)) {
			throw new CLException("p3000", MessageHelper.getMessage("p3000")); // 无此账号或密码不正确信息
		}

		if (branchCode == null) {
			branchCode = user.getBranchCode();
		}
		// add by jerry.chen 2015/06/09,验证用户是否属于该网点
		if (StringUtils.hasText(branchCode) && !branchCode.equals(user.getBranchCode())) {
			throw new CLException("p3005", MessageHelper.getMessage("p3005")); // 无此用户信息;
		}

		// 5.根据登录用户所属网点编号获取网点详细信息
		Branch branch = null;
		if (branchCode != null) {
			branch = branchService.findByCode(tenantId, branchCode);
			if (branch == null) {
				throw new CLException("p3009", MessageHelper.getMessage("p3009")); // 此用户所在的网点已被禁用，无法登陆！;
			}
		}

		String sessionId = tenantId + ":" + UUID.randomUUID().toString().toUpperCase().replace("-", "");
		UserSession session = new UserSession();
		session.setSessionId(sessionId);
		session.setTenantId(tenantId);
		session.setTenantCode(tenant.getTenantCode());
		session.setTenantShortCode(tenant.getTenantShortCode());
		session.setTenantName(tenant.getTenantName());
		session.setUserId(user.getUserId());
		session.setUserCode(user.getUserCode());
		session.setUserName(user.getUserName());
		session.setUserType(user.getUserType());
		session.setStaffId(user.getStaffId());
		session.setCustomerId(user.getCustomerId());
		session.setBranchCode(branchCode);
		if (branch != null) {
			session.setBranchName(branch.getBranchName());
			session.setIsSettlementCenter(branch.getIsSettlementCenter());
			session.setSettlementCenter(branch.getSettlementCenter());
			session.setInnerCode(branch.getInnerCode());
			session.setBranchType(branch.getBranchType());
			session.setBranchName(branch.getBranchName());
		}
		session.setAdmin(user.getIsAdmin() == 1);
		return session;
	}

	@Override
	public void logout(UserSession userSession) {
		if (userSession == null) {
			return;
		}
		userService.deletePushAccount(userSession.getUserCode(), userSession.getTenantId());
	}

	@Override
	public void switchProduct(String productCode) {

	}

}
