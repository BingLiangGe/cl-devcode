/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.customer.dao;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.tms.ITbmsMarker;
import com.chenlai.cloud.tms.customer.entity.Customer;

/**
 *
 * @author jerry.chen
 */
public interface ICustomerDao extends ITbmsMarker {

	public List<Customer> find(Customer customer);

	public List<Customer> findCustomers(SessionUser user);
}
