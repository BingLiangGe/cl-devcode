/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.tenantsetting;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 租户参数设置Controller
 *
 * @author jerry.chen
 */

@RestController
@RequestMapping("/tenantsetting")
public class TenantSettingController {

	@Autowired
	private ITenantSettingService tenantSettingService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<TenantSetting> save(@RequestBody StaticExchangeEntity<TenantSetting> entity) {

		if (log.isInfoEnabled()) {
			log.info("修改租户参数设置");
		}

		if (entity == null || entity.getMain() == null || entity.getMain().size() == 0) {
			throw new CLException("t0002");
		}

		TenantSetting tenantSetting = entity.getMain().get(0);
		tenantSettingService.update(tenantSetting);
		Map<String, Object> success = new HashMap<String, Object>();
		success.put("success", MessageHelper.getMessage("p1032"));
		entity.setExtraInfo(success);
		return entity;
	}

	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity<TenantSetting> findAll(@RequestBody StaticExchangeEntity<TenantSetting> condition) {

		if (log.isInfoEnabled()) {
			log.info("查询租户参数设置");
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId() == 0 ? null : userSession.getTenantId();
		List<TenantSetting> tenantSettings = tenantSettingService.find(tenantId);
		StaticExchangeEntity<TenantSetting> entity = new StaticExchangeEntity<TenantSetting>();
		entity.setMain(tenantSettings);
		return entity;
	}

}
