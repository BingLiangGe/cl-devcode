/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.department;

/**
 * 部门service接口
 *
 * @author Terry.Zhong
 */
public interface IDepartmentService {

	/**
	 * 判断字段值是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param departmentId 部门ID，新增时填-1
	 * @param departmentCode 部门代码
	 * @param departmentName 部门名称
	 * @return 返回满足条件的记录数
	 */
	public int exists(Integer tenantId, String branchCode, Integer departmentId, String departmentCode, String departmentName);
}
