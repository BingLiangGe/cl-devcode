/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.prestockin.dao;

import java.util.List;
import java.util.Set;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.prestockin.entity.PreStockInScan;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;

/**
 * PDA收货上传
 *
 * @author Bill Xu
 *
 */
public interface IPreStockInScanDao extends IWbmsMarker {

	// 保存PDA端上传的收货烧苗信息
	public void commitStockInScanDatas(@Param("preStockInScans") List<PreStockInScan> preStockInScans);

	/**
	 * 查询收货扫描
	 *
	 * @param scan 对象参数的传入
	 * @return
	 */
	public List<Scan> findPreStockInScan(Scan scan);

	/**
	 * 根据租户ID与条码、所属仓库删除收货扫描
	 *
	 * @param tenantId 租户ID
	 * @param goodsNo 条码
	 * @param branchCode 所属仓库
	 */
	public void delete(@Param("tenantId") Integer tenantId, @Param("goodsNo") String goodsNo, @Param("branchCode") String branchCode);

	/**
	 *
	 * 根据orderId获取实际收货数量
	 *
	 * @param tenantId 租户id
	 * @param orderId 订单id
	 * @return
	 */
	public int findPreSumByOrderId(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);

	/**
	 * 
	 * 根据goodsNos查询
	 *
	 * @param tenantId 租户id
	 * @param customerId 客户id
	 * @param goodsNos 货物编码集合
	 * @return
	 */
	public List<PreStockInScan> findByGoodsNos(@Param("tenantId") Integer tenantId, @Param("customerId") Integer customerId,
			@Param("goodsNos") Set<String> goodsNos);

	/**
	 * 
	 * 根据goodsNo查询
	 *
	 * @param tenantId 租户id
	 * @param customerId 客户id
	 * @param goodsNo 货物编码
	 * @return
	 */
	public PreStockInScan findByGoodsNo(@Param("tenantId") Integer tenantId, @Param("goodsNo") String goodsNo);
}
