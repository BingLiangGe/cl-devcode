/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.staff.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.staff.entity.Staff;

/**
 * 员工 service
 *
 * @author swing.luo
 */
public interface IStaffService {

	/**
	 *
	 * 根据code获取与员工
	 *
	 * @param tenantId
	 * @param staffCode
	 * @return
	 */
	public Staff findByCode(Integer tenantId, String staffCode);

	/**
	 *
	 * 根据条件查询员工列表
	 *
	 * @param model
	 * @return
	 */
	public List<Staff> findList(Staff model);

	/**
	 * 获取员工用户信息
	 * 
	 * @param params
	 * @return
	 */
	public List<Map<String, Object>> findUserList(Map<String, Object> params);

	/**
	 *
	 * 修改用户角色和用户是否可更新状态
	 *
	 * @param user
	 */
	public void updateRoleAndUpdated(List<Staff> staffs);

	/**
	 *
	 * 根据staffId获取与员工
	 *
	 * @param tenantId
	 * @param staffId
	 * @return
	 */
	public Staff findById(Integer tenantId, Integer staffId);
}
