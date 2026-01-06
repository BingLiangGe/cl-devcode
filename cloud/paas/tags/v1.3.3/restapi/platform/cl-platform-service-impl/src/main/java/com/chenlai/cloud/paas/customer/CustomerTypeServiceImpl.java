/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 客户类型service实现
 *
 * @author Terry.Zhong
 */
@Service("customerTypeService")
public class CustomerTypeServiceImpl implements ICustomerTypeService {
	@Autowired
	private ICustomerTypeDao customerTypeDao;

	@Override
	public int exists(Integer tenantId, String branchCode, Integer customerTypeId, String customerTypeCode) {

		return customerTypeDao.findCustomerTypeCount(tenantId, branchCode, customerTypeId, customerTypeCode);
	}
}
