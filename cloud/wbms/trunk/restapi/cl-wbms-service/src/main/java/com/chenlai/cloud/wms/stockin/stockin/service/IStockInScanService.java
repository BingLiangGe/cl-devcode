/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockin.service;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;
import com.chenlai.cloud.wms.stockin.stockin.entity.StockInScan;
import com.chenlai.cloud.wms.stockin.stockin.entity.StockInScanExtended;

/**
 * PDA收货扫描信息
 *
 * @author Bill Xu
 */
public interface IStockInScanService {

	/**
	 * PDA收货扫描确认
	 *
	 * @param stockInScans
	 */
	public void commitGoodsFromPda(List<StockInScan> stockInScans);

	/**
	 *
	 * 查询pda表中对应的库位号
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param orderId 订单号
	 * @param goodsId 商品ID
	 * @return 返回库位号列表
	 */
	public List<IDynamicEntity> findWarehouseCodeByCriteria(Integer tenantId, String branchCode, Integer orderId, Integer goodsId);

	/**
	 *
	 * 查询上架扫描表的统计数据
	 *
	 * @param tenantId 租户ID
	 * @return 返回统计数据
	 */
	public List<StockInScanExtended> findStockInScanCountByCriteria(Integer tenantId);

	/**
	 *
	 * 查询一个订单的商品明细数据
	 *
	 * @param tenantId 租户ID
	 * @param orderId 订单编号
	 *
	 * @return 商品明细数据列表
	 */
	public List<StockInScanExtended> findStockInScanDetailForAffirm(Integer tenantId, Integer orderId);

	/**
	 *
	 * 查询仓库明细表中的商品数据
	 *
	 * @param tenantId 租户ID
	 * @param orderId 订单编号
	 * @return 商品明细数据
	 */
	public List<StockInScanExtended> findStockDetailForAffirm(Integer tenantId, Integer orderId);

	/**
	 * 查询上架扫描
	 *
	 * @param scan 对象参数的传入
	 * @return
	 */
	public List<Scan> findStockInScan(Scan scan);

	/**
	 * 根据租户ID与条码、所属仓库删除上架扫描
	 *
	 * @param tenantId 租户ID
	 * @param goodsNo 条码
	 * @param branchCode 所属仓库
	 */
	public boolean delete(Integer tenantId, String goodsNo, String branchCode, Integer orderId);

	/**
	 *
	 * 上传上架数据并且更新库存
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属仓库
	 * @param customerId 客户id
	 * @param stockInScans 上架扫描数据
	 * @param stocks 库存数据
	 */
	public void commitDateAndUpdateStock(Integer tenantId, String branchCode, List<StockInScan> stockInScans, List<StockDetail> stockDetails);
}
