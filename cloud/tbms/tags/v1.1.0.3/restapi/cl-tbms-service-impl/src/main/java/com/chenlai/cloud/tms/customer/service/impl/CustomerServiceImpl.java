/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.customer.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.tms.customer.dao.ICustomerDao;
import com.chenlai.cloud.tms.customer.entity.Customer;
import com.chenlai.cloud.tms.customer.service.ICustomerService;

/**
 * 客户资料实现类
 * 
 * @author jerry.chen
 */
@Service("customerService")
public class CustomerServiceImpl implements ICustomerService {

	@Autowired
	private ICustomerDao customerDao;

	@Override
	public List<Customer> find(Customer customer) {
		return customerDao.find(customer);
	}

	@Override
	public List<Customer> findCustomers(SessionUser user) {
		return customerDao.findCustomers(user);
	}

}
