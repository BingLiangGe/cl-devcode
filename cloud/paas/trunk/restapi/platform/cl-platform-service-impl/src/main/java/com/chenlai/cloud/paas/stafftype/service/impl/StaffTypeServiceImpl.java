/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.stafftype.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.stafftype.IStaffTypeService;
import com.chenlai.cloud.paas.stafftype.dao.IStaffTypeDao;

/**
 * 员工类型 service实现类
 * 
 * @author wolf.lang
 */
@Service("staffTypeService")
public class StaffTypeServiceImpl implements IStaffTypeService {

	@Autowired
	private IStaffTypeDao staffTypeDao;

	@Override
	public int exist(Integer tenantId, Integer staffTypeId, String staffTypeCode, String staffTypeName) {
		return staffTypeDao.exist(tenantId, staffTypeId, staffTypeCode, staffTypeName);
	}
}
