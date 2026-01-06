/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service.cachedatafinder;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import com.chenlai.cloud.paas.bizcache.entity.CacheConfig;
import com.chenlai.cloud.paas.bizcache.service.ICacheDataFinder;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 缺省的查询缓存数据方法
 *
 * @author Tony.Tong
 */
public class DefaultCacheDataFinder implements ICacheDataFinder {

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public List<IDynamicEntity> findCacheData(Integer tenantId, String boCode, String branchCode, List<CacheConfig> cacheConfigs,
			IDynamicEntityService dynamicEntityService) {
		// 动态缓存数据
		List<IDynamicEntity> cacheData = null;

		// 包含的字段属性列表
		List<String> includeFieldsList = null;

		// 排除的字段属性列表
		List<String> excludeFieldsList = null;
		try {
			// 包含及排除字段集
			String includeFields = null;
			String excludeFields = null;
			Integer dataRange = 0;

			// 查找包含及排除字段
			for (CacheConfig config : cacheConfigs) {
				if (boCode.equals(config.getBoCode())) {
					includeFields = config.getIncludeFields();
					excludeFields = config.getExcludeFields();
					dataRange = config.getDataRange();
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

			// 调用动态接口查询数据
			if (branchCode != null && dataRange == 1) {
				Map<String, Object> paramsMap = new HashMap<String, Object>();
				paramsMap.put("branchCode", branchCode);

				cacheData = dynamicEntityService.find(tenantId, boCode, paramsMap, false, includeFieldsList, excludeFieldsList);
			} else {
				cacheData = dynamicEntityService.find(tenantId, boCode, includeFieldsList, excludeFieldsList);
			}
		} catch (SQLException e) {
			throw new CLException(e);
		}

		return cacheData;
	}
}
