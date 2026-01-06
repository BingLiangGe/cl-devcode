/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 物料申请审核DAO
 *
 * @author wolf.lang
 */
public interface IMaterialApplicationAuditDao extends ITbmsMarker {

	List<IDynamicEntity> findMaterialApplication(Map<String, Object> simpleCriteria);

	void updateMaterialApplication(Map<String, Object> extraInfo);

}
