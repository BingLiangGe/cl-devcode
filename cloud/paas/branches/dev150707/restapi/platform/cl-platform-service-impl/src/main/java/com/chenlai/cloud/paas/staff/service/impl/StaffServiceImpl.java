/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.staff.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.staff.dao.IStaffDao;
import com.chenlai.cloud.paas.staff.entity.Staff;
import com.chenlai.cloud.paas.staff.service.IStaffService;

/**
 * 员工 service实现类
 * 
 * @author swing.luo
 */
@Service("staffService")
public class StaffServiceImpl implements IStaffService {

	@Autowired
	private IStaffDao staffDao;

	@Override
	public Staff findByCode(Integer tenantId, String staffCode) {
		return staffDao.findByCode(tenantId, staffCode);
	}

	@Override
	public List<Staff> findList(Staff model) {
		return staffDao.findList(model);
	}

	@Override
	public List<Map<String, Object>> findUserList(Map<String, Object> params) {
		return staffDao.findUserList(params);
	}

	@Override
	public void updateRoleAndUpdated(List<Staff> staffs) {
		if (staffs == null || staffs.isEmpty()) {
			return;
		}
		for (Staff staff : staffs) {
			staffDao.updateRoleAndUpdated(staff);
		}
	}

	@Override
	public Staff findById(Integer tenantId, Integer staffId) {
		return staffDao.findById(tenantId, staffId);
	}
}
