/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.data;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import com.chenlai.cloud.paas.bizcache.entity.CacheConfig;
import com.chenlai.cloud.paas.bizcache.service.ICacheConfigService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntitySplitter;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 初始化PAAS的缓存数据
 * 
 * @author Terry.Zhong
 *
 */
public class PAASRedisCacheInitializerBean implements InitializingBean {

	/**
	 * PAAS产品编码
	 */
	private static final String PAAS_PRODUCTCODE = "PAAS";

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private ICacheConfigService cacheConfigService;

	@Override
	public void afterPropertiesSet() throws Exception {
		// 取得当前产品缓存的业务对象列表
		CacheConfig cacheConfig = new CacheConfig();
		cacheConfig.setProductCode(PAAS_PRODUCTCODE);
		List<CacheConfig> cacheConfigs = cacheConfigService.find(cacheConfig);
		if (cacheConfigs == null || cacheConfigs.isEmpty()) {
			return;
		}

		// 遍历结果集，查询
		String bocode = null;
		List<String> list = new ArrayList<String>();
		for (CacheConfig entity : cacheConfigs) {
			bocode = entity.getBoCode();
			if (list.contains(bocode)) {
				continue;
			}

			// 查询业务对象的数据
			List<IDynamicEntity> entities = dynamicEntityService.find(bocode);

			// 把数据按租户进行分隔
			DynamicEntitySplitter.split(PAAS_PRODUCTCODE, bocode, entities);

			// 为避免同一业务对象被多次查询
			list.add(bocode);
		}
	}
}
