/*
\ * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;
import com.chenlai.cloud.wms.stockout.order.entity.PackScan;

/**
 * 装箱单打印（视图）Dao
 *
 * @auther Lance.Lin
 */
public interface IPackScanDao extends IWbmsMarker {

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
	public void delete(@Param("tenantId") Integer tenantId, @Param("goodsNo") String goodsNo, @Param("branchCode") String branchCode);

	/**
	 * 装箱扫描上传
	 *
	 * @param outPackScans
	 */
	public void commitOutPackScan(@Param("packScans") List<PackScan> outPackScans);

	/**
	 * 装箱分类统计
	 *
	 * @param orderId 订单ID
	 * @param tenantId 租户ID
	 * @return
	 */
	public Integer findOutPackCountByOrderId(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);

	/**
	 *
	 * 根据goodsNos删除记录
	 *
	 * @param tenantId 租户id
	 * @param goodsNo 货物编码集合
	 */
	public void deleteInList(@Param("tenantId") Integer tenantId, @Param("goodsNos") List<String> goodsNo);

}
