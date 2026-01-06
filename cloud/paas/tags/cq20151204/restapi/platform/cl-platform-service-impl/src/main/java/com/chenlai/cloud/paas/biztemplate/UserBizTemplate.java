/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.biztemplate;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.MD5Util;
import com.chenlai.cloud.paas.user.IUserService;

/**
 * 用户业务对象基础资料保存前需要调用的业务方法
 *
 * @auther Terry.Zhong
 */
@Service("userBizTemplate")
public class UserBizTemplate extends AbstractBizTemplate {

	@Autowired
	private IUserService userService;

	@Override
	protected List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list) throws CLException,
			SQLException {
		for (IDynamicEntity dynamicEntity : list) {
			if (dynamicEntity.inserted()) {
				// 检测用户名是否重复
				String userCode = dynamicEntity.getValue("userCode");
				String userName = dynamicEntity.getValue("userName");
				String branchCode = dynamicEntity.getValue("branchCode");
				boolean result = userService.exists(tenantId, branchCode, -1, userCode, userName);
				if (result) {
					throw new CLException("p1025", MessageHelper.getMessage("p1025"));
				}

				// 检查员工ID是否被使用
				Object object = dynamicEntity.getValue("staffId");
				if (object != null) {
					Integer staffId = Integer.parseInt(String.valueOf(object));
					result = userService.exists(tenantId, branchCode, -1, staffId);
					if (result) {
						throw new CLException("p1038", MessageHelper.getMessage("p1038"));
					}
				}

				// 取得前台输入的密码
				String password = dynamicEntity.getValue("password");
				dynamicEntity.put("password", MD5Util.md5(password));
			} else if (dynamicEntity.updated()) {
				// 检测用户名是否重复
				Integer userId = Integer.parseInt(String.valueOf(dynamicEntity.getValue("userId")));
				String userCode = dynamicEntity.getValue("userCode");
				String userName = dynamicEntity.getValue("userName");
				String branchCode = dynamicEntity.getValue("branchCode");
				boolean result = userService.exists(tenantId, branchCode, userId, userCode, userName);
				if (result) {
					throw new CLException("p1025", MessageHelper.getMessage("p1025"));
				}

				// 检查员工ID是否被使用
				Object object = dynamicEntity.getValue("staffId");
				if (object != null) {
					Integer staffId = Integer.parseInt(String.valueOf(object));
					result = userService.exists(tenantId, branchCode, -1, staffId);
					if (result) {
						throw new CLException("p1038", MessageHelper.getMessage("p1038"));
					}
				}

				// 移除密码
				dynamicEntity.remove("password");
			} else if (dynamicEntity.deleted()) {
				// 移除密码
				dynamicEntity.remove("password");
			}
		}

		return list;
	}
}
