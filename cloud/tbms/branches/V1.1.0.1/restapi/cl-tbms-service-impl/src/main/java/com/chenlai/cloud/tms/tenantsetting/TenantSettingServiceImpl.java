/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.tenantsetting;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 租户参数设置Service实现类
 *
 * @author jerry.chen
 */
@Service("tenantSettingService")
public class TenantSettingServiceImpl implements ITenantSettingService {

	@Autowired
	private ITenantSettingDao tenantSettingDao;

	@Override
	public void update(TenantSetting tenantSetting) {
		tenantSettingDao.update(tenantSetting);
	}

	@Override
	public List<TenantSetting> find(Integer tenantId) {
		return tenantSettingDao.find(tenantId);
	}

}
