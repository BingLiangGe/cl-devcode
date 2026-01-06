/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.user;

import java.util.List;

/**
 * 用户管理接口
 * 
 * @auther infi.wang
 */
public interface IUserService {
	/**
	 * 
	 * 根据用户编号查询用户信息
	 *
	 * @param userCode 用户编号
	 * @return 用户信息
	 */
	public User getUserById(String userCode, int tenantId);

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
	 * 获取用户信息列表
	 *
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
	public User getUserByIdAndCode(String tenantId, String userCode);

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
	 * 更新百度推送帐号.
	 *
	 * @param user
	 * @return
	 */
	public void updateUserPushAccount(User user);

	/**
	 * 
	 * 修改用户角色和用户是否可更新状态
	 *
	 * @param user
	 */
	public void updateRoleAndUpdated(List<User> users);
}
