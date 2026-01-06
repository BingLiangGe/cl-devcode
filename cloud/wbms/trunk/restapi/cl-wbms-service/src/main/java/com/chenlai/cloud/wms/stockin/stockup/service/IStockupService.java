/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockup.service;

import java.util.List;

import com.chenlai.cloud.wms.stockin.stockup.entity.Stockup;
import com.chenlai.cloud.wms.stockin.stockup.entity.StockupDetail;

/**
 * 上架清单接口
 *
 * @author infi.wang
 */
public interface IStockupService {
	/**
	 *
	 * 将数据保存到上架明细表中
	 *
	 * @param stockUpDetails
	 */
	public void saveInStockupDetailList(List<StockupDetail> stockUpDetails);

	/**
	 * 保存上架清单
	 *
	 * @param stockup 清单对象
	 * @return 保存状态
	 */
	public Integer saveInStockup(Stockup stockup);

	/**
	 *
	 * 查询上架数据
	 *
	 * @param tenantid 租户ID
	 * @param branchCode 所属仓库
	 * @param stockUpCode 上架清单编号
	 * @param stockUpDate 下单日期
	 * @return
	 */
	public List<Stockup> findStockupList(Integer tenantid, String branchCode, String stockUpCode, String stockUpDate);

	/**
	 *
	 * 根据上架清单ID查询上架明细
	 *
	 * @param tenantid 租户ID
	 * @param stockupId 上架清单id
	 * @return
	 */
	public List<StockupDetail> findListByStockUpId(Integer tenantid, Integer stockupId);

	/**
	 *
	 * 根据上架清单ID查询上架总数量
	 *
	 * @param tenantid 租户ID
	 * @param stockupId 上架清单id
	 * @return
	 */
	public Integer findTotalQuantityByStockUpId(Integer tenantid, Integer stockupId);
}
