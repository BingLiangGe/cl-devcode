/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.user;

import java.util.List;

/**
 * 用户service接口
 *
 * @author Henry.liu
 */
public interface IUserService {
	/**
	 *
	 * 根据公司ID和用户编号查询用户信息
	 *
	 * @param tenantId 公司ID
	 * @param userCode 用户编码
	 * @return
	 */
	public User findByUserCode(Integer tenantId, String userCode);

	/**
	 *
	 * 根据公司ID和用户名查询用户信息
	 *
	 * @param tenantId 公司ID
	 * @param userName 用户名
	 * @return
	 */
	public User findByUserName(Integer tenantId, String userName);

	/**
	 * 获取用户集合
	 *
	 * @param tenantId 租户ID
	 * @return List<User>
	 */
	public List<User> findUserList(Integer tenantId);

	/**
	 *
	 * 查询租户网点下的用户
	 *
	 * @param tenantId 公司ID
	 * @param userCode 用户编码
	 * @return
	 */
	public List<User> findByBranch(Integer tenantId, String branchCode);

	/**
	 *
	 * 批量查询网点用户
	 *
	 * @param tenantId 租户ID
	 * @param branchCodes 网点编号
	 * @return
	 */
	public List<User> findInBranchs(Integer tenantId, List<String> branchCodes);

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
	 * @return false：主键不重复 true：主键重复
	 */
	public boolean exists(Integer tenantId, String branchCode, Integer userId, String userCode, String userName);

	/**
	 *
	 * 设置APP百度云消息推送唯一值
	 *
	 * @param userCode
	 * @param pushAccount
	 */
	public void setPushAccount(Integer tenantId, String userCode, String pushAccount);

	/**
	 *
	 * 注销APP百度云消息推送唯一值
	 *
	 * @param userCode
	 */
	public void deletePushAccount(String userCode, Integer tenantId);
}
