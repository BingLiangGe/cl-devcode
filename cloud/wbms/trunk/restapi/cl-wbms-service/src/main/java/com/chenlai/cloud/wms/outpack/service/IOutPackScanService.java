/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.outpack.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.wms.stockout.order.entity.PackScan;

/**
 * 装箱扫描服务接口
 *
 * @author Bill XU
 */
public interface IOutPackScanService {

	/**
	 * 保存装箱扫描数据
	 *
	 * @param outPackScans
	 */
	public void commitOutPack(List<PackScan> outPackScans);

	// @@check 缺失tenantId参数 - Tony
	/**
	 * 统计出库订单已经装箱的数量
	 *
	 * @param orderId
	 * @return
	 */
	public List<Map<String, Object>> findOutPackCountByOrderId(String orderId);
}
