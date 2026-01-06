/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.bizcache.entity.ChangeVersion;

/**
 * 业务对象版本变更表bo_changeversion的DAO接口
 *
 * @auther Terry.Zhong
 */
public interface IChangeVersionDao extends IPaasMarker {
	/**
	 * 新增一条记录
	 *
	 * @param changeVersion
	 * @return 返回受影响的行数
	 */
	public Integer insertChangeVersion(ChangeVersion changeVersion);

	/**
	 * 根据主键更新记录信息
	 *
	 * @param changeVersion
	 */
	public Integer updateChangeVersion(ChangeVersion changeVersion);

	/**
	 * 根据主键删除记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return 返回受影响的行数
	 */
	public Integer deleteChangeVersion(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode);

	/**
	 * 根据主键查询唯一记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return 返回实体对象
	 */
	public ChangeVersion findChangeVersionByKey(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode);

	/**
	 * 判断当前主键是否重复
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return 返回满足条件的记录数
	 */
	public Integer findChangeVersionCountByKey(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode);

	/**
	 * 根据租户ID查询WEB客户端缓存的数据表信息
	 *
	 * @param tenantId 租户ID
	 * @param location S-Server端，B-Browser端，M-Android端
	 * @return
	 */
	public List<ChangeVersion> findChangeVersion(@Param(value = "tenantId") Integer tenantId, @Param(value = "location") String location);
}
