/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 物料DAO
 * 
 * @author vincent.deng
 */
public interface IMaterialApplicationDao extends ITbmsMarker {

	/**
	 * 保存物料申购
	 * 
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @param branchCode 网点编码
	 * @param materialApplicationList 传递数据的entity
	 * @return DynamicExchangeEntity
	 */
	void save(IDynamicEntity iDynamicEntity);

	/**
	 * 更新物料申购
	 * 
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @param branchCode 网点编码
	 * @param materialApplicationList 传递数据的entity
	 * @return DynamicExchangeEntity
	 */
	void update(IDynamicEntity iDynamicEntity);

	/**
	 * 删除物料申购
	 * 
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @param branchCode 网点编码
	 * @param materialApplicationList 传递数据的entity
	 * @return DynamicExchangeEntity
	 */
	void delete(IDynamicEntity iDynamicEntity);

	/**
	 * 查找物料申购
	 * 
	 * @param param 参数
	 * @return List<IDynamicEntity>
	 */
	List<IDynamicEntity> find(Map<String, Object> param);

}
