/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.tenant;

import java.util.List;

/**
 * 租户Service接口
 * 
 * @auther swing.luo
 */
public interface ITenantService {

	/**
	 * 
	 * 添加租户信息
	 *
	 * @param tenant 租户实体
	 */
	public void addTenant(Tenant tenant);

	/**
	 * 
	 * 批量保存租户信息
	 *
	 * @param entity 租户实体
	 */
	public void saves(List<Tenant> tenant);

	/**
	 * 
	 * 修改租户状态，支持批量修改
	 *
	 * @param ids 租户id 最少有一条
	 * @param status 状态
	 */
	public void updateStatus(Integer[] ids, Integer status);

	/**
	 * 
	 * 根据租户id查询
	 *
	 * @param id 租户id
	 * @return 返回租户信息
	 */
	public Tenant getById(Integer id);

	/**
	 * 
	 * 分页查询租户信息
	 *
	 * @param pager
	 * @return 返回租户信息列表
	 */
	public List<Tenant> getByPage(TenantModel model);

	/**
	 * 
	 * 根据租户名称查询租住信息
	 *
	 * @param tenantName 租户名称
	 * @return 租户信息
	 */
	public Tenant getByName(String tenantName);

	/**
	 * 
	 * 获取所有租户
	 *
	 * @param pager
	 * @return 返回租户信息列表
	 */
	public List<Tenant> getAll();

	/**
	 * 
	 * 修改租户的登录 账号和密码
	 *
	 * @param tenantId
	 * @param userName
	 * @param password
	 */
	public void updateUser(Integer tenantId, String userName, String password);

	/**
	 * PDA更新省市联动接口 查询proviceversion字段
	 * 
	 * @author demo
	 * @param version
	 */
	public List<Tenant> getProviceversion();

	/**
	 * 
	 * 查询超级用户.
	 *
	 * @param userName
	 * @param password
	 * @param status
	 * @return
	 */
	Administrator findAdmin(String userName, String password, Integer status);

	/**
	 * 
	 * 查询超级用户.
	 *
	 * @return
	 */
	Administrator findAdminUser();

}
