/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.user;

import java.util.Date;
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

	/**
	 * 删除全表数据
	 *
	 */
	public void deleteUserAllData();

	/**
	 * 
	 * 批量添加用户数据
	 *
	 * @param users
	 */
	public void addUsers(@Param("users") List<User> users);

	/**
	 * 
	 * 获取用户表数据条数
	 *
	 * @return
	 */
	public Integer getUserAllCount();

	/**
	 * 获取最后同步时间
	 *
	 * @return
	 */
	public String findUserLastSynTime();

	/**
	 * 
	 * 获取更新的数据
	 *
	 * @param tenantId
	 * @param synTime 同步这个时间后的数据, 为空则查所有的
	 * @param siteCode
	 * @return 变更的记录
	 * @author swing.luo
	 */
	public List<User> getUserUpdateRecords(@Param("tenantId") Integer tenantId, @Param("synTime") Date synTime, @Param("siteCode") String siteCode);

}
