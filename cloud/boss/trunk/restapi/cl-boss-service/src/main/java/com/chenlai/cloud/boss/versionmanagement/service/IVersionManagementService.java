/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.versionmanagement.service;

import java.util.List;

import com.chenlai.cloud.boss.versionmanagement.entity.VersionManagement;

/**
 * 版本管理service
 * 
 * @author abin.ge
 */
public interface IVersionManagementService {

	/**
	 * 保存版本
	 *
	 * @param versionManagement
	 */
	public void add(VersionManagement versionManagement);

	/**
	 * 保存版本,增 删 改
	 *
	 * @param versionManagements
	 */
	public void save(Integer tenantId, List<VersionManagement> versionManagements);

	/**
	 * 更新版本
	 *
	 * @param versionManagement
	 */
	public void update(VersionManagement versionManagement);

	/**
	 * 删除版本
	 *
	 * @param versionid - 版本id
	 */
	public void delete(Integer TenantId, Integer versionid);

	/**
	 * 查询版本
	 *
	 * @param versionManagement
	 * @return
	 */
	public List<VersionManagement> find(VersionManagement versionManagement);

}
