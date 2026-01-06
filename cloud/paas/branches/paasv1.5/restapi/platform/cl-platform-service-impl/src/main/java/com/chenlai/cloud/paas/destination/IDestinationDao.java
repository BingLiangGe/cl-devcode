/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.destination;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;

/**
 * 目的地DAO
 *
 * @author Summer.Wu
 */
public interface IDestinationDao extends IPaasMarker {

	/**
	 * 根据目的地名称查找网点编号
	 *
	 * @param destinantionCodes 目的地编号集合
	 * @param tenantId 租户ID
	 * @return List<String> 返回网点编号集合
	 */
	public List<String> findDestinationByDestinantionCodes(@Param("destinantionCodes") List<String> destinantionCodes,
			@Param("tenantId") Integer tenantId);

	/**
	 * 通过租户ID查找目的地
	 *
	 * @param tenantId -租户ID
	 * @return
	 */
	public List<Destination> findDestinationByTenantId(@Param("tenantId") Integer tenantId);

	/**
	 * 新增
	 *
	 * @param destination -目的地对象
	 */
	public void insert(Destination destination);

	/**
	 * 修改
	 *
	 * @param destination -目的地对象
	 */
	public void update(Destination destination);

	/**
	 * 删除
	 *
	 * @param destinationCode -目的地编码
	 */
	public void deleteByDestinationCode(@Param("destinationCode") String destinationCode, @Param("tenantId") Integer tenantId);

	/**
	 * 查询目的地
	 *
	 * @param destination -目的地对象
	 * @return
	 */
	public List<Destination> findDestinationByEntity(Destination destination);

	/**
	 * 验证目的地编号
	 *
	 * @param destination-目的地对象
	 * @return
	 */
	public List<String> validateDestinationCode(Destination destination);

	/**
	 * 验证目的地名称
	 *
	 * @param destination-目的地对象
	 * @return
	 */
	public List<String> validateDestinationName(Destination destination);

	/**
	 * 查询所有城市
	 *
	 * @param citys 城市的areaCode集合
	 * @return
	 */
	public List<Map<String, Object>> findCitysByCodes(@Param("citys") Set<String> citys, @Param("tenantId") Integer tenantId);

	/**
	 * 查询所有省
	 *
	 * @param provinces 省的areaCode集合
	 * @return
	 */
	public List<Map<String, Object>> findProvincesByCodes(@Param("provinces") Set<String> provinces, @Param("tenantId") Integer tenantId);
}
