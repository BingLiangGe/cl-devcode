/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 签收监控DAO
 * 
 * @author wolf.lang
 */
public interface ISignMonitorDao extends ITbmsMarker {

	List<Map<String, Object>> findSignedInfo(Map<String, Object> simpleCriteria);

	List<Map<String, Object>> findUnSignInfo(Map<String, Object> simpleCriteria);

	List<IDynamicEntity> findWaybillInfo(Map<String, Object> simpleCriteria);

	List<Map<String, Object>> findDeliverInfo(Map<String, Object> simpleCriteria);

	List<Map<String, Object>> findUnDeliverInfo(Map<String, Object> simpleCriteria);

}
