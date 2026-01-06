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
	 *
	 * 设置百度云消息推送唯一值
	 *
	 * @param tenantId 租户id
	 * @param userCode 用户编码
	 * @param pashAccount 云推送唯一userId值
	 */
	public void setPushAccount(@Param("tenantId") Integer tenantId, @Param("userCode") String userCode, @Param("pashAccount") String pashAccount);

	/**
	 *
	 * 注销百度云消息推送唯一值
	 *
	 * @param tenantId 租户id
	 * @param userCode 用户编码
	 */
	public void deletePushAccount(@Param("tenantId") Integer tenantId, @Param("userCode") String userCode);
}
