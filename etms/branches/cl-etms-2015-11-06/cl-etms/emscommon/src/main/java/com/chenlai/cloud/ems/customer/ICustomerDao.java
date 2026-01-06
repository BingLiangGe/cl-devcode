/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.customer;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 客户管理mapper
 * 
 * @auther infi.wang
 */
public interface ICustomerDao extends IMybatisDao {
	/**
	 * 
	 * 根据查询条件获取客户列表
	 *
	 * @param customer
	 *            查询条件
	 * @return 客户列表
	 */
	public List<Customer> getCustomersByWhere(Customer customer);
	
	/**
	 * 
	 * 根据租户ID查询客户.
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Customer> getCustomersByTenantId(@Param("tenantId")Integer tenantId);
}
