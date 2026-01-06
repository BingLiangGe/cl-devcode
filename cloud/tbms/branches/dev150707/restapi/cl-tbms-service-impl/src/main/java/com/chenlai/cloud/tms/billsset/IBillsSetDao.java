/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.billsset;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 单据设置DAO
 *
 * @author wolf.lang
 */
public interface IBillsSetDao extends ITbmsMarker {

	List<IDynamicEntity> findFields(Map<String, Object> params);

	void update(@Param("tenantId") Integer tenantId, @Param("fieldCode") String fieldCode, @Param("defaultValue") Object defaultValue);
}