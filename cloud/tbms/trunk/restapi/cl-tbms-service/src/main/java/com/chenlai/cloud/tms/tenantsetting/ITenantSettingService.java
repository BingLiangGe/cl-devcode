/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.tenantsetting;

import java.util.List;

/**
 * 租户参数设置service接口
 *
 * @author jerry.chen
 */
public interface ITenantSettingService {

	/**
	 * 修改租户参数设置
	 *
	 * @param tenantSetting - 参数实体类
	 */
	public void update(TenantSetting tenantSetting);

	/**
	 * 根据租户ID查找参数设置
	 *
	 * @param tenantId - 租户ID
	 * @return List<TenantSetting>
	 */
	public List<TenantSetting> find(Integer tenantId);

}
