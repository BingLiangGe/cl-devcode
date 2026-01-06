/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.billsset;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 单据设置接口
 *
 * @author wolf.lang
 */
public interface IBillsSetService {

	List<IDynamicEntity> findBills(Integer tenantId) throws Exception;

	void saveBillsSetInfo(Integer tenantId, List<? extends IDynamicEntity> data);

}
