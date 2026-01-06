/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.site;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 网点Mapper
 * 
 * @auther jerry.chen
 */
public interface ISiteDao extends IMybatisDao {
	
	/**
	 * 查询网点名称
	 *
	 * @param siteCode
	 * 			网点编码
	 * 
	 * @return Site
	 */
	public Site getNameByCode(@Param("siteCode") String siteCode, @Param("tenantId") int tenantId);
	
	/**
	 * 查询所有网点
	 *
	 * 
	 * @return Site
	 */
	public List<Site> getSiteAll();
	
	/**
	 * 根据条件查询网点信息
	 *
	 * @param site - 网点实体类
	 * 
	 * @return List<Site>
	 */
	public List<Site> getSiteByCriteria(Site site); 
	
	/**
	 * 根据机构ID查询网点信息
	 * TODO.
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Site> getSiteAllByTenantId(@Param("tenantId") Integer tenantId);
}
