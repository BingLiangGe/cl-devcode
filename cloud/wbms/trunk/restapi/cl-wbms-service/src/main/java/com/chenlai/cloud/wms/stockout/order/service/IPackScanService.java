/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.service;

import java.util.List;

import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;
import com.chenlai.cloud.wms.stockout.order.entity.PackScan;

/**
 * 装箱单打印Service
 *
 * @author Lance.lin
 */
public interface IPackScanService {

	/**
	 * 装箱单打印查询
	 *
	 * @param packScan 传入对象参数
	 * @return
	 */
	public List<PackScan> findPackScan(PackScan packScan);

	/**
	 * 查询装箱扫描
	 *
	 * @param scan 对象参数的传入
	 * @return
	 */
	public List<Scan> findPackScanDetailed(Scan scan);

	/**
	 * 根据租户ID与条码、所属仓库删除装箱扫描
	 *
	 * @param tenantId 租户ID
	 * @param goodsNo 条码
	 * @param branchCode 所属仓库
	 */
	public boolean delete(Integer tenantId, String goodsNo, String branchCode);

	/**
	 * 保存装箱扫描数据
	 *
	 * @param outPackScans
	 */
	public void commitOutPack(List<PackScan> outPackScans);

	/**
	 * 统计出库订单已经装箱的数量
	 * 
	 * @param tenantId 租户ID
	 * @param orderId 订单ID
	 * @return
	 */
	public Integer findOutPackCountByOrderId(Integer tenantId, Integer orderId);

	/**
	 *
	 * 根据goodsNo删除扫描记录，支持删除多条
	 *
	 * @param tenantId 租户id
	 * @param goodsNos 货物编码集
	 */
	public void deleteInList(Integer tenantId, List<String> goodsNos);
}
