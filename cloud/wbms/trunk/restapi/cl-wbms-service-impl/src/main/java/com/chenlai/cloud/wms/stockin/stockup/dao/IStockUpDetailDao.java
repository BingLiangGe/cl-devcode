/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockup.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.stockup.entity.StockupDetail;

/**
 * TODO
 *
 * @author gavinzhou
 */
public interface IStockUpDetailDao extends IWbmsMarker {
	/**
	 *
	 * 将生成的入库单数据保存到stockupdetail表中
	 *
	 * @param params
	 * @return
	 */
	public void saveInStockupDetailList(List<StockupDetail> stockUpDetails);

	/**
	 *
	 * 查询明细列表
	 *
	 * @param tenantid
	 * @param stockupId
	 * @return
	 */
	public List<StockupDetail> findListByStockUpId(@Param("tenantId") Integer tenantid, @Param("stockupId") Integer stockupId);

	/**
	 *
	 * 查询总数量
	 *
	 * @param tenantid
	 * @param stockupId
	 * @return
	 */
	public Integer findTotalQuantityByStockUpId(@Param("tenantId") Integer tenantid, @Param("stockupId") Integer stockupId);
}
