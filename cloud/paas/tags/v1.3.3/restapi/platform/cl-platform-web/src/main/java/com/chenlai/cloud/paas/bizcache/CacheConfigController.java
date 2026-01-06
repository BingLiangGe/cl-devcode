/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizcache.entity.CacheConfig;
import com.chenlai.cloud.paas.bizcache.service.ICacheConfigService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 缓存配置表的操作入口类
 *
 * @auther Terry.Zhong
 */
@RestController
@RequestMapping("/cacheconfig")
public class CacheConfigController {
	@Autowired
	private ICacheConfigService cacheConfigService;

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<CacheConfig> save(@RequestBody StaticExchangeEntity<CacheConfig> condition) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<CacheConfig> list = condition.getMain();
		if (list != null && list.size() > 0) {
			// 填充当前租户ID
			for (CacheConfig cacheConfig : list) {
				cacheConfig.setTenantId(tenantId);
			}

			cacheConfigService.save(list);
		}

		return condition;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<CacheConfig> query() {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 查询实体对象
		CacheConfig query = new CacheConfig();
		query.setTenantId(tenantId);

		List<CacheConfig> rows = cacheConfigService.find(query);
		StaticExchangeEntity<CacheConfig> datas = new StaticExchangeEntity<CacheConfig>();
		datas.setMain(rows);

		return datas;
	}
}
