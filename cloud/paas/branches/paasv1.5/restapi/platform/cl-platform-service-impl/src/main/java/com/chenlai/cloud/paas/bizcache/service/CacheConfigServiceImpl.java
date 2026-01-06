/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizcache.dao.ICacheConfigDao;
import com.chenlai.cloud.paas.bizcache.dao.IChangeVersionDao;
import com.chenlai.cloud.paas.bizcache.entity.CacheConfig;
import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;

/**
 * 配置缓存表bo_cacheconfig的Service接口实现
 *
 * @auther Terry.Zhong
 */
@Service("CacheConfigService")
public class CacheConfigServiceImpl implements ICacheConfigService {
	@Autowired
	private ICacheConfigDao cacheConfigDao;

	@Autowired
	private IChangeVersionDao changeVersionDao;

	/**
	 * 变更记录的初始版本号
	 */
	@Override
	public boolean insert(CacheConfig cacheConfig) {
		int count = cacheConfigDao.insertCacheConfig(cacheConfig);
		return count == 0 ? false : true;
	}

	@Override
	public boolean update(CacheConfig cacheConfig) {
		int count = cacheConfigDao.updateCacheConfig(cacheConfig);
		return count == 0 ? false : true;
	}

	@Override
	public boolean delete(String productCode, String boCode, String location) {
		int count = cacheConfigDao.deleteCacheConfig(productCode, boCode, location);
		return count == 0 ? false : true;
	}

	@Override
	public boolean save(List<CacheConfig> list) {
		// 变更数据集为空，直接返回失败
		if (list == null || list.size() == 0) {
			return false;
		}

		// 新增、修改及删除的数据分离
		List<CacheConfig> insertList = ChangedEntitySplitter.getInsertedEntity(list);
		List<CacheConfig> updateList = ChangedEntitySplitter.getUpdatedEntity(list);
		List<CacheConfig> deleteList = ChangedEntitySplitter.getDeletedEntity(list);

		// 删除
		for (CacheConfig cacheCfg : deleteList) {
			delete(cacheCfg.getProductCode(), cacheCfg.getBoCode(), cacheCfg.getLocation());
		}

		// 更新
		for (CacheConfig cacheCfg : updateList) {
			update(cacheCfg);
		}

		// 新增
		for (CacheConfig cacheCfg : insertList) {
			if (!exists(cacheCfg.getProductCode(), cacheCfg.getBoCode(), cacheCfg.getLocation())) {
				insert(cacheCfg);
			}
		}

		return true;
	}

	@Override
	public boolean exists(String productCode, String boCode, String location) {
		int count = cacheConfigDao.findCacheConfigCountByKey(productCode, boCode, location);
		return count == 0 ? false : true;
	}

	@Override
	public boolean exists(String boCode) {
		int count = cacheConfigDao.exists(boCode);
		return count == 0 ? false : true;
	}

	@Override
	public List<CacheConfig> find(CacheConfig cacheConfig) {
		return cacheConfigDao.findCacheConfig(cacheConfig);
	}

	@Override
	public List<CacheConfig> findList(CacheConfig cacheConfig) {
		return cacheConfigDao.findCacheConfigList(cacheConfig);
	}
}