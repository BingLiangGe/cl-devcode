/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.user;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;

/**
 * 用户Dao接口
 *
 * @author Henry.liu
 */
public interface IUserDao extends IPaasMarker {
	/**
	 *
	 * 根据公司编号和用户编号查询用户信息
	 *
	 * @param tenantId 公司Id
	 * @param userCode 用户编号
	 * @return
	 */
	public User findByUserCode(@Param("tenantId") Integer tenantId, @Param("userCode") String userCode);

	/**
	 *
	 * 根据公司ID和用户名查询用户信息
	 *
	 * @param tenantId 公司ID
	 * @param userName 用户名
	 * @return
	 */
	public User findByUserName(@Param("tenantId") Integer tenantId, @Param("userName") String userName);

	/**
	 * 获取用户集合
	 *
	 * @param tenantId 租户ID
	 * @return List<User>
	 */
	public List<User> findUserList(@Param("tenantId") Integer tenantId);

	/**
	 *
	 * 查询租户网点下的用户
	 *
	 * @param tenantId
	 * @param branchCode
	 * @return
	 */
	public List<User> findByBranch(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 *
	 * 批量查询网点用户
	 *
	 * @param tenantId 租户id
	 * @param branchCodes 网点编号
	 * @return
	 */
	public List<User> findInBranchs(@Param("tenantId") Integer tenantId, @Param("branchCodes") List<String> branchCodes);

	/**
	 *
	 * 根据租户id查询用户
	 *
	 * @param tenantId 租户id
	 * @param isAdmin 是否是管理员
	 * @return
	 */
	public List<User> findForBoss(@Param("tenantId") Integer tenantId, @Param("isAdmin") Integer isAdmin);

	/**
	 *
	 * 根据用户ID更新用户密码
	 *
	 * @param user 用户实体
	 * @return true: 更新成功 false:更新失败
	 */
	public boolean modifyPasswordByUserId(User user);

	/**
	 * 判断字段值是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编码
	 * @param userId 用户ID，新增时填-1
	 * @param userCode 用户代码
	 * @param userName 用户名
	 * @return 满足条件的记录数
	 */
	public Integer findUserCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "branchCode") String branchCode,
			@Param(value = "userId") Integer userId, @Param(value = "userCode") String userCode, @Param(value = "userName") String userName);

	/**
	 * 判断员工编号是否已经关联了用户
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编码
	 * @param userId 用户ID，新增时填-1
	 * @param staffId 员工ID
	 * @return
	 */
	public Integer findUserByStaffId(@Param(value = "tenantId") Integer tenantId, @Param(value = "branchCode") String branchCode,
			@Param(value = "userId") Integer userId, @Param(value = "staffId") Integer staffId);

	/**
	 * 获取所有的用户信息
	 *
	 */
	public List<User> getAllUserInfo();
}
