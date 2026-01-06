/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import redis.clients.jedis.Jedis;

import com.chenlai.cloud.paas.bizcache.entity.ChangeVersion;
import com.chenlai.cloud.paas.bizcache.entity.ChangeVersionAndData;
import com.chenlai.cloud.paas.common.util.RedisCache;

/**
 * Redis缓存实现类
 *
 * @author jerry.chen
 */
@Service("redisCacheService")
public class RedisCacheServiceImpl implements IRedisCacheService {

	private static Jedis jedis;

	@Autowired
	private IBizCacheService bizCacheService;

	// @@check 严重：不能写死产品代码 - Tony
	private static final String ROOT_KEY = "TMS";

	private static final String KEY_CONCAT = ":";

	private static final String TABLE = "cachedbo";

	static {
		jedis = new Jedis("192.168.1.248", 6379);
	}

	@Override
	public List<ChangeVersionAndData> syncDataFromRedisCache2Client(int tenantId, String location, String tableName, int userId,
			List<ChangeVersion> clientVersions) {

		// @TODO 需增加数据权限过滤功能

		if (StringUtils.isBlank(tableName)) {
			tableName = TABLE;
		}

		// 查询条件, key的存储结构：TMS:租户ID:表名
		String pubKey = ROOT_KEY + KEY_CONCAT + tenantId + KEY_CONCAT + tableName;

		// 从Redis中取出数据
		Iterator<String> keyIterator = jedis.hkeys(pubKey).iterator();
		List<ChangeVersion> serverVersions = new ArrayList<ChangeVersion>();
		ChangeVersion cv = null;

		while (keyIterator.hasNext()) {
			String key = keyIterator.next();
			List<byte[]> relVal = jedis.hmget(pubKey.getBytes(), key.getBytes());
			cv = (ChangeVersion) RedisCache.unserialize(relVal.get(0));
			serverVersions.add(cv);
		}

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

		// 3.查询增量缓存数据
		for (ChangeVersion changeVersion : modifyVersion) {
			String boCode = changeVersion.getBoCode();

			List<byte[]> relVal = jedis.hmget((pubKey + KEY_CONCAT + "data").getBytes(), boCode.getBytes());

			ChangeVersionAndData cacheData = (ChangeVersionAndData) RedisCache.unserialize(relVal.get(0));
			if (cacheData != null) {
				ChangeVersionAndData boVersion;
				for (int i = 0, len = result.size(); i < len; i++) {
					boVersion = result.get(i);
					if (boVersion.getBoCode().equalsIgnoreCase(changeVersion.getBoCode())) {
						boVersion.setRecords(cacheData.getRecords());
					}
				}
			}
		}
		return result;
	}

	@Override
	public void syncDataFromDB2RedisCache(int tenantId, List<String> productCodes, String branchCode, String location, String tableName, int userId) {

		if (StringUtils.isBlank(tableName)) {
			tableName = TABLE;
		}

		// 查询条件, key的存储结构：TMS:租户ID:表名
		String pubKey = ROOT_KEY + KEY_CONCAT + tenantId + KEY_CONCAT + tableName;

		// 1. 从Redis中取出数据
		Iterator<String> keyIterator = jedis.hkeys(pubKey).iterator();
		List<ChangeVersion> redisDatas = new ArrayList<ChangeVersion>();
		ChangeVersion cv = null;

		while (keyIterator.hasNext()) {
			String key = keyIterator.next();
			List<byte[]> relVal = jedis.hmget(pubKey.getBytes(), key.getBytes());
			cv = (ChangeVersion) RedisCache.unserialize(relVal.get(0));
			redisDatas.add(cv);
		}

		// 2. 将Redis缓存中的数据与数据库进行对比
		List<ChangeVersionAndData> changeDatas = bizCacheService.findCachedData(tenantId, productCodes, branchCode, location, redisDatas, userId);

		// 3. 获取对比后改变的数据，存入Redis缓存
		if (changeDatas != null && changeDatas.size() > 0) {

			Map<byte[], byte[]> versionMap = new HashMap<byte[], byte[]>();
			Map<byte[], byte[]> changeDataMap = new HashMap<byte[], byte[]>();
			ChangeVersion version = null;

			for (ChangeVersionAndData changeData : changeDatas) {
				String boCode = changeData.getBoCode();
				if (StringUtils.isNotBlank(boCode)) {
					version = new ChangeVersion();
					version.setBoCode(boCode);
					version.setTenantId(tenantId);
					version.setVersion(changeData.getVersion());

					versionMap.put(boCode.getBytes(), RedisCache.serialize(version));
					changeDataMap.put(boCode.getBytes(), RedisCache.serialize(changeData));

					// 缓存数据版本信息
					jedis.hmset(pubKey.getBytes(), versionMap);
					// 缓存数据,Key结构:TMS:租户ID:表名:data
					jedis.hmset((pubKey + KEY_CONCAT + "data").getBytes(), changeDataMap);
				}
			}
		}
	}
}
