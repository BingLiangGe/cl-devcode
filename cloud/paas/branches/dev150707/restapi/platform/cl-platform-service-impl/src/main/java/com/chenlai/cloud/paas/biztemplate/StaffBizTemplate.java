/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.biztemplate;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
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
@Service("staffBizTemplate")
public class StaffBizTemplate extends AbstractBizTemplate {

	/**
	 * 用户定义的业务对象代码
	 */
	private final static String PUB_USER = "pub_user";

	@Autowired
	private IUserService userService;

	@Override
	protected List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list) throws CLException,
			SQLException {
		// 员工离职时需更新对应的用户状态为未启用
		// 保存离职的员工列表
		List<IDynamicEntity> updateList = new ArrayList<IDynamicEntity>();
		IDynamicEntity entity = null;

		// 保存每个离职员工的更新条件
		List<Map<String, Object>> paramsMaps = new ArrayList<Map<String, Object>>();
		Map<String, Object> paramsMap = null;

		// 遍历员工的数据集
		for (IDynamicEntity dynamicEntity : list) {
			if (dynamicEntity.updated()) {
				// 如果密码没有做修改，则不更新
				String pdaPwd = dynamicEntity.getValue("pdaPwd");
				if ("****".equals(pdaPwd)) {
					dynamicEntity.remove("pdaPwd");
				}

				// 员工姓名及网点编码
				String staffName = dynamicEntity.getValue("staffName");
				String branchCode = dynamicEntity.getValue("branchCode");
				Integer state = Integer.parseInt(String.valueOf(dynamicEntity.getValue("state")));

				// 更新用户名称、所属网点
				entity = new DynamicEntity();
				entity.setValue("userName", staffName);
				entity.setValue("branchCode", branchCode);

				// 离职状态或者休假时禁用账号
				if (state == 0 || state == 2) {
					entity.setValue("isEnabled", 0);
				} else {
					// 启用账号
					entity.setValue("isEnabled", 1);
				}
				updateList.add(entity);

				// 更新的条件
				paramsMap = new HashMap<String, Object>();
				paramsMap.put("staffId", dynamicEntity.getValue("staffId"));
				paramsMaps.add(paramsMap);
			} else if (dynamicEntity.deleted()) {
				dynamicEntity.remove("pdaPwd");
			} else if (dynamicEntity.inserted()) {
				// 检测用户名是否重复
				String staffCode = dynamicEntity.getValue("staffCode");
				String staffName = dynamicEntity.getValue("staffName");
				String branchCode = dynamicEntity.getValue("branchCode");
				boolean result = userService.exists(tenantId, branchCode, -1, staffCode, staffName);
				if (result) {
					throw new CLException("p1025", MessageHelper.getMessage("p1025"));
				}
			}
		}

		// 更新对应用户的状态
		if (updateList.size() > 0) {
			this.dynamicEntityService.update(tenantId, PUB_USER, updateList, paramsMaps);
		}

		// 保存员工的数据
		this.dynamicEntityService.save(tenantId, boCode, list);

		// 新增的用户列表
		List<IDynamicEntity> insertList = new ArrayList<IDynamicEntity>();

		// 遍历员工的数据集
		for (IDynamicEntity dynamicEntity : list) {
			if (dynamicEntity.inserted()) {
				// 构造用户实体对象
				entity = new DynamicEntity();
				entity.setValue("tenantId", dynamicEntity.getValue("tenantId"));
				entity.setValue("userCode", dynamicEntity.getValue("staffCode"));
				entity.setValue("isAdmin", "0");
				entity.setValue("userType", "0");
				entity.setValue("staffId", dynamicEntity.getValue("staffId"));

				entity.setValue("userName", dynamicEntity.getValue("staffName"));
				entity.setValue("password", MD5Util.md5(String.valueOf(dynamicEntity.getValue("pdaPwd"))));
				entity.setValue("branchCode", dynamicEntity.getValue("branchCode"));
				entity.setValue("isEnabled", "1");
				entity.setRs("i0");

				insertList.add(entity);
			}
		}

		// 保存用户的数据
		if (insertList.size() > 0) {
			this.dynamicEntityService.insert(tenantId, PUB_USER, insertList);
			this.dynamicEntityService.changeBOVersion(tenantId, PUB_USER);
		}

		return list;
	}
}
