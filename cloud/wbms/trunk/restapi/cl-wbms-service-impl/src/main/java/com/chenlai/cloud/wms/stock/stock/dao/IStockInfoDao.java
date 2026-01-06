/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.dao;

import java.util.List;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stock.stock.entity.StockInfo;

/**
 * 库位信息
 *
 * @author swing.luo
 */
public interface IStockInfoDao extends IWbmsMarker {

	/**
	 *
	 * 批量保存当前 库位信息
	 *
	 * @param stockInfoList
	 */
	public void insertList(List<StockInfo> stockInfoList);

	/**
	 *
	 * 修改库位信息
	 *
	 * @param stockInfo
	 */
	public void update(StockInfo stockInfo);

}
