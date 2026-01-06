/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 物料申购接口
 * 
 * @author vincent.deng
 */
public interface IMaterialApplicationService {

	/**
	 * 保存物料申购 （包含：新增，修改，删除）
	 * 
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @param branchCode 网点编码
	 * @param materialApplicationList 传递数据的entity
	 * @return DynamicExchangeEntity
	 */
	boolean saveMaterialApplication(Integer tenantId, Integer userId, String branchCode, DynamicExchangeEntity entity);

	/**
	 * 查找物料申购
	 * 
	 * @param param
	 * @return List<IDynamicEntity>
	 */
	List<IDynamicEntity> find(Map<String, Object> param);

}
