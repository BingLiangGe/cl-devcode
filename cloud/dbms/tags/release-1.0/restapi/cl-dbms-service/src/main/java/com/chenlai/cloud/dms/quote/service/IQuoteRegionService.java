/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.quote.service;

import java.util.List;

import com.chenlai.cloud.dms.quote.entity.QuoteRegion;

/**
 * 报价目的区域组接口
 *
 * @author hardy.cui
 */
public interface IQuoteRegionService {

	/**
	 * 新增区域组
	 *
	 * @param quoteRegion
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
	public void delete(Integer regionId, Integer tenantId, String branchCode);

	/**
	 * 通过目的地查询
	 *
	 * @param tenantId
	 * @param regionType
	 * @param branchCode
	 * @param destinationCode
	 * @return List<QuoteRegion>
	 */
	public List<QuoteRegion> findQuoteRegionByDestination(Integer tenantId, Integer regionType, String destination, String branchCode);

	/**
	 * 保存区域组
	 *
	 * @param tenantId
	 * @param regionType
	 * @param branchCode
	 * @param quoteRegionDetails
	 */
	public Boolean save(int tenantId, Integer regionType, List<QuoteRegion> quoteRegions, String branchCode);

	/**
	 * 验证目的区域名称
	 *
	 * @param RegionName
	 * @param tenantId
	 * @param regionType
	 * @param branchCode
	 * @return Boolean
	 */
	public Boolean verifyRegionName(String regionName, Integer tenantId, Integer regionType, String branchCode);
}
