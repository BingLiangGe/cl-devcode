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
public interface ISendMonitorService {
	List<StowageMonitorDetail> findStowageMonitor(StowageMonitorDetail stowageMonitor);

	List<StowageMonitorDetail> findStowageDetail(StowageMonitorDetail stowageMonitor);

	public List<IDynamicEntity> findTransitDetail(Integer tenantId, Map<String, Object> simpleCriteria);

	public List<StowageMonitorDetail> findStowageNoTransit(Integer tenantId, Map<String, Object> simpleCriteria);

	public List<IDynamicEntity> findTransitNotStowageDetail(Integer tenantId, Map<String, Object> simpleCriteria);
}
