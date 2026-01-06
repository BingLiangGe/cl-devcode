/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockup.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.stockup.entity.Stockup;

/**
 * 上架清单DAO层
 *
 * @author infi.wang
 */
public interface IStockupDao extends IWbmsMarker {

	/**
	 *
	 * 保存stockup
	 *
	 * @param stockup 清单对象
	 * @return 保存状态
	 */
	public Integer saveInStockup(Stockup stockup);

	/**
	 *
	 * 查询上架数据
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属仓库
	 * @param stockUpCode 上架清单编号
	 * @param stockUpDate 下单日期
	 * @return
	 */
	public List<Stockup> findStockupList(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("stockUpCode") String stockUpCode, @Param("stockUpDate") String stockUpDate);
}
