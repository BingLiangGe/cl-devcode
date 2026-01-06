/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.quote.quoteregion;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 报价区域组DAO
 *
 * @author Summer.Wu
 */
public interface IQuoteRegionDao extends ITbmsMarker {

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
