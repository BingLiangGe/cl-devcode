/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.area.service;

import java.util.List;

import com.chenlai.cloud.paas.area.entity.Area;

/**
 * 
 * 省市数据服务接口
 * 
 * @author gavinzhou
 * @version 1.0.0
 * @date：2015年9月1日-下午4:45:37
 */
public interface IAreaService {
	/**
	 * 
	 * 根据租户ID获取省市信息
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月1日-下午4:46:48
	 * @param tenantId 租户ID
	 * @return List<Area>
	 * @exception
	 */
	public List<Area> findAreaByTenantId(Integer tenantId);

	/**
	 * 
	 * 查询省份区域
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Area> findProvince(Integer tenantId);

	/**
	 * 
	 * 查询城市区域
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Area> findCity(Integer tenantId);

	/**
	 * 
	 * 查询县区
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Area> findDistrict(Integer tenantId);
}
