/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.basicdata;

/**
 * EMS常量接口
 * 
 * @author gavinzhou
 */
public interface ConstantEMS {
	/**
	 * 增量获取客户信息存储过程名称
	 */
	public static final String CUST_STORED_PROCEDURE_NAME = "GPRS_GetCustDataStatus";

	/**
	 * 增量获取目的地信息存储过程名称
	 */
	public static final String DEST_STORED_PROCEDURE_NAME = "GPRS_GetRegionStatus";

	/**
	 * 增量获取区域信息存储过程名称
	 */
	public static final String AREA_STORED_PROCEDURE_NAME = "GPRS_GetAreaStatus";
}
