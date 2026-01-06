/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.staff.entity.Staff;
import com.chenlai.cloud.paas.staff.service.IStaffService;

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

	/**
	 * 
	 * 用户信息查询，关联了公司表、网点表（一对一关系表查询）
	 *
	 * @param user 用户对象
	 * @return 用户集合
	 */
	@RequestMapping(value = "/datalist")
	public StaticExchangeEntity<Staff> getUserPagerByWhere(@RequestBody StaticExchangeEntity<Staff> condition, HttpServletRequest request) {
		Staff model = new Staff();
		model.setTenantId(RedisCacheUtils.getUser(request).getTenantId());// 加权限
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
	 * 
	 * 修稿用户角色和更新状态信息
	 *
	 * @param user 用户对象
	 * @return 用户集合
	 */
	@RequestMapping(value = "/saverole", method = RequestMethod.POST)
	public StaticExchangeEntity<Staff> update(@RequestBody StaticExchangeEntity<Staff> condition, HttpServletRequest request) {
		if (condition.getMain() != null && !condition.getMain().isEmpty()) {
			List<Staff> users = new ArrayList<Staff>();
			Staff user = null;
			for (Staff join : condition.getMain()) {
				user = new Staff();
				user.setStaffId(join.getStaffId());
				user.setRoleName(join.getRoleName());
				user.setUpdated(join.getUpdated());
				users.add(user);
			}
			staffService.updateRoleAndUpdated(users);
		}
		return condition;
	}
}
