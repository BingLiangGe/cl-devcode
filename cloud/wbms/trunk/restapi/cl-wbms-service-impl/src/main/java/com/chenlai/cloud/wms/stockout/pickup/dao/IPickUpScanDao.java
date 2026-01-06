/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.pickup.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickUpScan;

/**
 * 拣货扫描DAO
 *
 * @author Bill XU
 */
public interface IPickUpScanDao extends IWbmsMarker {

	/**
	 * 拣货数据上传
	 *
	 * @param stockPickUpScanDatas
	 * @author Bill XU
	 */
	public void submitStockPickUpData(Map<String, Object> param);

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
	 */
	public void delete(@Param("tenantId") Integer tenantId, @Param("goodsNo") String goodsNo, @Param("branchCode") String branchCode);

	/**
	 * 
	 * 根据货物id查询拣货数据
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param goodsId
	 * @return
	 */
	public List<PickUpScan> findPickUpByOrderId(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("orderId") Integer orderId);
}
