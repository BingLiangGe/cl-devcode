/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 物料DAO
 * 
 * @author vincent.deng
 */
public interface IMaterialApplicationDao extends IMaterialMarker {

	/**
	 * 保存物料申购
	 * 
	 * @param insertList 租户ID
	 */
	void save(@Param("datas") List<IDynamicEntity> datas);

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

	/**
	 * 插入物料申购
	 * 
	 * @param insertList 租户ID
	 */
	void insert(IDynamicEntity datas);

}
