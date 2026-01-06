/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 物料申请审核接口
 *
 * @author wolf.lang
 */
public interface IMaterialApplicationAuditService {

	List<IDynamicEntity> findMaterialApplication(Map<String, Object> simpleCriteria);

	void updateMaterialApplication(Map<String, Object> extraInfo, List<? extends IDynamicEntity> dataList);

}
