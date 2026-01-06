/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.service;

import java.sql.SQLException;
import java.util.List;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.tenant.entity.CustomTenantAndUser;
import com.chenlai.cloud.paas.tenant.entity.Tenant;

/**
 * 租户 SERVICE 接口
 *
 * @author Lance.Lin
 *
 */
public interface ITenantService {

	/**
	 *
	 * 将表单数据更新回数据库中
	 *
	 * @param tenantList 列表数据，包括新增、修改及删除的数据
	 * @param productCode 产品代码
	 * @return
	 * @throws CLException
	 */
	public boolean save(List<Tenant> tenantList) throws CLException;

	/**
	 * 添加租户信息
	 *
	 * @param tenant 租户实体对象
	 * @param productCode 产品代码
	 * @return
	 * @throws CLException
	 */
	public boolean insert(Tenant tenant) throws CLException;

	/**
	 * 修改公司表单
	 *
	 * @param tenant 租户实体对象
	 * @return
	 * @throws CLException
	 */
	public boolean update(Tenant tenant) throws CLException;

	/**
	 * 查询公司表单结果集
	 *
	 * @param tenant 租户
	 * @return
	 */
	public List<Tenant> findByTenant(Tenant tenant);

	/**
	 * 根据公司ID删除
	 *
	 * @param tenantId 公司ID
	 * @return
	 */
	public boolean delete(Integer tenantId);

	/**
	 * 根据ID修改租户的图标路径
	 *
	 * @param tenant 租户图标地址
	 * @return true:成功 false:失败
	 */
	public boolean updateTenantLogoById(Tenant tenant);

	/**
	 * 判断字段值是否唯一
	 *
	 * @param tenantId 租户ID，新增时填-1
	 * @param tenantCode 租户编码
	 * @param tenantName 租户代号
	 * @param tenantName 租户名称
	 * @param tenantShortName 租户简称
	 * @return false：主键不重复 true：主键重复
	 */
	public boolean exists(Integer tenantId, String tenantCode, String tenantShortCode, String tenantName, String tenantShortName);

	/**
	 *
	 * 根据公司编码查询公司信息
	 *
	 * @param tenantCode 公司编码
	 * @return
	 */
	public Tenant findByCode(String tenantCode);

	/**
	 *
	 * 根据租户代号查询公司信息
	 *
	 * @param tenantShortCode 租户代号
	 * @return
	 */
	public Tenant findByTenantShortCode(String tenantShortCode);

	/**
	 * 
	 * 查找每一个租户下对应的用户
	 *
	 * @param entity
	 * @return
	 * @throws SQLException
	 */
	public Tenant findById(Integer tenantId);

	/**
	 * 查询租户以及对应的用户
	 *
	 * @param receiverIds 自定义租户和客户实体类
	 * @return
	 */
	public List<CustomTenantAndUser> findUserByTenant(List<Integer> receiverIds);

	/**
	 * 查找租户下对应的管理员
	 *
	 * @param receiverIds
	 * @return
	 */
	public List<CustomTenantAndUser> findAdminByTenant(List<Integer> receiverIds);

}
