/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.proceduresfee.service;

/**
 * 手续费计算Service
 *
 * @author lance.lin
 */
public interface IProceduresFeeService {

	/**
	 * 
	 * 根据费用编号查询手续费
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号(一般为账务中心网点)
	 * @param feeCode 费用编号('CL4':'保费','CL5':'到付手续费','CL6':'货款手续费')
	 * @param value 要计算的值（计算公式：value*费率）
	 * @return 计算结果（只保留二位小数）
	 */
	public double findFeeByFeeCode(Integer tenantId, String branchCode, String feeCode, double value);
}
