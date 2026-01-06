/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.quote.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.dms.quote.entity.QuotePrice;
import com.chenlai.cloud.dms.quote.entity.QuotePriceDetail;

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
	 * 根据费用报价试算传过来的条件查询出计算公式后做计算
	 *
	 * @param quotePrice 查询条件的对象参数
	 * @return 计算结果（只保留二位小数）
	 * 
	 *         参数说明： showAlert是否不弹框提示 false - 不提示 ，true - 提示；租户ID（必填）；目的区域（必填）；重量（重量、体积、件数三者必选其一）； 所属网点（必填）；计费方式(必填)1-重量，2-体积，3-件数；
	 *         报价类型（必填）可选值：1-客户运费报价，2-中转费用报价，3-派件费用报价； isPaymentCollectAndBackBill：是否开启货款和回单的过虑 可选值：true-关闭 ，默认为-false DBMS要求不管是否打勾都不做货款和回单过虑。
	 *         注意：查询条件参数有（tenantId;branchCode;calFeeMode;goodsTypeId
	 *         ;pickupMethodId;quoteType;shippingMethodId;transportTypeId;customerGroup;destinationRegion
	 *         ;senderRegion;isBackBill;isPaymentCollect;isPaymentCollectAndBackBill）
	 */
	public double findCalFormulaByQuotePrice(QuotePrice quotePrice);

}
