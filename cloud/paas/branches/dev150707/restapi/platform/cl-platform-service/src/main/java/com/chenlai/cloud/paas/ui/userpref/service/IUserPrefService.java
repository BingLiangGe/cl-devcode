/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ui.userpref.service;

import java.util.List;
import com.chenlai.cloud.paas.ui.userpref.entity.UserPref;



/**
 * service层
 * 
 * @author sandy.li
 */
public interface IUserPrefService {
	
	/**
	 * 将用户喜好保存到数据库中
	 * @param tenantList 列表数据，包括新增、修改及删除的数据
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @return
	 */
	public boolean save(List<UserPref> userprefList, Integer tenantId, Integer userId);
	
	/**
	 * 查询用户喜好
	 * @param menuId 
	 * @param userId 
	 * @param tenantId 
	 * @return
	 */
	public List<UserPref> query(Integer menuId, Integer tenantId, Integer userId);
	

}
