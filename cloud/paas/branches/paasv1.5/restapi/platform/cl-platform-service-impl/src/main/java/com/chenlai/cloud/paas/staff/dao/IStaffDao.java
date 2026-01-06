/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.staff.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.staff.entity.Staff;

/**
 * 员工Dao
 *
 * @author swing.luo
 */
public interface IStaffDao extends IPaasMarker {
	/**
	 *
	 * 根据code获取与员工信息
	 *
	 * @param tenantId
	 * @param staffCode
	 * @return
	 */
	public Staff findByCode(@Param("tenantId") Integer tenantId, @Param("staffCode") String staffCode);

	/**
	 *
	 * 根据staffId查询员工信息
	 *
	 * @param tenantId
	 * @param staffId
	 * @return
	 */
	public Staff findById(@Param("tenantId") Integer tenantId, @Param("staffId") Integer staffId);

	/**
	 *
	 * 根据条件查询员工列表
	 *
	 * @param model
	 * @return
	 */
	public List<Staff> findList(Staff model);

	/**
	 *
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
	 * @param staff
	 */
	public void updateRoleAndUpdated(Staff staff);
}
