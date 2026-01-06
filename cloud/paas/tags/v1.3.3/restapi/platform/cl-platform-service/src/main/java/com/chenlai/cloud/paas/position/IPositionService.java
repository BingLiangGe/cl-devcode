/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.position;

/**
 * 职位service接口
 *
 * @author Terry.Zhong
 */
public interface IPositionService {

	/**
	 * 判断字段值是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param positionId 职位ID，新增时填-1
	 * @param positionCode 职位代码
	 * @param positionName 职位名称
	 * @param deptId 部门ID，为空时填-1
	 * @return 返回满足条件的记录数
	 */
	public int exists(Integer tenantId, String branchCode, Integer positionId, String positionCode, String positionName, Integer deptId);
	
}
