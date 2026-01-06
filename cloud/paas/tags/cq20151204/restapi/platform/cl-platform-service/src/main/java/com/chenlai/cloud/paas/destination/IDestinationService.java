/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.destination;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;

/**
 * TODO
 *
 * @author Summer.Wu
 */
public interface IDestinationService {

	/**
	 * 根据目的地名称查找网点编号
	 *
	 * @param destinantionCodes 目的地编号集合
	 * @param tenantId 租户ID
	 * @return List<String> 返回网点编号集合
	 */
	public List<String> findBranchCodeByDestinantionCodes(List<String> destinantionCodes, Integer tenantId);

	/**
	 * 通过租户ID查找目的地
	 *
	 * @param tenantId -租户ID
	 * @return
	 */
	public List<Destination> findDestinationByTenantId(Integer tenantId);

	/**
	 * 保存目的地
	 *
	 * @param tenantId -租户ID
	 * @param entities -静态实体
	 */
	public void save(Integer tenantId, StaticExchangeEntity<Destination> entities);

	/**
	 * 查询目的地
	 *
	 * @param destination -目的地对象
	 * @return
	 */
	public List<Destination> findDestinationByEntity(Destination destination);

}
