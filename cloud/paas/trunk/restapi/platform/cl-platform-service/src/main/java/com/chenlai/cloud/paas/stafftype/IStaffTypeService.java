/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.stafftype;

/**
 * 员工类型 service
 *
 * @author wolf.lang
 */
public interface IStaffTypeService {

	int exist(Integer tenantId, Integer staffTypeId, String staffTypeCode, String staffTypeName);

}
