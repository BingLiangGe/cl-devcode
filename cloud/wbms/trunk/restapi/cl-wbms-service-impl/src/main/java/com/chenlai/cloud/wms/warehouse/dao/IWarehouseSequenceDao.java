/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.warehouse.dao;

import java.util.List;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseSequence;

/**
 * 库位号线路序列Dao
 *
 * @author swing.luo
 */
public interface IWarehouseSequenceDao extends IWbmsMarker {

	/**
	 *
	 * 根据条件查询库位线路的序列信息
	 *
	 * @param model
	 * @return
	 */
	public List<WarehouseSequence> queryWarehouseSequence(WarehouseSequence model);
}
