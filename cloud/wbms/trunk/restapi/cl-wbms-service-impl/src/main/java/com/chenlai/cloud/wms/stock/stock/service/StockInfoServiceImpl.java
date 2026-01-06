/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.stock.stock.dao.IStockInfoDao;
import com.chenlai.cloud.wms.stock.stock.entity.StockInfo;

/**
 * 库位信息
 * 
 * @author swing.luo
 */
@Service("stockInfoService")
public class StockInfoServiceImpl implements IStockInfoService {

	@Autowired
	private IStockInfoDao stockInfoDao;

	@Override
	public void insertList(List<StockInfo> stockInfoList) {
		stockInfoDao.insertList(stockInfoList);
	}

	@Override
	public void update(StockInfo stockInfo) {
		stockInfoDao.update(stockInfo);
	}
}
