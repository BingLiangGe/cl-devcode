/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.warehouse.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseType;

/**
 *
 * 库位类型Dao
 *
 * @author gavinzhou
 */
public interface IWarehouseTypeDao extends IWbmsMarker {
	/**
	 *
	 * 根据租户id查找库位类型集
	 *
	 * @param tenantId 租户id
	 * @return
	 */
	List<WarehouseType> findWarehouseTypeByTenantId(@Param("tenantId") Integer tenantId);
}