/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.bizcache.entity.CacheConfig;

/**
 * 配置缓存表bo_cacheconfig的DAO接口
 *
 * @auther Terry.Zhong
 */
public interface ICacheConfigDao extends IPaasMarker {
	/**
	 * 新增一条记录
	 *
	 * @param cacheConfig
	 * @return 返回受影响的行数
	 */
	public Integer insertCacheConfig(CacheConfig cacheConfig);

	/**
	 * 根据主键更新记录信息
	 *
	 * @param cacheConfig
	 */
	public Integer updateCacheConfig(CacheConfig cacheConfig);

	/**
	 * 根据条件查询满足满足条件的记录列表
	 *
	 * @param cacheConfig 查询实体对象
	 * @return 返回实体对象列表
	 */

	public List<CacheConfig> findCacheConfig(CacheConfig cacheConfig);

	/**
	 * 根据主键查询唯一记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param location 缓存位置 S-Server端，B-Browser端，M-Android端
	 * @return 返回实体对象
	 */
	public CacheConfig findCacheConfigByKey(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "location") String location);

	/**
	 * 判断当前主键是否重复
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param location 缓存位置 S-Server端，B-Browser端，M-Android端
	 * @return 返回满足条件的记录数
	 */
	public Integer findCacheConfigCountByKey(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "location") String location);

	/**
	 * 根据主键删除记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param location 缓存位置 S-Server端，B-Browser端，M-Android端
	 * @return 返回受影响的行数
	 */
	public Integer deleteCacheConfig(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "location") String location);

	/**
	 * 判断指定的业务对象编码是否需要缓存
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return 业务对象的配置个数，如果为0，则表示不存在
	 */
	Integer exists(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode);
}
