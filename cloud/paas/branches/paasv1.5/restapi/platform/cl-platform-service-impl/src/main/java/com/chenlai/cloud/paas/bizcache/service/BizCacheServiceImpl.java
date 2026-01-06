/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.paas.bizcache.entity.CacheConfig;
import com.chenlai.cloud.paas.bizcache.entity.ChangeVersion;
import com.chenlai.cloud.paas.bizcache.entity.ChangeVersionAndData;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 业务数据缓存服务类
 *
 * @author Tony.Tong
 */
@Service("bizCacheService")
public class BizCacheServiceImpl implements IBizCacheService {
	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IChangeVersionService changeVersionService;

	@Autowired
	private ICacheConfigService cacheConfigService;

	@Autowired
	@Qualifier("stringRedisTemplate")
	private RedisTemplate<String, Object> redisTemplate;

	@Override
	public List<ChangeVersionAndData> findCachedData(int tenantId, String productCode, String branchCode, String location,
			List<ChangeVersion> clientVersions, int userId) {
		// 1.查询数据库中缓存表版本数据
		List<ChangeVersion> serverVersions = changeVersionService.find(tenantId, productCode, location);
		if (serverVersions == null || serverVersions.size() == 0) {
			return null;
		}

		// 2.根据版本信息找到那些数据库表需要增量更新到客户端
		List<ChangeVersion> modifyVersion = new ArrayList<ChangeVersion>();
		boolean found;
		int sLen = serverVersions.size();
		int cLen = clientVersions.size();
		for (int i = 0; i < sLen; i++) {
			ChangeVersion serverVersion = serverVersions.get(i);
			found = false;
			for (int j = 0; j < cLen; j++) {
				ChangeVersion clientVersion = clientVersions.get(j);
				if (serverVersion.getBoCode().equalsIgnoreCase(clientVersion.getBoCode())) {
					found = true;
					if (serverVersion.getVersion() > clientVersion.getVersion()) {
						modifyVersion.add(serverVersion);
						break;
					}
				}
			}
			if (!found) {
				modifyVersion.add(serverVersion);
			}
		}

		List<ChangeVersionAndData> result = new ArrayList<ChangeVersionAndData>();
		for (int i = 0, len = serverVersions.size(); i < len; i++) {
			result.add(new ChangeVersionAndData(serverVersions.get(i)));
		}

		// 如果没有修改则返回空给客户端
		if (modifyVersion == null || modifyVersion.size() == 0) {
			return result;
		}

		// 3.查询缓存配置表的信息，以此得到每个缓存表需要查询的列信息
		CacheConfig cacheConfig = new CacheConfig();
		cacheConfig.setLocation(location);
		cacheConfig.setProductCode(productCode);
		List<CacheConfig> cacheConfigs = cacheConfigService.find(cacheConfig);

		// 4.查询增量缓存数据
		for (ChangeVersion changeVersion : modifyVersion) {
			String boCode = changeVersion.getBoCode();
			ICacheDataFinder cacheDataFinder = CacheDataFinderFactory.getCacheDataFinder(boCode);

			// 查询该业务对象的缓存数据
			List<IDynamicEntity> cacheData = cacheDataFinder.findCacheData(tenantId, boCode, branchCode, cacheConfigs, dynamicEntityService);

			ChangeVersionAndData boVersion;
			for (int i = 0, len = result.size(); i < len; i++) {
				boVersion = result.get(i);
				if (boVersion.getBoCode().equalsIgnoreCase(changeVersion.getBoCode())) {
					boVersion.setRecords(cacheData);
				}
			}
		}
		return result;
	}

	@Override
	public <T> List<T> getServerCacheDate(Integer tenantId, String productCode, String boCode, Class<T> clazz) throws SQLException,
			NullPointerException {
		String key = tenantId + ":" + productCode + ":" + boCode;
		List<T> list = new ArrayList<T>();
		String cacheValue = (String) redisTemplate.opsForValue().get(key);
		if (StringUtils.isEmpty(cacheValue)) {
			return list;
		}
		list = JSON.parseArray(cacheValue, clazz);
		return list;
	}

	@Override
	public void saveServerCacheDate(Integer tenantId, String productCode, String boCode) throws SQLException, NullPointerException {
		if (tenantId != null && !StringUtils.isEmpty(boCode)) {
			String key = tenantId + ":" + productCode + ":" + boCode;
			// 根据boCode和租户ID获取数据
			List<IDynamicEntity> dynamicEntities = dynamicEntityService.find(tenantId, boCode);
			if (dynamicEntities != null && !dynamicEntities.isEmpty()) {
				// 根据boCode获取版本号
				Integer version = changeVersionService.findByBoCode(tenantId, boCode);
				String jsonData = JSON.toJSONString(dynamicEntities);
				redisTemplate.opsForValue().set(key, jsonData);
				redisTemplate.opsForValue().set(tenantId + ":" + boCode, version + "");
			}
		}
	}
}
