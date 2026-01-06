/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockin.service;

import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;

/**
 * 上架确认清单接口
 *
 * @author abin.ge
 */
public interface IStockInConfirmService {

	// @@check 参数不明确，关键参数应列出- Tony
	/**
	 *
	 * 上架确认清单
	 *
	 * @param params 携带页面传递过来的参数 params
	 * @return
	 */
	public DynamicExchangeEntity findStockInConfirmDetail(Map<String, Object> params);

	/**
	 *
	 * 根据从页面当中传递过来的params获取订单信息
	 *
	 * @param orderId
	 * @return
	 */
	public DynamicExchangeEntity findById(Integer tenantId, Integer orderId);

}
