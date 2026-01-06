/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stock;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 库存异动DAO接口
 *
 * @author jerry.chen
 */
public interface IStockChangeDao extends ITbmsMarker {

	/**
	 * 登记库存异动信息
	 *
	 * @param stockChange
	 */
	public void save(StockChange stockChange);
}
