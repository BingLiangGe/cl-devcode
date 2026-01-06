/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service;

import java.sql.SQLException;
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
	 * @param productCode 产品代码
	 * @param branchCode 网点编码
	 * @param location 发送请求的来源地，1 - Browser端 ， 2 - App端
	 * @param clientVersions 客户端目前的缓存数据版本号
	 * @return 最新的缓存数据版本及数据
	 */
	List<ChangeVersionAndData> findCachedData(int tentantId, String productCode, String branchCode, String location,
			List<ChangeVersion> clientVersions, int userId);

	/**
	 * 
	 * 获取ridis缓存的数据
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月11日-下午5:06:40
	 * @param tenantId 租户ID
	 * @param productCode 产品编码
	 * @param boCode 业务对象编码
	 * @return List<T>
	 * @exception java.lang.Exception
	 * @exception java.lang.NullPointerException
	 */
	<T> List<T> getServerCacheDate(Integer tenantId, String productCode, String boCode, Class<T> clazz) throws SQLException, NullPointerException;

	/**
	 * 
	 * 缓存指定boCode的数据
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月11日-下午5:06:44
	 * @param tenantId 租户ID
	 * @param productCode 产品编码
	 * @param boCode 业务对象编码
	 * @return void
	 * @exception java.lang.Exception
	 * @exception java.lang.NullPointerException
	 */
	void saveServerCacheDate(Integer tenantId, String productCode, String boCode) throws SQLException, NullPointerException;
}
