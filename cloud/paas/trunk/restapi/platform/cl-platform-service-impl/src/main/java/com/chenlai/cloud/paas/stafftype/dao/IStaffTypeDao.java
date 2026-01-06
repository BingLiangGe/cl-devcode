/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.stafftype.dao;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;

/**
 * 员工类型Dao
 *
 * @author wolf.lang
 */
public interface IStaffTypeDao extends IPaasMarker {

	int exist(@Param("tenantId") Integer tenantId, @Param("staffTypeId") Integer staffTypeId, @Param("staffTypeCode") String staffTypeCode,
			@Param("staffTypeName") String staffTypeName);
}
