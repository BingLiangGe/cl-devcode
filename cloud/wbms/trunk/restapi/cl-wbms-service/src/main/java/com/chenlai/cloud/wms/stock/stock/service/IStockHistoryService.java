/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.service;

import java.util.List;

import com.chenlai.cloud.wms.stock.stock.entity.StockHistory;

/**
 * 库位货物历史记录Service
 *
 * @author swing.luo
 */
public interface IStockHistoryService {

	/**
	 *
	 * 批量保存 库位货物历史记录表 ，会判断货物是否存在2条历史记录，如存在两条将删除时间较久一条记录
	 *
	 * @param stockHistoryList
	 */
	public void saveList(List<StockHistory> stockHistoryList);

	/**
	 *
	 * 根据货物id查找最近的历史仓位信息
	 *
	 * @param goodsId
	 * @return
	 */
	public List<StockHistory> getGoodsHistory(Integer goodsId);
}
