/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.stockout.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.IWbmsMarker;

/**
 * 下架确认Dao接口
 *
 * @author abin.ge
 */
public interface IStockoutConfirmDao extends IWbmsMarker {

	/**
	 *
	 * 下架确认清单查询
	 *
	 * @param params 携带页面传递过来的参数 params
	 * @return
	 */
	public List<IDynamicEntity> findStockOutConfirmDetail(Map<String, Object> params);

	/**
	 *
	 * 根据拣货单ID查询拣货清单数据列表
	 *
	 * @param pickListId 出库订单ID
	 * @param tenantId 租户ID
	 * @return
	 */
	public List<IDynamicEntity> findPickListGoodsByOrderId(@Param("pickListId") Integer pickListId, @Param("tenantId") Integer tenantId);

	/**
	 *
	 * 根据拣货单ID查询PDA下架扫描清单数据列表
	 *
	 * @param pickListId 出库订单ID
	 * @param tenantId 租户ID
	 * @return
	 */
	public List<IDynamicEntity> findPdaScanListGoodsByOrderId(@Param("pickListId") Integer pickListId, @Param("tenantId") Integer tenantId);

	/**
	 *
	 * 根据租户ID和所属网点条件查询库存商品数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属网店
	 * @return
	 */
	public List<IDynamicEntity> findStockDetailAllGoods(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 *
	 * 根据库位号(warehousecode),seqno,goodsid条件删除库存明细中对应存储商品记录
	 *
	 * @param goodsObj 库存明细中对应商品数据
	 */
	public void deleteStockDetailByPickListGoods(Map<String, Object> goodsObj);

	/**
	 *
	 * 根据拣货单ID将对应出库单状态更新为(2:已确认状态)
	 *
	 * @param pickListId 拣货单Id
	 * @param state 已确认状态
	 * @param tenantId 租户ID
	 */
	public void updateStockOutOrderConfirm(@Param("pickListId") Integer pickListId, @Param("state") Integer state, @Param("tenantId") Integer tenantId);

	/**
	 *
	 * 根据拣货单ID将对应出库单状态更新为(2:已确认状态)
	 *
	 * @param map 拣货单Id
	 * @return
	 */
	public List<IDynamicEntity> findStockDetailGoodsForWarehouseCodes(Map<String, Object> map);

	/**
	 *
	 * 根据拣货单ID将对应出库单状态更新为(2:已确认状态)
	 *
	 * @param map 库存明细ID,需要更改序号条件
	 * @return
	 */
	public void updateStockDetailSeqNo(Map<String, Object> map);

}
