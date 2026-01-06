/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.quote.quoteprice;

import java.util.List;
import java.util.Map;

/**
 * 费用报价Service
 *
 * @author jerry.chen
 */
public interface IQuotePriceService {

	/**
	 * 保存报价
	 *
	 * @param quotePrice
	 */
	public void saveOrUpdate(List<QuotePrice> insertRows, List<QuotePrice> updateRows);

	/**
	 * 保存报价
	 *
	 * @param quotePrice
	 */
	public void save(QuotePrice quotePrice);

	/**
	 * 更新报价
	 *
	 * @param quotePrice
	 */
	public void update(QuotePrice quotePrice);

	/**
	 * 删除报价
	 *
	 * @param tenantId - 租户ID
	 * @param quoteId - 报价ID，主键
	 */
	public void delete(Integer tenantId, Integer quoteId);

	/**
	 * 删除报价公式明细
	 *
	 * @param tenantId - 租户ID
	 * @param quoteId - 报价ID，主键
	 */
	public void deleteQuoteDetail(Integer tenantId, Integer detailId);

	/**
	 * 依据网点查找报价
	 *
	 * @param tenantId - 租户ID
	 * @param branchCode - 所属网点编号
	 * @param quoteType - 报价类 型： 1-客户运费报价；2-中转费用报价；3-派件费用报价
	 *
	 * @return List<QuotePrice>
	 */
	public List<QuotePrice> findQuotePriceByBranchCode(Integer tenantId, String branchCode, Integer quoteType);

	/**
	 * 根据实体中的条件查找报价
	 *
	 * @param quotePrice
	 * @return List<QuotePrice>
	 */
	public List<QuotePrice> findQuotePriceByEntity(QuotePrice quotePrice);

	public List<QuotePriceDetail> findQuotePriceDetailByQuoteId(Integer tenantId, Integer quoteId);

	/**
	 * 根据费用报价试算页面传过来的条件查询出计算公式
	 *
	 * @param simpleCriteria 查询数据集生产的查询条件
	 * @return
	 */
	public List<Map<String, Object>> findCalFormula(Map<String, Object> simpleCriteria);

	/**
	 *
	 * 费用报价查询条件
	 *
	 * @param customerName 客户名称
	 * @param senderRegion 寄件网点
	 * @param destinationRegion 目的网点
	 * @param quoteType 报价类 型： 1-客户运费报价；2-中转费用报价；3-派件费用报价
	 * @param branchName 所在网点名称
	 * @return
	 */
	public List<QuotePrice> findQuotePriceQuery(QuotePrice quotePrice);

	/**
	 *
	 * 根据租户ID与费用报价ID查询费用报价明细
	 *
	 * @param tenantId 租户ID
	 * @param quoteId 费用报价ID
	 * @return
	 */
	public List<QuotePrice> findById(Integer tenantId, Integer quoteId);

	/**
	 * 查询登录网点所在财务中心的 手续费率
	 *
	 * @param params 前台传过来的参数
	 * @param tenantId 租户id
	 * @param branchCode 网点编号
	 * @return
	 */
	public List<String> findServiceFee(Map<String, Object> params, Integer tenantId, String branchCode);

	/**
	 * 根据费用报价试算页面传过来的条件查询出计算公式
	 *
	 * @param simpleCriteria 查询数据集生产的查询条件
	 * @return
	 */
	public List<Map<String, Object>> findCalFormulaByWayBill(Map<String, Object> simpleCriteria);

	/**
	 * 后台算费接口
	 *
	 * @param quotePrice
	 * @param otherParams
	 * @return
	 * @throws Exception
	 * 
	 *             调用demo <br>
	 *             QuotePrice quotePrice = new QuotePrice();<br>
	 *             quotePrice.setBranchCode("0755");<br>
	 *             quotePrice.setTenantId(1002);<br>
	 *             quotePrice.setSenderRegion("0755");<br>
	 *             quotePrice.setDestinationRegion("0755");<br>
	 *             quotePrice.setCalFeeMode(1);<br>
	 *             quotePrice.setGetValueMode(1);<br>
	 *             quotePrice.setQuoteType(1);<br>
	 * 
	 *             Map<String, Object> otherParams = new HashMap<String, Object>();<br>
	 *             otherParams.put("weight", 1);<br>
	 *             otherParams.put("volume", 2);<br>
	 *             otherParams.put("counts", 3);<br>
	 *             quotepriceService.calcFee(quotePrice, otherParams);<br>
	 */
	public Map<String, Object> calcFee(QuotePrice quotePrice, Map<String, Object> otherParams) throws Exception;
}
