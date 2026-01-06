/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.warehouse.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.warehouse.dao.IWarehouseSequenceDao;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseSequence;

/**
 * 库位号线路序列实现类
 * 
 * @author swing.luo
 */
@Service("warehouseSequenceService")
public class WarehouseSequenceServiceImpl implements IWarehouseSequenceService {

	@Autowired
	private IWarehouseSequenceDao warehouseSequenceDao;

	@Override
	public List<WarehouseSequence> queryWarehouseSequence(WarehouseSequence model) {
		return warehouseSequenceDao.queryWarehouseSequence(model);
	}

}
