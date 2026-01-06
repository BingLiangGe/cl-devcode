/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.user;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.MD5Util;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 用户控制器
 * 
 * @author Terry.Zhong
 *
 */
@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private IUserService userService;

	@Autowired
	private IBranchService branchService;

	/**
	 * 登录用户修改自己的登录密码
	 *
	 * @param request
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public StaticExchangeEntity<User> update(HttpServletRequest request, @RequestBody StaticExchangeEntity<User> condition) {
		// 返回结果
		condition.setErrorMessage(MessageHelper.getMessage("p1012"));
		condition.setErrorCode("p1012");

		// 从会话中读取登录信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		// 取出用户密码信息
		List<User> userList = condition.getMain();
		if (userList != null && userList.size() > 0) {
			User user = userList.get(0);

			// 验证必填项
			if (user.getOldPassword() == null || "".equals(user.getOldPassword())) {
				condition.setErrorMessage(MessageHelper.getMessage("p1013"));
				return condition;
			}

			// 验证必填项
			if (user.getPassword() == null || "".equals(user.getPassword())) {
				condition.setErrorMessage(MessageHelper.getMessage("p1014"));
				return condition;
			}

			// 验证必填项
			if (user.getConfirmPassword() == null || "".equals(user.getConfirmPassword())) {
				condition.setErrorMessage(MessageHelper.getMessage("p1015"));
				return condition;
			}

			// 验证两次密码是否输入一致
			if (!user.getPassword().equals(user.getConfirmPassword())) {
				condition.setErrorMessage(MessageHelper.getMessage("p1016"));
				return condition;
			}

			// 验证旧密码是否正确
			if (!sessionUser.getPassword().equals(MD5Util.md5(user.getOldPassword()))) {
				condition.setErrorMessage(MessageHelper.getMessage("p1017"));
				return condition;
			}

			// 加密用户密码
			user.setUserId(sessionUser.getUserId());
			user.setPassword(MD5Util.md5(user.getPassword()));

			// 调用接口更新用户密码
			boolean result = userService.modifyPasswordByUserId(user);
			if (result) {
				condition.setErrorCode(null);
				condition.setErrorMessage(MessageHelper.getMessage("p1011"));

				// 更新会话中的用户密码
				sessionUser.setPassword(user.getPassword());
				RedisCacheUtils.setUser(request, sessionUser);
			}
		}

		return condition;
	}

	/**
	 * 管理员重置其他用户的登录密码
	 *
	 * @param request
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/reset", method = RequestMethod.POST)
	public StaticExchangeEntity<User> reset(HttpServletRequest request, @RequestBody StaticExchangeEntity<User> condition) {
		// 返回结果
		condition.setErrorMessage(MessageHelper.getMessage("p1019"));
		condition.setErrorCode("p1019");

		// 取出用户密码信息
		List<User> userList = condition.getMain();
		if (userList != null && userList.size() > 0) {
			User user = userList.get(0);

			// 取得手机号码
			String telephone = user.getTel();

			// 截取手机号码后六位
			if (telephone != null && telephone.length() > 5) {
				telephone = telephone.substring(telephone.length() - 6, telephone.length());
			}

			user.setUserId(user.getUserId());
			user.setPassword(MD5Util.md5(telephone));

			// 调用接口更新用户密码
			boolean result = userService.modifyPasswordByUserId(user);
			if (result) {
				condition.setErrorCode(null);
				condition.setErrorMessage(MessageHelper.getMessage("p1018"));
			}
		}

		return condition;
	}

	/**
	 * 
	 * 根据租户id和网点编码查询用户
	 *
	 * @param request
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<User> queryUserByTenantIdAndBranchCodes(HttpServletRequest request, @RequestBody StaticExchangeEntity<User> condition) {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Branch branch = new Branch();
		branch.setTenantId(sessionUser.getTenantId());
		branch.setIsEnabled(1);// 设置网点为已启用
		List<Branch> branchs = branchService.findBranchByEntity(branch);
		List<String> branchCodes = new ArrayList<String>();
		if (null != branchs && branchs.size() > 0) {
			for (int i = 0; i < branchs.size(); i++) {
				branchCodes.add(branchs.get(i).getBranchCode());
			}
		}
		List<User> users = new ArrayList<User>();
		if (branchCodes.size() > 0) {
			users = userService.findInBranchs(sessionUser.getTenantId(), branchCodes);
		}
		condition.setMain(users);
		return condition;
	}
}
