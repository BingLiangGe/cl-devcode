/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.versionmanagement.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.boss.IBossMarker;
import com.chenlai.cloud.boss.versionmanagement.entity.VersionManagement;

/**
 * 版本管理Dao
 * 
 * @author abin.ge
 */
public interface IVersionManagementDao extends IBossMarker {

	/**
	 * 保存版本
	 *
	 * @param versionManagement
	 */
	public void save(VersionManagement versionManagement);

	/**
	 * 更新版本
	 *
	 * @param versionManagement
	 */
	public void update(VersionManagement versionManagement);

	/**
	 * 删除版本
	 *
	 * @param tenantId - 租户ID
	 * @param versionId - 版本ID
	 */
	public void delete(@Param("tenantId") Integer tenantId, @Param("versionId") Integer versionId);

	/**
	 * 查询版本
	 *
	 * @param versionManagement
	 * @return
	 */
	public List<VersionManagement> find(VersionManagement versionManagement);

	/**
	 * 
	 * 判断版本类型是否重复
	 *
	 * @param versionManagement
	 * @return
	 */
	public List<VersionManagement> findByVersionNo(VersionManagement versionManagement);

}
