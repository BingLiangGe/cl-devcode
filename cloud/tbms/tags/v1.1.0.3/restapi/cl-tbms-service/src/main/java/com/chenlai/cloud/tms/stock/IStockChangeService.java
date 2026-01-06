/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stock;


/**
 * 库存异动业务类
 *
 * @author jerry.chen
 */
public interface IStockChangeService {

	public static final Integer WAYBILL_ADD = 11;// 收货库存增加

	public static final Integer WAYBILL_MIN = 12;// 收货库存减少

	public static final Integer STOWAGE_ADD = 21;// 配载库存增加

	public static final Integer STOWAGE_MIN = 22;// 配载库存减少

	public static final Integer ARRIVE_ADD = 31;// 到货库存增加

	public static final Integer ARRIVE_MIN = 32;// 到货库存减少

	public static final Integer DELIVERY_ADD = 41;// 送货变更库存增加

	public static final Integer DELIVERY_MIN = 42;// 送货变更库存减少

	/**
	 * 登记库存异动信息
	 *
	 * @param stockChange
	 */
	public void save(StockChange stockChange);
}
