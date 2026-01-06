/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service.cachedatafinder;

import java.util.ArrayList;
import java.util.List;

import com.chenlai.cloud.paas.bizcache.entity.CacheConfig;
import com.chenlai.cloud.paas.bizcache.service.ICacheDataFinder;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.cache.RedisCacheLoaderWrapper;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 缺省的查询缓存数据方法
 *
 * @author Tony.Tong
 */
public class DefaultCacheDataFinder implements ICacheDataFinder {

	@Override
	public List<? extends IDynamicEntity> findCacheData(Integer tenantId, String boCode, String branchCode, List<CacheConfig> cacheConfigs,
			IDynamicEntityService dynamicEntityService) {
		// 动态缓存数据
		List<? extends IDynamicEntity> cacheData = null;

		// 包含的字段属性列表
		List<String> includeFieldsList = null;

		// 排除的字段属性列表
		List<String> excludeFieldsList = null;

		// 包含及排除字段集
		String includeFields = null;
		String excludeFields = null;
		Integer dataRange = 0;
		String productCode = null;

		// 查找包含及排除字段
		for (CacheConfig config : cacheConfigs) {
			if (boCode.equals(config.getBoCode())) {
				includeFields = config.getIncludeFields();
				excludeFields = config.getExcludeFields();
				dataRange = config.getDataRange();
				productCode = config.getProductCode();
				break;
			}
		}

		// 拆分需要包含的字段属性列表
		if (includeFields != null && includeFields.length() > 0) {
			includeFieldsList = new ArrayList<String>();
			String[] arrays = includeFields.split(",");
			for (String string : arrays) {
				includeFieldsList.add(string);
			}
		}

		// 拆分需要排除的字段属性列表
		if (excludeFields != null && excludeFields.length() > 0) {
			excludeFieldsList = new ArrayList<String>();
			String[] arrays = excludeFields.split(",");
			for (String string : arrays) {
				excludeFieldsList.add(string);
			}
		}

		// 调用缓存查询数据
		if (branchCode != null && dataRange == 1) {
			cacheData = RedisCacheLoaderWrapper.get(productCode, tenantId, boCode, branchCode);
		} else {
			cacheData = RedisCacheLoaderWrapper.get(productCode, tenantId, boCode);
		}

		return this.filter(productCode, tenantId, boCode, cacheData, includeFieldsList, excludeFieldsList);
	}

	/**
	 * 将数据集按包含字段、排除字段进行重新过滤
	 *
	 * @param productCode 产品编码
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param cacheData 数据
	 * @param includeFieldsList 包含字段列表
	 * @param excludeFieldsList 排除字段列表
	 * @return
	 */
	private List<? extends IDynamicEntity> filter(String productCode, Integer tenantId, String boCode, List<? extends IDynamicEntity> cacheData,
			List<String> includeFieldsList, List<String> excludeFieldsList) {
		if (cacheData == null || cacheData.isEmpty()) {
			// 发送消息通知相应组件更新缓存
			RedisCacheLoaderWrapper.send(productCode, tenantId, boCode);

			return cacheData;
		}

		if (includeFieldsList != null && !includeFieldsList.isEmpty()) {
			List<IDynamicEntity> data = new ArrayList<IDynamicEntity>();
			IDynamicEntity entity = null;
			for (IDynamicEntity dynamicEntity : cacheData) {
				entity = new DynamicEntity();
				for (String string : includeFieldsList) {
					entity.put(string, dynamicEntity.get(string));
				}
				data.add(entity);
			}
			return data;
		}

		if (excludeFieldsList != null && !excludeFieldsList.isEmpty()) {
			for (IDynamicEntity entity : cacheData) {
				for (String string : excludeFieldsList) {
					entity.remove(string);
				}
			}
		}

		return cacheData;
	}
}
