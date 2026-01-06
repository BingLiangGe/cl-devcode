/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.quote.customergroup;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 客户组Dao
 *
 * @author wolf.lang
 */
public interface IGroupManageDao extends ITbmsMarker {

	void save(IDynamicEntity entity);

	List<DynamicEntity> findGroupInfo(Map<String, Object> params);

	void update(IDynamicEntity entity);

	void delete(IDynamicEntity entity);

}
