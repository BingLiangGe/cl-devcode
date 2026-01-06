/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.user;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 用户管理mapper
 * 
 * @auther infi.wang
 */
public interface IUserDao extends IMybatisDao {
	/**
	 * 
	 * 根据用户编号查询用户信息
	 *
	 * @param userCode 用户编号
	 * @return 用户信息
	 */
	public User getUserById(@Param("userCode") String userCode, @Param("tenantId") int tenantId);

	/**
	 * 
	 * 根据用户名称查询用户信息
	 *
	 * @param userName 用户名称
	 * @return 用户信息
	 */
	public User getUserByName(String userName);

	/**
	 * 
	 * 查询用户表总共有多少条数据
	 *
	 * @param user 分页查询条件
	 * @return 数据表总数
	 */
	public int getUserPageCount(User user);

	/**
	 * 
	 * 获取用户信息列表
	 *
	 * @param user 分页查询条件
	 * @return 用户列表信息
	 */
	public List<User> getUserPage(User user);

	/**
	 * 
	 * 添加用户
	 *
	 * @param user 用户对象
	 */
	public void addUser(User user);

	/**
	 * 
	 * 更新用户信息
	 *
	 * @param user 用户对象
	 */
	public void updateUserById(User user);

	/**
	 * 
	 * 根据租户编号和用户编号查询用户信息
	 *
	 * @param tenantId 租户编号
	 * @param userCode 用户编号
	 * @return 用户信息
	 */
	public User getUserByIdAndCode(@Param("tenantId") Integer tenantId, @Param("userCode") String userCode);

	/**
	 * 
	 * 用户信息查询，关联了公司表、网点表（一对一关系表查询）
	 *
	 * @param user 用户对象
	 * @return 用户集合
	 */
	public List<UserJoin> getUserInfoByWhere(UserJoin user);

	/**
	 * 
	 * 根据租户ID查询用户信息.
	 *
	 * @param tenantId
	 * @return
	 */
	public List<User> getUserByTenantId(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 解除其他用户与当前百度帐号的绑定.
	 *
	 * @param user
	 */
	public void updatePushAccount(User user);

	/**
	 * 
	 * 添加当前用户与百度帐号的绑定.
	 *
	 * @param user
	 */
	public void updatePushAccountByUserCode(User user);

	/**
	 * 
	 * 修改用户角色和用户是否可更新状态
	 *
	 * @param user
	 */
	public void updateRoleAndUpdated(User user);
}
