/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.customer;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;

/**
 * 客户类型Dao接口
 *
 * @author Terry.Zhong
 */
public interface ICustomerTypeDao extends IPaasMarker {

	/**
	 * 判断字段值是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param customerTypeId 客户类型ID，新增时填-1
	 * @param customerTypeCode 客户类型编码
	 * @return 返回满足条件的记录数
	 */
	public Integer findCustomerTypeCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "branchCode") String branchCode,
			@Param(value = "customerTypeId") Integer customerTypeId, @Param(value = "customerTypeCode") String customerTypeCode);
}
