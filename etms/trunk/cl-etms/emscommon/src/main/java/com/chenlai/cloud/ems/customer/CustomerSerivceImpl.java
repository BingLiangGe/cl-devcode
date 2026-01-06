/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.customer;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.util.ParamUtils;

/**
 * 客户管理接口实现
 * 
 * @auther infi.wang
 */
@Service("customerService")
public class CustomerSerivceImpl implements ICustomerService {

	@Autowired
	private ICustomerDao customerDao;

	public List<Customer> getCustomersByWhere(Customer customer) {
		customer.setCustomerCode(ParamUtils.replaceSQLParam(customer.getCustomerCode()));
		customer.setTenantName(ParamUtils.replaceSQLParam(customer.getTenantName()));
		return customerDao.getCustomersByWhere(customer);
	}

	public List<Customer> getCustomerUpdateRecords(Integer tenantId, Date synTime, String siteCode) {
		return customerDao.getCustomerUpdateRecords(tenantId, synTime, siteCode);
	}
}
