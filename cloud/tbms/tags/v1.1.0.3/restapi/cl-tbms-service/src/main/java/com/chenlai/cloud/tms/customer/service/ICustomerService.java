/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.customer.service;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.tms.customer.entity.Customer;

/**
 * TODO
 *
 * @auther jerry.chen
 */
public interface ICustomerService {

	/**
	 * 通过客户的租户id，返回客户的List
	 *
	 * @param customer 当前操作的客户
	 * @return
	 */
	public List<Customer> find(Customer customer);

	/**
	 * 根据当前登录用户(租户id,网点号)，返回客户List
	 *
	 * @param user 当前登录用户
	 * @return
	 */
	public List<Customer> findCustomers(SessionUser user);
}
