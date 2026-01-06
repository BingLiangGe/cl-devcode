/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.stock.stock.dao.IStockTransationDao;
import com.chenlai.cloud.wms.stock.stock.entity.StockTransation;
import com.chenlai.cloud.wms.stock.stock.entity.StockTransationStatistics;

/**
 * 入库出库台帐实现类
 * 
 * @author swing.luo
 */
@Service("stockTransationService")
public class StockTransationServiceImpl implements IStockTransationService {

	@Autowired
	private IStockTransationDao stockTransationDao;

	@Override
	public List<StockTransationStatistics> getStockTransationStatistics(Map<String, Object> conditionMap) {
		return stockTransationDao.getStockTransationStatistics(conditionMap);
	}

	@Override
	public void insertList(List<StockTransation> stockTransationList) {
		stockTransationDao.insertList(stockTransationList);
	}

}
