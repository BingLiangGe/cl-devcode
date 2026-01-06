/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.vehiclesupplier;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 车辆供应商服务接口实现类
 * 
 * @author summer.wu
 */

@Service("IVehiclesupplierService")
public class VehiclesupplierServiceImpl implements IVehiclesupplierService {

	@Autowired
	private IVehiclesupplierDao vehiclesupplierDao;

	@Override
	public List<Vehiclesupplier> getVehiclesupplieList(String branchCode, int tenantId) {
		return vehiclesupplierDao.getVehiclesupplieList(branchCode, tenantId);
	}
}
