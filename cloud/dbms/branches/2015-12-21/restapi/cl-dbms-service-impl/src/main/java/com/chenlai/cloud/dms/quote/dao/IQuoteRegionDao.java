/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.quote.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.quote.entity.QuoteRegion;

/**
 * 报价目的区域组DAO
 *
 * @author hardy.cui
 */
public interface IQuoteRegionDao extends IDbmsMarker {

	/**
	 * 新增区域组
	 *
	 * @param quoteRegion
	 * @return
	 */
	public Integer insert(QuoteRegion quoteRegion);

	/**
	 * 修改区域组
	 *
	 * @param quoteRegion
	 */
	public void update(QuoteRegion quoteRegion);

	/**
	 * 根据租户ID和区域组ID删除区域组
	 *
	 * @param regionId
	 * @param tenantId
	 * @param branchCode
	 */
	public void delete(@Param("regionId") Integer regionId, @Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 * 通过目的地查询
	 *
	 * @param tenantId
	 * @param regionType
	 * @param branchCode
	 * @param destinationCode
	 * @return List<QuoteRegionDetail>
	 */
	public List<QuoteRegion> findQuoteRegionByDestination(@Param("tenantId") Integer tenantId, @Param("regionType") Integer regionType,
			@Param("destination") String destination, @Param("branchCode") String branchCode);

}
