/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.cache.RedisCacheLoaderWrapper;

/**
 * 将动态实体类拆分出来并按租户ID存入redis缓存中
 * 
 * @author Terry.Zhong
 */
public class DynamicEntitySplitter {
	/**
	 * 将表数据按租户隔离并存入redis缓存中
	 *
	 * @param productCode 产品编码
	 * @param bocode 业务对象编码
	 * @param entities 表数据集
	 */
	public static void split(String productCode, String bocode, List<IDynamicEntity> entities) {
		if (entities == null || entities.isEmpty()) {
			return;
		}

		// 键为租户ID, 值为租户的数据
		Map<Integer, List<IDynamicEntity>> map = new HashMap<Integer, List<IDynamicEntity>>();
		List<IDynamicEntity> values = null;
		Integer tenantId = null;

		// 遍历列表数据
		for (IDynamicEntity entity : entities) {
			tenantId = entity.getValue("tenantId");
			if (tenantId == null) {
				// 租户级别的数据直接写入缓存中
				RedisCacheLoaderWrapper.put(productCode, -1, bocode, entities);
				break;
			}

			values = map.get(tenantId);
			if (values == null) {
				values = new ArrayList<IDynamicEntity>();
				map.put(tenantId, values);
			}
			values.add(entity);
		}

		if (!map.isEmpty()) {
			// 遍历map对象，把各租户数据写入缓存中
			for (Map.Entry<Integer, List<IDynamicEntity>> entry : map.entrySet()) {
				RedisCacheLoaderWrapper.put(productCode, entry.getKey(), bocode, entry.getValue());
			}
		}
	}
}
