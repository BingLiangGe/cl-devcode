/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.stock.stock.dao.IStockHistoryDao;
import com.chenlai.cloud.wms.stock.stock.entity.StockHistory;

/**
 * 库位货物历史记录Service
 *
 * @author swing.luo
 */
@Service("stockHistoryService")
public class StockHistoryServiceImpl implements IStockHistoryService {

	@Autowired
	private IStockHistoryDao stockHistoryDao;

	@Override
	public void saveList(List<StockHistory> stockHistoryList) {
		StockHistory stockHistory = null;
		// 货物历史库存对象
		StockHistory goodsStockHistory = null;
		// 货物的历史记录
		List<StockHistory> goodsStockHistoryList = null;
		// 需要删除的历史记录编号集合
		List<Integer> deleteHistoryIds = new ArrayList<Integer>();
		Integer stockCount = stockHistoryList.size();
		for (int i = 0; i < stockCount; i++) {
			stockHistory = stockHistoryList.get(i);
			goodsStockHistoryList = stockHistoryDao.getGoodsHistory(stockHistory.getGoodsId());
			if (goodsStockHistoryList != null && goodsStockHistoryList.size() > 1) {
				// 获取最后一条记录删除
				goodsStockHistory = goodsStockHistoryList.get(goodsStockHistoryList.size() - 1);
				deleteHistoryIds.add(goodsStockHistory.getHistoryId());
			}
		}
		// 需要清楚的历史记录
		if (!deleteHistoryIds.isEmpty()) {
			stockHistoryDao.deleteByHistoryIds(deleteHistoryIds);
		}
		// 批量新增库位信息
		stockHistoryDao.insertList(stockHistoryList);
	}

	@Override
	public List<StockHistory> getGoodsHistory(Integer goodsId) {
		return stockHistoryDao.getGoodsHistory(goodsId);
	}
}
