/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * TODO
 * 
 * @author chenlai0030
 */
public interface IArriveMonitorService {
	List<StowageMonitorDetail> findStowageMonitor(StowageMonitorDetail stowageMonitor);

	List<IDynamicEntity> findArriveTransitDetail(Integer tenantId, Map<String, Object> simpleCriteria);

	List<StowageMonitorDetail> findArriveStowageNoTransit(Integer tenantId, Map<String, Object> simpleCriteria);

	List<IDynamicEntity> findArriveTransitNotStowageDetail(Integer tenantId, Map<String, Object> simpleCriteria);
}
