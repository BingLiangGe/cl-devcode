/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.pickup.service;

import java.util.List;

import com.chenlai.cloud.wms.stockout.pickup.entity.PickListDetail;

/**
 * 商品详情Service
 *
 * @author swing.luo
 */
public interface IPickListDetailService {

	/**
	 *
	 * 批量新增拣货详情
	 *
	 * @param detailList
	 */
	public void insertList(List<PickListDetail> detailList);

	/**
	 * 
	 * 查询拣货清单详细信息
	 *
	 * @param tenantId 租户id
	 * @param pickUpListId 拣货单id
	 * @return
	 */
	public List<PickListDetail> getDetailsById(Integer tenantId, String pickUpListId);

	/**
	 * 
	 * 根据出库id查询拣货清单详细信息
	 *
	 * @param tenantId 租户id
	 * @param orderId 出库单id
	 * @return
	 */
	public List<PickListDetail> getDetailsByOrderId(Integer tenantId, Integer orderId);

	/**
	 * 
	 * 根据出库单删除及拣货清单数据
	 *
	 * @param tenantId 租户id
	 * @param orderId 出库单id
	 */
	public void deleteByOrderId(Integer tenantId, Integer orderId);
}
