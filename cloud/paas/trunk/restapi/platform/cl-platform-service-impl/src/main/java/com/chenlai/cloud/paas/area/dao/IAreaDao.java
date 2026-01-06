/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.area.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.area.entity.Area;

/**
 * 
 * 省市数据dao接口
 * 
 * @author gavinzhou
 * @version 1.0.0
 * @date：2015年9月1日-下午4:57:43
 */
public interface IAreaDao extends IPaasMarker {
	/**
	 * 
	 * 根据租户ID获取省、市信息
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月1日-下午4:59:03
	 * @param tenantId 租户ID
	 * @return List<Area>
	 * @exception
	 */
	public List<Area> findAreaByTenantId(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 根据省份code获取城市信息
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月1日-下午5:18:57
	 * @param tenantId 租户ID
	 * @return List<Area>
	 * @exception
	 */
	public List<Area> findCityByTenantId(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 查询省份区域
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Area> findProvince(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 查询城市区域
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Area> findCity(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 查询县区
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Area> findDistrict(@Param("tenantId") Integer tenantId);
}
