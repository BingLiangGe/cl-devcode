/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockin.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.stockin.stockin.dao.IStockInConfirmDao;

/**
 * 上架确认service服务实现类
 * 
 * @author abin.ge
 */
@Service("StockInConfirmService")
public class StockInConfirmServiceImpl implements IStockInConfirmService {

	@Autowired
	private IStockInConfirmDao stockInConfirmDao;

	@Override
	public DynamicExchangeEntity findStockInConfirmDetail(Map<String, Object> params) {
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		List<IDynamicEntity> result = stockInConfirmDao.findStockInConfirmDetail(params);
		entity.setMain(result);
		return entity;
	}

	@Override
	public DynamicExchangeEntity findById(Integer tenantId, Integer orderId) {
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		if (null != tenantId && null != orderId) {
			result = stockInConfirmDao.findById(tenantId, orderId);
		}
		entity.setMain(result);
		return entity;
	}

}
