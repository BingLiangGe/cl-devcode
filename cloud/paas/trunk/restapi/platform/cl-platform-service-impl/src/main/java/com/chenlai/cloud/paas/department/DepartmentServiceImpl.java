/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.department;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 部门service实现
 * 
 * @author Terry.Zhong
 */
@Service("departmentService")
public class DepartmentServiceImpl implements IDepartmentService {
	@Autowired
	private IDepartmentDao departmentDao;

	@Override
	public int exists(Integer tenantId, String branchCode, Integer departmentId, String departmentCode, String departmentName) {
		return departmentDao.findDepartmentCount(tenantId, branchCode, departmentId, departmentCode, departmentName);
	}
}
