/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.department;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;

/**
 * 部门Dao接口
 *
 * @author Terry.Zhong
 */
public interface IDepartmentDao extends IPaasMarker {

	/**
	 * 判断字段值是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param departmentId 部门ID，新增时填-1
	 * @param departmentCode 部门代码
	 * @param departmentName 部门名称
	 * @return 返回受影响的行数
	 */
	public Integer findDepartmentCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "branchCode") String branchCode,
			@Param(value = "departmentId") Integer departmentId, @Param(value = "departmentCode") String departmentCode,
			@Param(value = "departmentName") String departmentName);
}
