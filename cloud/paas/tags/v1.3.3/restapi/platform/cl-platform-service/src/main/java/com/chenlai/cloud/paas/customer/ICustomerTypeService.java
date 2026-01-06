/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.customer;

/**
 * 客户类型service接口
 *
 * @author Terry.Zhong
 */
public interface ICustomerTypeService {

	/**
	 * 判断字段值是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param customerTypeId 客户类型ID，新增时填-1
	 * @param customerTypeCode 客户类型代码
	 * @return 返回满足条件的记录数
	 */
	public int exists(Integer tenantId, String branchCode, Integer customerTypeId, String customerTypeCode);
}
