/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockout.order.service;

import java.util.List;

import com.chenlai.cloud.wms.stockout.order.entity.StockOutScan;

/**
 * 出货扫描数据上传接口
 *
 * @author Bill XU
 */
public interface IStockOutScanService {

	/**
	 * 上传出货扫描数据
	 * 
	 * @param stockOutScanDatas
	 */
	public void stockOutDataCommit(List<StockOutScan> stockOutScanDatas);
}
