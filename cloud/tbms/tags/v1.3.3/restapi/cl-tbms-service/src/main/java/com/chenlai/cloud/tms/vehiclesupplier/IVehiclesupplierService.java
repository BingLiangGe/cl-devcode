/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.vehiclesupplier;

import java.util.List;

/**
 * 车辆供应商服务接口
 *
 * @author summer.wu
 */
public interface IVehiclesupplierService {

	/**
	 * 根据租户ID和网点编号查询车辆供应商
	 *
	 * @param branchCode
	 * @param tenantId
	 * @return List<Vehiclesupplier>
	 */
	public List<Vehiclesupplier> getVehiclesupplieList(String branchCode, int tenantId);
}
