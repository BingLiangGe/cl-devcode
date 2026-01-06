/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service;

import java.util.List;

import com.chenlai.cloud.paas.bizcache.entity.CacheConfig;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 查找缓存数据
 *
 * @author Tony.Tong
 */
public interface ICacheDataFinder {

	/**
	 * 查找指定的业务对象数据用于缓存.
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param branchCode 网点编码
	 * @param cacheConfigs 缓存配置列表
	 * @param dynamicEntityService 动态Service实例对象
	 *
	 * @return 业务对象数据
	 */
	List<? extends IDynamicEntity> findCacheData(Integer tenantId, String boCode, String branchCode, List<CacheConfig> cacheConfigs,
			IDynamicEntityService dynamicEntityService);
}
