/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.pickup.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickListDetail;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickUpSum;

/**
 * 商品详dao
 *
 * @author swing.luo
 */
public interface IPickListDetailDao extends IWbmsMarker {
	/**
	 *
	 * 批量新增拣货详情
	 *
	 * @param detailList 拣货清单数据
	 */
	public void insertList(@Param("list") List<PickListDetail> detailList);

	/**
	 * 查询拣货概要信息
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param pickUpListId
	 * @param pickUpDate
	 * @return Bill XU
	 *
	 */
	public List<PickUpSum> getPickUpSummary(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("pickListCode") String pickListCode, @Param("pickUpDate") String pickUpDate);

	/**
	 * 查询拣货详细清单
	 *
	 * @param pickUpListId
	 * @return
	 * @author Bill XU
	 */
	public List<PickListDetail> getDetailsById(@Param("tenantId") Integer tenantId, @Param("pickUpListId") String pickUpListId);

	/**
	 *
	 * 根据出库id查询拣货清单详细信息
	 *
	 * @param tenantId 租户id
	 * @param orderId 出货订单
	 * @return
	 * @author Swing.luo
	 */
	public List<PickListDetail> getDetailsByOrderId(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);

	/**
	 *
	 * 根据出库单删除及拣货清单数据
	 * 
	 * @param tenantId 租户id
	 * @param orderId 出库订单号
	 */
	public void deleteByOrderId(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);
}
