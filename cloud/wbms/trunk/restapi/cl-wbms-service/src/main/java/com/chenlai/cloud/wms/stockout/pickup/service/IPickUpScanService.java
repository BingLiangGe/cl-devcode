/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockout.pickup.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickListDetail;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickUpScan;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickUpSum;

/**
 * 拣货扫描服务类
 *
 * @author Bill XU
 */
public interface IPickUpScanService {

	// @@check 缺失注释 - Tony
	/**
	 * 上传拣货扫描数据
	 *
	 * @param stockPickScanDatas
	 * @author Bill XU
	 */
	public void stockPickDataCommit(List<PickUpScan> stockPickScanDatas);

	// @@check 缺失注释 - Tony
	/**
	 * 查询拣货汇总信息
	 *
	 * @param pickListId
	 * @param pickUpDate
	 * @return
	 * @author Bill XU
	 */
	public List<PickUpSum> getPickUpSumByPickIdDate(Integer tenantId, String branchCode, String pickListId, String pickUpDate);

	// @@check 缺失注释 - Tony
	/**
	 * 查询拣货详细信息
	 *
	 * @param pickListId
	 * @return
	 * @author Bill XU
	 */
	public List<PickListDetail> getPickUpDetailById(Integer tenantId, String pickListId);

	/**
	 * 查询拣货扫描
	 *
	 * @param scan 对象参数的传入
	 * @return
	 */
	public List<Scan> findPickUpScan(Scan scan);

	/**
	 * 根据租户ID与条码、所属仓库删除拣货扫描
	 *
	 * @param tenantId 租户ID
	 * @param goodsNo 条码
	 * @param branchCode 所属仓库
	 * @param orderId 订单ID
	 */
	public boolean delete(Integer tenantId, String goodsNo, String branchCode, Integer orderId);

	// @@check param是什么条件，格式如何？- Tony
	/**
	 *
	 * 上传拣货数据并且释放库存
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属仓库
	 * @param pickUpScans 拣货数据
	 * @param param 释放库存条件
	 */
	public void commitPickDataAndClearStock(Integer tenantId, String branchCode, List<PickUpScan> pickUpScans, Map<Integer, List<String>> param);

	// @@check 缺失注释 ，param是什么条件，格式如何？- Tony
	/**
	 *
	 * 释放库存
	 *
	 * @param param
	 */
	public void clearStock(Integer tenantId, String branchCode, Map<Integer, List<String>> param, Integer orderId);

	/**
	 *
	 * 根据orderId查询拣货数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param orderId 订单ID
	 * @return
	 */
	public List<PickUpScan> findPickUpByOrderId(Integer tenantId, String branchCode, Integer orderId);

}
