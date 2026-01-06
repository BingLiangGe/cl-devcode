/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.quote.quoteprice;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 费用报价Dao
 *
 * @author jerry.chen
 */
public interface IQuotePriceDao extends ITbmsMarker {

	public void save(QuotePrice quotePrice);

	public void update(QuotePrice quotePrice);

	public void delete(@Param("tenantId") Integer tenantId, @Param("quoteId") Integer quoteId);

	public QuotePrice findQuotePriceByQuoteName(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("quoteType") Integer quoteType, @Param("quoteName") String quoteName);

	public List<QuotePrice> findQuotePriceByBranchCode(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("quoteType") Integer quoteType);

	public List<QuotePrice> findQuotePriceByEntity(QuotePrice quotePrice);

	public List<Map<String, Object>> findCalFormula(Map<String, Object> simpleCriteria);

	/**
	 *
	 * 费用报价查询
	 *
	 * @param customerName 客户名称
	 * @param senderRegion 寄件网点
	 * @param destinationRegion 目的网点
	 * @param quoteType 费用类型
	 * @param branchCode 网点名称
	 * @return
	 */
	public List<QuotePrice> findQuotePriceQuery(QuotePrice quotePrice);

	/**
	 *
	 * 费用报价明细查询
	 *
	 * @param tenantId 租户ID
	 * @param quoteId 费用报价ID
	 * @return
	 */
	public List<QuotePrice> findById(@Param("tenantId") Integer tenantId, @Param("quoteId") Integer quoteId);

	/**
	 * 查询登录网点所在财务中心的 手续费率
	 *
	 * @param params 封装的参数map
	 * @return
	 */
	public List<String> findServiceFee(Map<String, Object> params);

	public List<Map<String, Object>> findCalFormulaByWayBill(Map<String, Object> simpleCriteria);

	public List<Map<String, Object>> findCalFormulaByEntity(QuotePrice quotePrice);

}
