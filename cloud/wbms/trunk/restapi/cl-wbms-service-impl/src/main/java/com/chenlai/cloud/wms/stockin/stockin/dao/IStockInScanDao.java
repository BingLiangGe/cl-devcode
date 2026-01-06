/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.stockin.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;
import com.chenlai.cloud.wms.stockin.stockin.entity.StockInScanExtended;

/**
 * PDA上架上传DAO
 *
 * @author Bill Xu
 *
 */
public interface IStockInScanDao extends IWbmsMarker {

	// 保存PDA端上传的上架烧苗信息
	public void commitGoodsFromPda(Map<String, Object> params);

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
	public List<IDynamicEntity> findWarehouseCodeByCriteria(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("orderId") Integer orderId, @Param("goodsId") Integer goodsId);

	/**
	 *
	 * TODO.查询上架扫描表的统计数据（以后增加查询条件）
	 *
	 * @param tenantId 租户ID
	 * @return 返回统计数据
	 */
	public List<StockInScanExtended> findStockInScanCountByCriteria(@Param("tenantId") Integer tenantId);

	/**
	 *
	 * 查询扫描表一个订单的商品明细数据
	 *
	 * @param tenantId 租户ID
	 * @param orderId 订单编号
	 *
	 * @return 商品明细数据列表
	 */
	public List<StockInScanExtended> findStockInScanDetailForAffirm(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);

	/**
	 *
	 * 查询仓库明细表中的商品数据
	 *
	 * @param tenantId 租户ID
	 * @param orderId 订单编号
	 * @return 商品明细数据
	 */
	public List<StockInScanExtended> findStockDetailForAffirm(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);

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
	public void delete(@Param("tenantId") Integer tenantId, @Param("goodsNo") String goodsNo, @Param("branchCode") String branchCode);

	/**
	 *
	 * 根据GoodsNo查询实际上架货物数量
	 *
	 * @param tenantId 租户Id
	 * @param orderId 订单号
	 * @return
	 */
	public Integer findCountByGoodsNo(@Param("tenantId") Integer tenantId, @Param("goodNos") List<String> goodNos);
}
