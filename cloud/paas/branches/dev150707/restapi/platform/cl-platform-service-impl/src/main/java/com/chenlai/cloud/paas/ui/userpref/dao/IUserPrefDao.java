/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ui.userpref.dao;


import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.ui.userpref.entity.UserPref;

/**
 * 用户偏好DAO
 *
 * @author sandy.Li
 *
 */
public interface IUserPrefDao extends IPaasMarker {
	/**
	 * 新增用户喜好设置
	 * @param userpref
	 */
	public void insert(UserPref userpref);
	
	/**
	 * 更新用户喜好设置
	 * @param userpref
	 */
	public void update(UserPref userpref);
	
	/**
	 * 查询用户喜好
	 * @param menuId
	 * @param tenantId
	 * @param userId
	 * @return
	 */
	public List<UserPref> query(@Param("menuId") Integer menuId, @Param("tenantId") Integer tenantId,@Param("userId")  Integer userId);

}
