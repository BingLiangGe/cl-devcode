/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.vehiclesupplier;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 车辆供应商DAO
 *
 * @author summer.wu
 */
public interface IVehiclesupplierDao extends ITbmsMarker {

	/**
	 * 查询所有车辆供应商
	 *
	 * @param branchCode tenantId
	 * @return List<Vehiclesupplier>
	 */
	public List<Vehiclesupplier> getVehiclesupplieList(@Param("branchCode") String branchCode, @Param("tenantId") int tenantId);

}
