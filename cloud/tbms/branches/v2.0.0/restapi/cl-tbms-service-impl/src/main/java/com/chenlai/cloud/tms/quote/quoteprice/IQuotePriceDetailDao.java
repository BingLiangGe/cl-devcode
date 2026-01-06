/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.quote.quoteprice;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 费用报价表达式Dao
 *
 * @author jerry.chen
 */
public interface IQuotePriceDetailDao extends ITbmsMarker {

	public void save(QuotePriceDetail quotePriceDetail);

	public void update(QuotePriceDetail quotePriceDetail);

	public List<QuotePriceDetail> findQuotePriceDetailByQuoteId(@Param("tenantId") Integer tenantId, @Param("quoteId") Integer quoteId);

	public void delete(@Param("tenantId") Integer tenantId, @Param("detailId") Integer detailId);

	public void deleteByQuoteId(@Param("tenantId") Integer tenantId, @Param("quoteId") Integer quoteId);

}
