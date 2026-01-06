/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockin.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;

/**
 * 上架确认Dao接口
 *
 * @author abin.ge
 */
public interface IStockInConfirmDao extends IWbmsMarker {

	/**
	 *
	 * 上架确认清单查询
	 *
	 * @param params 携带页面传递过来的参数 params
	 * @return
	 */
	public List<IDynamicEntity> findStockInConfirmDetail(Map<String, Object> params);

	/**
	 *
	 * 根据订单id生成入库单
	 *
	 * @param tenantId
	 * @param orderId
	 * @return
	 */
	public List<OrderGoods> getGenerateListGoods(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);

	/**
	 *
	 * 根据id生成入库单
	 *
	 * @param orderId
	 * @return
	 */
	public List<IDynamicEntity> findById(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);
}
