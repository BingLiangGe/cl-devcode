/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 签收监控接口
 * 
 * @author wolf.lang
 */
public interface ISignMonitorService {

	List<IDynamicEntity> findSignInfo(Map<String, Object> simpleCriteria);

	List<IDynamicEntity> findWaybillInfo(Map<String, Object> simpleCriteria);
}
