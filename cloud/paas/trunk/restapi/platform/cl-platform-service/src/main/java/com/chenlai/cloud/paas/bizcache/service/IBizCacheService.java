/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service;

import java.util.List;

import com.chenlai.cloud.paas.bizcache.entity.ChangeVersion;
import com.chenlai.cloud.paas.bizcache.entity.ChangeVersionAndData;

/**
 * 业务数据缓存服务类
 *
 * @author Tony.Tong
 */
public interface IBizCacheService {

	/**
	 * 获取指定客户端的变化的缓存数据.
	 *
	 * @param tenantId 租户ID
	 * @param productCodes 产品编码列表
	 * @param branchCode 网点编码
	 * @param location 发送请求的来源地，1 - Browser端 ， 2 - App端
	 * @param clientVersions 客户端目前的缓存数据版本号
	 * @return 最新的缓存数据版本及数据
	 */
	List<ChangeVersionAndData> findCachedData(int tentantId, List<String> productCodes, String branchCode, String location,
			List<ChangeVersion> clientVersions, int userId);
}
