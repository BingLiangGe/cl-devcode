/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.user;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.DynamicEntityController;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.MD5Util;

/**
 * 用户控制器
 *
 * @author Terry.Zhong
 *
 */
@RestController
@RequestMapping("/user")
public class UserController {
	/**
	 * 日志读写器
	 */
	private static Logger logger = LoggerFactory.getLogger(DynamicEntityController.class);

	// 生成随机密码
	private static String randomStr = "0123456789";

	@Autowired
	private IUserService userService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	/**
	 * 登录用户修改自己的登录密码
	 *
	 * @param request
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public StaticExchangeEntity<User> update(@RequestBody StaticExchangeEntity<User> condition) {
		// 返回结果
		condition.setErrorMessage(MessageHelper.getMessage("p1012"));
		condition.setErrorCode(null);
		Map<String, Object> returnMap = new HashMap<String, Object>();
		returnMap.put("errorCode", "p1012");
		condition.setExtraInfo(returnMap);

		// 从会话中读取登录信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 取出用户密码信息
		List<User> userList = condition.getMain();
		if (userList != null && userList.size() > 0) {
			User user = userList.get(0);
			String userCode = userSession.getUserCode();
			String oldPassword = user.getOldPassword();
			String newPassword = user.getPassword();
			String confirmPassword = user.getConfirmPassword();

			// 验证必填项
			if (!StringUtils.hasText(oldPassword)) {
				condition.setErrorMessage(MessageHelper.getMessage("p1013"));
				returnMap.put("errorCode", "p1013");
				return condition;
			}

			// 验证必填项
			if (!StringUtils.hasText(newPassword)) {
				condition.setErrorMessage(MessageHelper.getMessage("p1014"));
				returnMap.put("errorCode", "p1014");
				return condition;
			}

			// 验证必填项
			if (!StringUtils.hasText(confirmPassword)) {
				condition.setErrorMessage(MessageHelper.getMessage("p1015"));
				returnMap.put("errorCode", "p1015");
				return condition;
			}
			// 验证两次密码是否输入一致
			if (!user.getPassword().equals(confirmPassword)) {
				condition.setErrorMessage(MessageHelper.getMessage("p1016"));
				returnMap.put("errorCode", "p1016");
				return condition;
			}

			user = this.userService.findByUserCode(tenantId, userCode);
			if (user == null) {
				condition.setErrorMessage(MessageHelper.getMessage("p1016"));
				returnMap.put("errorCode", "p1016");
			}
			// 验证旧密码是否正确
			if (!user.getPassword().equals(MD5Util.md5(oldPassword))) {
				condition.setErrorMessage(MessageHelper.getMessage("p1017"));
				returnMap.put("errorCode", "p1017");
				return condition;
			}

			// 加密用户密码
			user.setPassword(MD5Util.md5(newPassword));

			// 调用接口更新用户密码
			boolean result = userService.modifyPasswordByUserId(user);
			if (result) {
				condition.setErrorCode(null);
				returnMap.put("errorCode", "p1011");
				condition.setErrorMessage(MessageHelper.getMessage("p1011"));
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
	public StaticExchangeEntity<User> queryUserByTenantIdAndBranchCodes(@RequestBody StaticExchangeEntity<User> condition) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		Branch branch = new Branch();
		branch.setTenantId(tenantId);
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
			users = userService.findInBranchs(tenantId, branchCodes);
		}
		condition.setMain(users);
		return condition;
	}

	// 随机生成密码并更新密码
	@RequestMapping(value = "/resetPssword", method = RequestMethod.POST)
	public StaticExchangeEntity<User> resetPssword(@RequestBody StaticExchangeEntity<User> condition) {
		try {
			// 返回结果
			condition.setErrorMessage(MessageHelper.getMessage("p1019"));
			condition.setErrorCode("p1019");

			// 取出用户密码信息
			List<User> userList = condition.getMain();
			if (userList != null && userList.size() > 0) {
				User user = userList.get(0);
				String password = user.getPassword();
				user.setPassword(MD5Util.md5(password));

				// 调用接口更新用户密码
				boolean result = userService.modifyPasswordByUserId(user);
				if (result) {
					condition.setErrorCode(null);
					condition.setErrorMessage(MessageHelper.getMessage("p1018"));
				}

				// 密码回填，用于页面展示
				user.setPassword(password);
			}

			return condition;
		} catch (CLException e) {
			logger.error("生成密码出错:", e);
			e.printStackTrace();

			return null;
		}
	}

	// 随机生成密码
	@RequestMapping(value = "/getPassword", method = RequestMethod.POST)
	public String getPassword() {
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		try {
			Random random = new Random();

			StringBuffer sb = new StringBuffer();
			int length = 4;
			for (int i = 0; i < length; i++) {

				int number = random.nextInt(10);

				sb.append(randomStr.charAt(number));
			}
			return sb.toString();

		} catch (CLException e) {
			logger.error("生成密码出错:", e);
			e.printStackTrace();

			entity.setErrorCode(e.getCode());
			entity.setErrorMessage(e.getMessage());
			return null;
		}
	}

	/**
	 *
	 * 根据租户id查询用户
	 *
	 * @param request
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/findByTanantId", method = RequestMethod.POST)
	public StaticExchangeEntity<User> findByTanantId(@RequestBody StaticExchangeEntity<User> condition) {
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> criteria = condition.getSimpleCriteria();
			Integer tenantId = (Integer) criteria.get("tenantId");
			if (tenantId == null) {
				throw new CLException("product-1001");
			}
			Branch branch = new Branch();
			branch.setTenantId(tenantId);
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
				users = userService.findInBranchs(tenantId, branchCodes);
			}
			condition.setMain(users);
		}
		return condition;
	}

	/**
	 *
	 * 根据租户id查询特定用户
	 *
	 * @param request
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/findForBoss", method = RequestMethod.POST)
	public StaticExchangeEntity<User> findForBoss(@RequestBody StaticExchangeEntity<User> condition) {
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> criteria = condition.getSimpleCriteria();
			Integer tenantId = (Integer) criteria.get("tenantId");
			if (tenantId == null) {
				throw new CLException("product-1001");
			}
			List<User> users = userService.findForBoss(tenantId, null);
			condition.setMain(users);
		}
		return condition;
	}

	/**
	 *
	 * 获取所有的用户信息
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/findalluserinfo", method = RequestMethod.POST)
	public StaticExchangeEntity<User> getAllUserInfo(@RequestBody StaticExchangeEntity<User> condition) {
		List<User> users = userService.getAllUserInfo();
		condition.setMain(users);
		return condition;
	}

}
