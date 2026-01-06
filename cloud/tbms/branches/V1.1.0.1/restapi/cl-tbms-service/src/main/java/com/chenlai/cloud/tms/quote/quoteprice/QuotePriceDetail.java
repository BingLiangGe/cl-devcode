/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.quote.quoteprice;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 费用报价详细实体
 * 
 * @author jerry.chen
 */
public class QuotePriceDetail extends AbstractStaticEntity {

	private static final long serialVersionUID = 1398491972543148032L;

	private Integer detailId;

	private Integer quoteId;

	private Integer tenantId;

	private Integer rowNo;

	private String paraRange;

	private String calFormula;

	/**
	 * 获取报价明细ID
	 *
	 * @return detailId 报价明细ID
	 */
	public Integer getDetailId() {
		return detailId;
	}

	/**
	 * 设置报价明细ID
	 *
	 * @param detailId 报价明细ID
	 */
	public void setDetailId(Integer detailId) {
		this.detailId = detailId;
	}

	/**
	 * 获取报价ID
	 *
	 * @return quoteId 报价ID
	 */
	public Integer getQuoteId() {
		return quoteId;
	}

	/**
	 * 设置报价ID
	 *
	 * @param quoteId 报价ID
	 */
	public void setQuoteId(Integer quoteId) {
		this.quoteId = quoteId;
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取序号
	 *
	 * @return rowNo 序号
	 */
	public Integer getRowNo() {
		return rowNo;
	}

	/**
	 * 设置序号
	 *
	 * @param rowNo 序号
	 */
	public void setRowNo(Integer rowNo) {
		this.rowNo = rowNo;
	}

	/**
	 * 获取参数范围
	 *
	 * @return paraRange 参数范围
	 */
	public String getParaRange() {
		return paraRange;
	}

	/**
	 * 设置参数范围
	 *
	 * @param paraRange 参数范围
	 */
	public void setParaRange(String paraRange) {
		this.paraRange = paraRange;
	}

	/**
	 * 获取计算公式
	 *
	 * @return calFormula 计算公式
	 */
	public String getCalFormula() {
		return calFormula;
	}

	/**
	 * 设置计算公式
	 *
	 * @param calFormula 计算公式
	 */
	public void setCalFormula(String calFormula) {
		this.calFormula = calFormula;
	}
}
