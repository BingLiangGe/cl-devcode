/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 到货监控发货监控Dao
 * 
 * @author Elvis.cai
 */
public interface ISendMonitorDao extends ITbmsMarker {
	List<StowageMonitorDetail> findSendMonitor(StowageMonitorDetail stowageMonitor);

	List<StowageMonitorDetail> findStowageDetail(StowageMonitorDetail stowageMonitor);

	List<IDynamicEntity> stowageTransitDetail(Map<String, Object> simpleCriteria);

	// 到货Dao
	// 到货统计
	List<StowageMonitorDetail> findArriveMonitor(StowageMonitorDetail stowageMonitor);

	// 到货卸车扫描数据
	List<IDynamicEntity> arriveTransitDetail(Map<String, Object> simpleCriteria);

	// 到货卸车已装载，已扫描数据
	List<StowageMonitorDetail> findArriveStowageDetail(StowageMonitorDetail stowageMonitor);

}
