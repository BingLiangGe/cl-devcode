/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.customer;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.entity.StaticExchangeEntity;
import com.chenlai.cloud.ems.util.CacheUtils;

/**
 * 用户管理控制器
 * 
 * @author infi.wang
 */
@RestController
public class CustomerController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private ICustomerService customerService;

	/**
	 * 
	 * 根据查询条件获取客户列表.
	 *
	 * @param condition 查询条件
	 * @return 客户信息表
	 */
	@RequestMapping(value = "/customer/getcustomers", method = RequestMethod.POST)
	public StaticExchangeEntity<Customer> getCustomersByWhere(@RequestBody StaticExchangeEntity<Customer> condition, HttpServletRequest request) {
		if (log.isInfoEnabled()) {
			log.info("根据查询条件获取客户列表参数:customer:" + condition.toString());
		}

		Customer customer = new Customer();
		customer.setTenantId(CacheUtils.getTenantId(request));
		if (condition != null && condition.getSimpleCriteria() != null) {
			customer.setCustomerCode((String) condition.getSimpleCriteria().get("customerCode"));
			customer.setTenantName((String) condition.getSimpleCriteria().get("tenantName"));
		}
		List<Customer> rows = customerService.getCustomersByWhere(customer);
		StaticExchangeEntity<Customer> customers = new StaticExchangeEntity<Customer>();
		customers.setMain(rows);
		return customers;
	}
}
