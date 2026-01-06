/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service;

import java.util.List;

import com.chenlai.cloud.paas.bizcache.entity.CacheConfig;

/**
 * 配置缓存表bo_cacheconfig的Service接口
 *
 * @auther Terry.Zhong
 */
public interface ICacheConfigService {

	/**
	 * 新增记录
	 *
	 * @param cacheConfig
	 */
	boolean insert(CacheConfig cacheConfig);

	/**
	 *
	 * 更新记录
	 *
	 * @param cacheConfig
	 */
	boolean update(CacheConfig cacheConfig);

	/**
	 *
	 * 将表单数据更新回数据库中
	 *
	 * @param list 列表数据，包括新增、修改及删除的数据
	 */
	boolean save(List<CacheConfig> list);

	/**
	 * 根据业务对象编码和缓存位置判断组合主键是否存在
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param location 缓存位置 S-Server端，B-Browser端，M-Android端
	 *
	 * @return false：主键不重复 true：主键重复
	 */
	boolean exists(Integer tenantId, String boCode, String location);

	/**
	 * 判断指定的业务对象编码是否需要缓存
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 *
	 * @return false：主键不重复 true：主键重复
	 */
	boolean exists(Integer tenantId, String boCode);

	/**
	 * 根据条件查询所有的记录
	 *
	 * @param cacheConfig
	 * @return
	 */
	List<CacheConfig> find(CacheConfig cacheConfig);

	/**
	 * 根据产品编码、业务对象编码和缓存位置查询唯一记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param location 缓存位置 S-Server端，B-Browser端，M-Android端
	 *
	 * @return
	 */
	CacheConfig find(Integer tenantId, String boCode, String location);

	/**
	 * 根据租户ID、业务对象编码和缓存位置删除记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param location 缓存位置 S-Server端，B-Browser端，M-Android端
	 *
	 * @return false：删除失败 true：删除成功
	 */
	boolean delete(Integer tenantId, String boCode, String location);
}
