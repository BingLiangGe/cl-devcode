/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.customer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.session.UserSession;

/**
 * 客户service实现
 *
 * @author Terry.Zhong
 */
@Service("customerService")
public class CustomerServiceImpl implements ICustomerService {
	@Autowired
	private ICustomerDao customerDao;

	@Override
	public int exists(Integer tenantId, String branchCode, Integer customerId, String customerCode) {
		return customerDao.findCustomerCount(tenantId, branchCode, customerId, customerCode);
	}

	@Override
	public List<Customer> find(Customer customer) {
		return customerDao.find(customer);
	}

	@Override
	public List<Customer> findCustomers(UserSession user) {
		return customerDao.findCustomers(user);
	}
}
