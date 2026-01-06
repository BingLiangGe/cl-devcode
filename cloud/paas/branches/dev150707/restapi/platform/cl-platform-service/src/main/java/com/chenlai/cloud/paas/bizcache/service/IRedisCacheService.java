/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service;

import java.util.List;

import com.chenlai.cloud.paas.bizcache.entity.ChangeVersion;
import com.chenlai.cloud.paas.bizcache.entity.ChangeVersionAndData;

/**
 * redis缓存
 * 
 * @author jerry.chen
 */
public interface IRedisCacheService {

	/**
	 * 数据库数据同步到Redis缓存中
	 *
	 * @param tenantId - 租户ID
	 * @param productCodes - 产品编码列表
	 * @param branchCode - 网点编码
	 * @param location - location 发送请求的来源地，1 - Browser端 ， 2 - App端
	 * @param tableName - 需要同步的对象
	 * @param userId - 用户ID
	 */
	public void syncDataFromDB2RedisCache(int tenantId, List<String> productCodes, String branchCode, String location, String tableName, int userId);

	/**
	 * 将客户端传入的数据与Redis缓存中数据比较，返回需要修改的数据
	 *
	 * @param tenantId - 租户ID
	 * @param location - location 发送请求的来源地，1 - Browser端 ， 2 - App端
	 * @param tableName - 表名，如cachedbo,如果传入为空或者null,默认为基础资料数据
	 * @param userId - 用户ID
	 * @param clientVersions - 客户端版本号
	 * 
	 * @return List<ChangeVersionAndData>
	 */
	public List<ChangeVersionAndData> syncDataFromRedisCache2Client(int tenantId, String location, String tableName, int userId,
			List<ChangeVersion> clientVersions);
}
