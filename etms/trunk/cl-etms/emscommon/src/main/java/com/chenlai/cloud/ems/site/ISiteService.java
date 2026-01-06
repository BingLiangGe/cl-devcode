/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.site;

import java.util.Date;
import java.util.List;

/**
 * 站点管理接口
 * 
 * @auther jerry.chen
 */
public interface ISiteService {

	/**
	 * 查询网点名称
	 *
	 * @param siteCode 网点编码
	 * 
	 * @return Site
	 */
	public Site getNameByCode(String siteCode, int tenantId);

	/**
	 * 根据条件查询网点信息
	 *
	 * @param site - 网点实体类
	 * 
	 * @return List<Site>
	 */
	public List<Site> getSiteByCriteria(Site site);

	/**
	 * 
	 * 根据机构ID查询网点信息.
	 *
	 * @param site
	 * @return
	 */
	public List<Site> getSiteAllByTenantId(Site site);

	/**
	 * 
	 * 获取更新的站点信息
	 *
	 * @param tenantId 租户id
	 * @param synTime 同步时间 时间为空查询所有未删除的记录
	 * @return
	 */
	public List<Site> getSiteUpdateRecords(Integer tenantId, Date synTime);
}
