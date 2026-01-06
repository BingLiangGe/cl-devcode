package com.chenlai.cloud.ems.client.jingguang.txtFile;

import java.util.List;

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

/**
 * 京广基础资料公共接口Service
 * 
 * @auther lance.lin
 */
public interface ITxtBasicsPublicBGService {

	/**
	 * 
	 * 删除用户信息
	 * 
	 * @param tenantId 租户ID
	 * @return
	 */
	public void deleteUser(Integer tenantId);

	/**
	 * 
	 * 插入用户信息
	 * 
	 * @param txtBasicsPublicBG 基础资料对象
	 * @return
	 */
	public void insertUser(List<TxtBasicsPublicBG> txtBasicsPublicBG);

	/**
	 * 
	 * 删除网点信息
	 * 
	 * @param tenantId 租户ID
	 * @return
	 */
	public void deleteSite(Integer tenantId);

	/**
	 * 
	 * 插入网点信息
	 * 
	 * @param txtBasicsPublicBG 基础资料对象
	 * @return
	 */
	public void insertSite(List<TxtBasicsPublicBG> txtBasicsPublicBG);

}
