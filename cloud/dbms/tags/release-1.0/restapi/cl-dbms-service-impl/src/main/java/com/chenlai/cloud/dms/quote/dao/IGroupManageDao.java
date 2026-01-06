/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.quote.dao;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 客户组维护Dao
 *
 * @author hardy.cui
 */
public interface IGroupManageDao extends IDbmsMarker {

	void save(IDynamicEntity entity);

	List<DynamicEntity> findGroupInfo(Map<String, Object> params);

	void update(IDynamicEntity entity);

	void delete(IDynamicEntity entity);

}
