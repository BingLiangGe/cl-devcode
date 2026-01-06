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
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.StringUtil;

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
		condition.setErrorCode("p1037");
		condition.setErrorMessage(MessageHelper.getMessage("p1037"));

		List<CacheConfig> list = condition.getMain();
		boolean result = cacheConfigService.save(list);
		if (result) {
			condition.setErrorCode(null);
			condition.setErrorMessage(MessageHelper.getMessage("p1036"));
		}

		return condition;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<CacheConfig> query(@RequestBody StaticExchangeEntity<CacheConfig> condition) {
		// 产品编码
		String productCode = null;
		String location = null;
		if (condition.getSimpleCriteria() != null) {
			productCode = (String) condition.getSimpleCriteria().get("productCode");
			location = (String) condition.getSimpleCriteria().get("location");
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		// 查询实体对象
		CacheConfig query = new CacheConfig();
		query.setLocation(location);

		// 产品编码参数
		query.setProductCode(productCode);
		if (StringUtil.isNullOrEmpty(productCode)) {
			query.setProductCodes(userSession.getProductCodes());
		}

		List<CacheConfig> rows = cacheConfigService.find(query);
		StaticExchangeEntity<CacheConfig> datas = new StaticExchangeEntity<CacheConfig>();
		datas.setMain(rows);

		return datas;
	}
}
