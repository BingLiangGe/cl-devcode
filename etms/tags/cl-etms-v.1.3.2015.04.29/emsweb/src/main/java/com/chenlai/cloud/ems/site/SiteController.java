/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.site;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.basicdata.SessionUser;
import com.chenlai.cloud.ems.entity.StaticExchangeEntity;
import com.chenlai.cloud.ems.exchangedata.ITableData;
import com.chenlai.cloud.ems.util.CacheUtils;

/**
 * 
 * 网点控制类
 * 
 * @author piano.pi
 */
@RestController
public class SiteController {

	@Autowired
	private ISiteService siteService;

	@Autowired
	private ITableData exchangeWSDataService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 
	 * 根据查询条件查询网点信息
	 *
	 * @param entity - - 查询实体
	 * @return StaticExchangeEntity<Site>
	 */
	@RequestMapping(value = "/site/criteriaQuery", method = RequestMethod.POST)
	public StaticExchangeEntity<Site> getSiteAByCriteria(@RequestBody StaticExchangeEntity<Site> entity, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("查询网点信息参数: Site = " + entity.toString());
		}

		StaticExchangeEntity<Site> resp = new StaticExchangeEntity<Site>();
		Site site = new Site();
		site.setTenantId(CacheUtils.getTenantId(request));
		if (entity != null && entity.getSimpleCriteria() != null) {

			String siteCodeOrName = (String) entity.getSimpleCriteria().get("siteCodeOrName");
			String tenantName = (String) entity.getSimpleCriteria().get("tenantName");

			if (log.isInfoEnabled()) {
				log.info("查询网点参数: siteCodeOrName = " + siteCodeOrName + " tenantName = " + tenantName);
			}

			site.setSiteCode(siteCodeOrName);
			site.setTenantName(tenantName);
		}
		List<Site> sites = siteService.getSiteByCriteria(site);
		if (log.isInfoEnabled()) {
			log.info("网点信息结果：sites = " + sites.size());
		}
		resp.setMain(sites);
		return resp;
	}

	@RequestMapping(value = "/site/listAllSite", method = RequestMethod.POST)
	public StaticExchangeEntity<Site> getSiteByCriteria(@RequestBody StaticExchangeEntity<Site> entity, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("查询网点信息");
		}

		StaticExchangeEntity<Site> resp = new StaticExchangeEntity<Site>();
		Site site = new Site();
		SessionUser sessionUser = CacheUtils.getUser(request);
		if (sessionUser.isAdmin()) {
			site.setTenantId(null);
		} else {
			site.setTenantId(sessionUser.getTenantId());
		}
		if (entity != null && entity.getSimpleCriteria() != null) {

			String siteCodeOrName = (String) entity.getSimpleCriteria().get("siteCodeOrName");
			String tenantName = (String) entity.getSimpleCriteria().get("tenantName");

			if (log.isInfoEnabled()) {
				log.info("查询网点参数: siteCodeOrName = " + siteCodeOrName + " tenantName = " + tenantName);
			}

			site.setSiteCode(siteCodeOrName);
			site.setTenantName(tenantName);
		}
		List<Site> sites = siteService.getSiteAllByTenantId(site);
		if (log.isInfoEnabled()) {
			log.info("网点信息结果：sites = " + sites.size());
		}
		resp.setMain(sites);
		return resp;
	}

	@RequestMapping(value = "/site/listTenantSite", method = RequestMethod.POST)
	public StaticExchangeEntity<Site> getSiteByTenantId(@RequestBody StaticExchangeEntity<Site> entity, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("查询网点信息");
		}

		StaticExchangeEntity<Site> resp = new StaticExchangeEntity<Site>();
		Site site = new Site();
		SessionUser sessionUser = CacheUtils.getUser(request);
		site.setTenantId(sessionUser.getTenantId());
		if (entity != null && entity.getSimpleCriteria() != null) {

			String siteCodeOrName = (String) entity.getSimpleCriteria().get("siteCodeOrName");
			String tenantName = (String) entity.getSimpleCriteria().get("tenantName");

			if (log.isInfoEnabled()) {
				log.info("查询网点参数: siteCodeOrName = " + siteCodeOrName + " tenantName = " + tenantName);
			}

			site.setSiteCode(siteCodeOrName);
			site.setTenantName(tenantName);
		}
		List<Site> sites = siteService.getSiteAllByTenantId(site);
		if (log.isInfoEnabled()) {
			log.info("网点信息结果：sites = " + sites.size());
		}
		resp.setMain(sites);
		return resp;
	}

}
