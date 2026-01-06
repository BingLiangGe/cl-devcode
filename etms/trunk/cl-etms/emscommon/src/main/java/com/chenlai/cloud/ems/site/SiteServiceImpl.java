/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.site;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.util.ParamUtils;

/**
 * 站点管理接口实现
 * 
 * @auther jerry.chen
 */
@Service("siteService")
public class SiteServiceImpl implements ISiteService {

	@Autowired
	private ISiteDao siteDao;

	public Site getNameByCode(String siteCode, int tenantId) {
		return siteDao.getNameByCode(siteCode, tenantId);
	}

	public List<Site> getSiteByCriteria(Site site) {
		site.setSiteCode(ParamUtils.replaceSQLParam(site.getSiteCode()));
		site.setTenantName(ParamUtils.replaceSQLParam(site.getTenantName()));
		return siteDao.getSiteByCriteria(site);
	}

	public List<Site> getSiteAllByTenantId(Site site) {
		return siteDao.getSiteAllByTenantId(site.getTenantId());
	}

	public List<Site> getSiteUpdateRecords(Integer tenantId, Date synTime) {
		return siteDao.getSiteUpdateRecords(tenantId, synTime);
	}

}
