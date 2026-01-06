/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.pickup.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickList;

/**
 * 商品详情dao
 *
 * @author swing.luo
 */
public interface IPickListDao extends IWbmsMarker {

	/**
	 *
	 * 新增拣货清单
	 *
	 * @param packList 拣货数据
	 */
	public void insert(PickList pickList);

	/**
	 *
	 * 根据出库订单号查询清单
	 *
	 * @param tenantId 租户id
	 * @param orderId 出库单id
	 * @return
	 */
	public List<PickList> getPickListByOrderId(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);

	/**
	 *
	 * 根据出库单删除及拣货清单数据
	 *
	 * @param tenantId 租户id
	 * @param orderId 出库单id
	 */
	public void deleteByOrderId(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);
}
