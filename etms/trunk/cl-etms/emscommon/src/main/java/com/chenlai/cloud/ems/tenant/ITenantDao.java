/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.tenant;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 租户Dao
 * 
 * @auther swing.luo
 */
public interface ITenantDao extends IMybatisDao {

	/**
	 * 
	 * 添加租户信息
	 *
	 * @param entity 租户实体
	 */
	public void addTenant(Tenant tenant);

	/**
	 * 
	 * 修改租户信息
	 *
	 * @param entity 租户实体
	 */
	public void updateTenant(Tenant tenant);

	/**
	 * 
	 * 修改租户状态
	 *
	 * @param ids 租户id 最少有一条
	 * @param status 状态
	 */
	public void updateStatus(@Param("tenantId") Integer tenantId, @Param("status") Integer status);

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
	 * 根据条件查询总记录数量
	 *
	 * @param model
	 * @return 返回租户信息列表
	 */
	public Integer getByPageCount(TenantModel model);

	/**
	 * 
	 * 根据条件查询租户信息.
	 *
	 * @param model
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
	public void updateUser(@Param("tenantId") Integer tenantId, @Param("userName") String userName, @Param("password") String password);

	/**
	 * PDA更新省市联动接口 查询proviceversion字段
	 * 
	 * @author demo
	 * @param version
	 */
	public List<Tenant> getProviceversion();

	/**
	 * 
	 * 查询管理员用户.
	 *
	 * @param administrator
	 * @return
	 */
	public Administrator findAdminByQueryForm(Administrator administrator);

	/**
	 * 
	 * 查询超级用户.
	 *
	 * @return
	 */
	Administrator findAdminUser();

	/**
	 * 
	 * 更新版本号
	 *
	 * @param tenantId 租户ID
	 */
	public void updateProviceVersion(@Param("tenantId") Integer tenantId);

}
