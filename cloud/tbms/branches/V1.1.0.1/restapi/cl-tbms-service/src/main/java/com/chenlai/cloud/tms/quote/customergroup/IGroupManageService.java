/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.quote.customergroup;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 客户组管理Service
 *
 * @author wolf.lang
 */
public interface IGroupManageService {

	/**
	 * 保存
	 *
	 * @param tenantId 租户id
	 * @param BranchCode
	 * @param main 页面的数据
	 */
	void save(Integer tenantId, String BranchCode, List<? extends IDynamicEntity> main);

	/**
	 * 查询用户组信息
	 *
	 * @param tenantId 租户id
	 * @param BranchCode
	 * @param customerName 客户名称
	 * @return
	 */
	List<DynamicEntity> findGroupInfo(Integer tenantId, String BranchCode, Object customerName);

}
