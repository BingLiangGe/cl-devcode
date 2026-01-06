/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.prestockin.service;

import java.util.List;
import java.util.Set;

import com.chenlai.cloud.wms.stockin.prestockin.entity.PreStockInScan;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;

/**
 * PDA入库信息
 *
 * @author Bill Xu
 */
public interface IPreStockInService {

	/**
	 * PDA收货扫描确认
	 *
	 * @param preStockInScans
	 */
	public void saveGoodsFromPda(List<PreStockInScan> preStockInScans);

	/**
	 * 
	 * 上传收货数据，并且保存库存
	 *
	 * @param preStockInScans
	 */
	public void commitPreDataAndSaveStock(Integer tenantId, String branchCode, List<PreStockInScan> preStockInScans);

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
	public boolean delete(Integer tenantId, String goodsNo, String branchCode, Integer orderId);

	/**
	 *
	 * 判断是否收货完成
	 *
	 * @param tenantId 租户id
	 * @param orderId 订单id
	 * @return
	 */
	public String checkPreIsFinish(Integer tenantId, Integer orderId);

	/**
	 * 
	 * 根据goodsNos查询收货数据
	 *
	 * @param tenantId 租户id
	 * @param customerId 客户id
	 * @param goodsNos 货物条码集合
	 * @return
	 */
	public List<PreStockInScan> findByGoodsNos(Integer tenantId, Integer customerId, Set<String> goodsNos);

	/**
	 * 
	 * 根据goodsNo查询收货数据
	 *
	 * @param tenantId
	 * @param customerId
	 * @param goodsNo
	 * @return
	 */
	public PreStockInScan findByGoodsNo(Integer tenantId, String goodsNo);
}
