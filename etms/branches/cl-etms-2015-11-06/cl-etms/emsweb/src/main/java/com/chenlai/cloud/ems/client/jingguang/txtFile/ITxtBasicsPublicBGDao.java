package com.chenlai.cloud.ems.client.jingguang.txtFile;

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 京广基础资料公共DAO接口
 * 
 * @author lance.lin
 */
public interface ITxtBasicsPublicBGDao extends IMybatisDao {

	/**
	 * 
	 * 删除用户信息
	 * 
	 * @param tenantId 租户ID
	 * @return
	 */
	public void deleteUser(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 插入用户信息
	 * 
	 * @param txtBasicsPublicBG 基础资料对象
	 * @return
	 */
	public void insertUser(@Param("txtBasicsPublicBG") List<TxtBasicsPublicBG> txtBasicsPublicBG);

	/**
	 * 
	 * 删除网点信息
	 * 
	 * @param tenantId 租户ID
	 * @return
	 */
	public void deleteSite(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 插入网点信息
	 * 
	 * @param txtBasicsPublicBG 基础资料对象
	 * @return
	 */
	public void insertSite(@Param("txtBasicsPublicBG") List<TxtBasicsPublicBG> txtBasicsPublicBG);
}
