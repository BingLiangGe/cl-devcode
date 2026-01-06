/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stock.stock.entity.StockHistory;

/**
 * 库位货物历史记录Service
 *
 * @author swing.luo
 */
public interface IStockHistoryDao extends IWbmsMarker {

	/**
	 *
	 * 批量保存 库位货物历史记录表
	 *
	 * @param stockHistoryList
	 */
	public void insertList(@Param("list") List<StockHistory> stockHistoryList);

	/**
	 *
	 * 根据货物id查找最近的历史仓位信息
	 *
	 * @param goodsId
	 * @return
	 */
	public List<StockHistory> getGoodsHistory(Integer goodsId);

	// @@check 缺失tenantid参数 - Tony
	/**
	 *
	 * 根据库位历史id删除
	 *
	 * @param historyIds
	 */
	public void deleteByHistoryIds(@Param("list") List<Integer> historyIds);
}
