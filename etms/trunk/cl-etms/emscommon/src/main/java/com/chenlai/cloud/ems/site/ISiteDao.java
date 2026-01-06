/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.site;

import java.util.Date;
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
	 * @param siteCode 网点编码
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
	public List<String> getAllSiteCodes();

	/**
	 * 根据条件查询网点信息
	 *
	 * @param site - 网点实体类
	 * 
	 * @return List<Site>
	 */
	public List<Site> getSiteByCriteria(Site site);

	/**
	 * 根据机构ID查询网点信息 TODO.
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Site> getSiteAllByTenantId(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 删除全表数据，使用truncate
	 *
	 */
	public void deleteSiteAllData();

	/**
	 * 
	 * 添加数据
	 *
	 * @param sites
	 */
	public void addSites(@Param("sites") List<Site> sites);

	/**
	 * 
	 * 获取最后同步时间
	 *
	 * @return
	 */
	public String findSiteLastSynTime();

	/**
	 * 
	 * 获取站点表数据条数
	 *
	 * @return
	 */
	public Integer getSiteAllCount();

	/**
	 * 
	 * 获取更新的站点信息
	 *
	 * @param tenantId 租户id
	 * @param synTime 同步时间 时间为空查询所有未删除的记录
	 * @return
	 */
	public List<Site> getSiteUpdateRecords(@Param("tenantId") Integer tenantId, @Param("synTime") Date synTime);

}
