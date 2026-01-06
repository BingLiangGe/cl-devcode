/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.customer;

import java.util.List;

/**
 * 客户管理接口
 * 
 * @auther infi.wang
 */
public interface ICustomerService {
	/**
	 * 
	 * 根据查询条件获取客户列表
	 *
	 * @param customer
	 *            查询条件
	 * @return 客户列表
	 */
	public List<Customer> getCustomersByWhere(Customer customer);
}
