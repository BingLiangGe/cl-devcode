/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.dao;

import java.util.Map;

import com.chenlai.cloud.wms.IWbmsMarker;

/**
 * 出货扫描DAO
 *
 * @author Bill XU
 */
public interface IStockOutScanDao extends IWbmsMarker {

	/**
	 * 出货扫描数据保存
	 *
	 * @param stockOutScanDatas
	 * @return
	 */
	public void stockOutDataCommit(Map<String, Object> param);
}
