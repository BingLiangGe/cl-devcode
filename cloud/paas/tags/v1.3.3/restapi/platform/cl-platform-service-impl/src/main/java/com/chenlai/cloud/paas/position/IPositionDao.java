/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.position;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;

/**
 * 职位Dao接口
 *
 * @author Terry.Zhong
 */
public interface IPositionDao extends IPaasMarker {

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
	public Integer findPositionCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "branchCode") String branchCode,
			@Param(value = "positionId") Integer positionId, @Param(value = "positionCode") String positionCode,
			@Param(value = "positionName") String positionName, @Param(value = "deptId") Integer deptId);
}
