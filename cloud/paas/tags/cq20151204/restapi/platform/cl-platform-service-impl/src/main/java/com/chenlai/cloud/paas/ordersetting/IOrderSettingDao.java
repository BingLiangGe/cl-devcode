/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ordersetting;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 业务动作Dao
 *
 * @author swing.luo
 */
public interface IOrderSettingDao extends IPaasMarker {

	/**
	 *
	 * 根据租户id，bocode 查找业务对象属性
	 *
	 * @param tenantId 租户id
	 * @return 业务动作列表
	 */
	List<IDynamicEntity> findBizField(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "businessType") String businessType);

	/**
	 *
	 * 查找订单已保存的业务对象属性
	 *
	 * @param tenantId 租户id
	 * @return 业务动作列表
	 */
	List<IDynamicEntity> findOrderSet(@Param(value = "tenantId") Integer tenantId, @Param(value = "userId") String userId);

	/**
	 *
	 * 更新订单 保存的项目属性设置
	 *
	 * @param tenantId 租户id
	 * @return 业务动作列表
	 */
	int updateOrderSet(Map<String, Object> set);

	/**
	 *
	 * 保存 订单 项目属性设置
	 *
	 * @param set 设置参数
	 * @return 业务动作列表
	 */
	void saveOrderSet(Map<String, Object> set);

}
