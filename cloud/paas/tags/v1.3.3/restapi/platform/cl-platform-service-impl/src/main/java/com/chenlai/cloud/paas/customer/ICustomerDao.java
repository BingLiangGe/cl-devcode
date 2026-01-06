/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.customer;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.common.session.UserSession;

/**
 * 客户Dao接口
 *
 * @author Terry.Zhong
 */
public interface ICustomerDao extends IPaasMarker {

	/**
	 * 判断字段值是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param customerId 客户ID，新增时填-1
	 * @param customerCode 客户代码
	 * @return 返回满足条件的记录数
	 */
	public Integer findCustomerCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "branchCode") String branchCode,
			@Param(value = "customerId") Integer customerId, @Param(value = "customerCode") String customerCode);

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
	public List<Customer> findCustomers(UserSession user);
}
