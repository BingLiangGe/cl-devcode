/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stock;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 库存DAO接口
 *
 * @author jerry.chen
 */
public interface IStockDao extends ITbmsMarker {

	/**
	 * 库存查询
	 *
	 * @param stock - 库存实体
	 * @return List<Stock>
	 */
	public List<Stock> findStock(Stock stock);

	/**
	 * 减去库存
	 *
	 * @param stockId quantity 作为参数
	 */
	public void decreaseStock(@Param("stockId") int stockId, @Param("quantity") int quantity);

	/**
	 * 查询库存
	 *
	 * @param Stock 库存对象作为参数
	 * @return boolean 布尔结果
	 */
	public Stock findStockByWayBillNo(Stock stock);

	/**
	 * 库存查询
	 *
	 * @param stock - 库存实体
	 * @return List<Stock>
	 */
	public List<Stock> findStockByEntity(Stock stock);

	/**
	 * 减库存同时增加配载数量
	 *
	 * @param stock - 库存实体<br>
	 *            必要条件：tenantId,branchCode,wayBillNo,billDetailId,quantity(要修改的数量)
	 */
	public void updateStockAddStowageCount(Stock stock);

	/**
	 * 减配载数量同时增加已派送数量
	 *
	 * @param stock - 库存实体,必要条件：tenantId,branchCode,wayBillNo,billDetailId,quantity(要修改的数量)
	 */
	public void updateStockAddDispatchedCount(Stock stock);

	/**
	 *
	 * 插入一条库存信息
	 *
	 * @param stock
	 */
	public void insertStock(Stock stock);

	/**
	 * 查询库存表的所在网点编号
	 *
	 * @param stock
	 * @return
	 */
	public List<Stock> findStockBranchCode(Stock stock);

	/**
	 * 根据租户ID、运单编号及运单明细ID更新库存信息
	 *
	 * @param stock
	 */
	public void updateStock(Stock stock);

	/**
	 * 根据租户ID、运单编号及运单明细ID删除库存信息
	 *
	 * @param stock
	 */
	public void deleteStock(Stock stock);

	/**
	 * 根据租户ID及运单号删除
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单号
	 */
	public void deleteStockByTenantIdAndWaybillNo(@Param(value = "tenantId") Integer tenantId, @Param(value = "wayBillNo") String wayBillNo);

	/**
	 * 根据租户ID、网点编号、运单编号、运单明细ID查找库存
	 *
	 * @param stock
	 * @return stock
	 */
	public Stock findStockByBillDetailId(Stock stock);

	/**
	 * 根据租户ID、网点编号、运单编号、运单明细ID查找库存
	 *
	 * @param stock
	 * @return stock
	 */
	public List<Stock> findStockListByBillDetailId(Stock stock);

	/**
	 * 根据租户ID、运单明细ID、修改库存预配载数量
	 *
	 * @param tenantID
	 * @param billDetailId
	 * @param quantity
	 */
	public void updateStockAddPreStowageCount(@Param("tenantId") Integer tenantId, @Param("billDetailId") Integer billDetailId,
			@Param("quantity") Integer quantity, @Param("stockBranch") String stockBranch);

	/**
	 * 减库存数量同时增加已派送数量
	 *
	 * @param stock - 库存实体<br>
	 *            必要条件：tenantId,branchCode,wayBillNo,billDetailId,quantity(要修改的数量)
	 */
	public void updateCurrStockAddDispatchedCount(Stock stock);

	/**
	 * 依据运单号和网点查找库存信息
	 *
	 * @param tenantId - 租户ID
	 * @param wayBillNo - 运单号
	 * @param branchCode - 网点编号
	 * @return List<Stock>
	 */
	public List<Stock> findStockByWayBillNoBranchCode(@Param(value = "tenantId") Integer tenantId, @Param(value = "wayBillNo") String wayBillNo,
			@Param(value = "branchCode") String branchCode);

	/**
	 * 只更新库存
	 *
	 * @param stock 库存查询条件
	 */
	public void updateCurrStock(Stock stock);

	/**
	 *
	 * 查询一个运单存在于几个网点库存
	 *
	 * @param wayBillNo
	 * @return 网点个数
	 */
	public Integer findCountBranchByWayBillNo(@Param("tenantId") Integer tenantId, @Param("wayBillNo") String wayBillNo);

	/**
	 * 更细派送数量
	 *
	 * @param stock
	 */
	public void updateDispatchedCount(Stock stock);

	/**
	 * 通过 租户id和运单编号查询出所有的库存
	 *
	 * @param tenantId
	 * @param wayBillNo
	 * @param branchCode
	 * @return
	 */
	public List<Stock> findStockByWayBillNoOnly(@Param("tenantId") int tenantId, @Param("wayBillNo") String wayBillNo,
			@Param("branchCode") String branchCode);
}
