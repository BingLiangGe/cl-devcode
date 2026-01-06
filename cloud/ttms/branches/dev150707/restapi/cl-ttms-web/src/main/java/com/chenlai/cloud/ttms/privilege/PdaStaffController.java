/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.staff.entity.Staff;
import com.chenlai.cloud.paas.staff.service.IStaffService;
import com.chenlai.cloud.paas.user.IUserService;

/**
 * 员工角色controller
 *
 * @author swing.luo
 */
@RestController
@RequestMapping("/pdastaff")
public class PdaStaffController {

	@Autowired
	private IStaffService staffService;

	@Autowired
	private IUserService userService;

	/**
	 *
	 * 用户信息查询，关联了公司表、网点表（一对一关系表查询）
	 *
	 * @param user 用户对象
	 * @return 用户集合
	 */
	@RequestMapping(value = "/datalist")
	public StaticExchangeEntity<Staff> getUserPagerByWhere(@RequestBody StaticExchangeEntity<Staff> condition) {
		Staff model = new Staff();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		model.setTenantId(tenantId);// 加权限
		if (condition != null && condition.getSimpleCriteria() != null) {
			model.setStaffCode((String) condition.getSimpleCriteria().get("staffCode"));
			model.setBranchCode((String) condition.getSimpleCriteria().get("branchCode"));
			model.setRoleName((String) condition.getSimpleCriteria().get("roleName"));
		}
		List<Staff> rows = staffService.findList(model);
		StaticExchangeEntity<Staff> users = new StaticExchangeEntity<Staff>();
		users.setMain(rows);
		return users;
	}

	/**
	 * 获取用户列表
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/listUser")
	public DynamicExchangeEntity listUser(@RequestBody DynamicExchangeEntity entity) {
		Map<String, Object> params = new HashMap<>();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		params.put("tenantId", tenantId);
		if (entity.getSimpleCriteria() != null) {
			params.putAll(entity.getSimpleCriteria());
		}

		// 调用服务层接口查询数据
		List<Map<String, Object>> rows = staffService.findUserList(params);
		if (rows != null && rows.size() > 0) {
			List<IDynamicEntity> entities = new ArrayList<IDynamicEntity>();
			IDynamicEntity dynamicEntity = null;
			for (Map<String, Object> map : rows) {
				dynamicEntity = new DynamicEntity();
				dynamicEntity.putAll(map);
				entities.add(dynamicEntity);
			}
			entity.setMain(entities);
		}
		return entity;
	}

	/**
	 *
	 * 修稿用户角色和更新状态信息
	 *
	 * @param user 用户对象
	 * @return 用户集合
	 */
	@RequestMapping(value = "/saverole", method = RequestMethod.POST)
	public DynamicExchangeEntity update(@RequestBody DynamicExchangeEntity condition) {
		if (condition.getMain() != null && !condition.getMain().isEmpty()) {
			List<Staff> users = new ArrayList<Staff>();
			Staff user = null;
			for (IDynamicEntity join : condition.getMain()) {
				user = new Staff();
				user.setStaffId(Integer.parseInt(join.get("staffId").toString()));
				user.setRoleName(join.get("roleName").toString());
				users.add(user);
			}
			staffService.updateRoleAndUpdated(users);
		}
		return condition;
	}

}
