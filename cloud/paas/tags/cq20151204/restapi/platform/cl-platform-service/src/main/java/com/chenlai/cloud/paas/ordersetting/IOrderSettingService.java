/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ordersetting;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * Service接口
 *
 * @auther vincent.deng
 */
public interface IOrderSettingService {

	/**
	 * 查找订单项目界面属性设置
	 *
	 * @param tenantId 租户ID
	 * @param boCode 订单业务编号
	 * @param businessType
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findBizField(Integer tenantId, String boCode, String businessType);

	/**
	 * 查找订单项目界面已保存的属性设置
	 *
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findOrderSet(Integer tenantId, String userId);

	/**
	 * 保存订单界面的属性设置
	 *
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @param paramslist 参数集合
	 * @return List<IDynamicEntity>
	 */
	public void saveOrderSet(Integer tenantId, String userId, List<Map<String, Object>> paramslist);

}
