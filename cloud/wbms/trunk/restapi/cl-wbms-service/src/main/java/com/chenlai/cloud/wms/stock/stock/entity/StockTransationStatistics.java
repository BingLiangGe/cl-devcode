/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.entity;

import com.chenlai.cloud.wms.goods.entity.Goods;

/**
 * 货物库位统计信息
 * 
 * @author swing.luo
 */
public class StockTransationStatistics extends Goods {

	private Integer tenantId;

	private String branchCode;

	private Integer goodsId;

	private java.util.Date transdate;

	private Integer customerId;

	private Integer beginQty;

	private Integer stockinQty;

	private Integer stockoutQty;

	private Integer endQty;

	// 排序值，用作根据货号查询时使用
	private Integer seqNo;

	/**
	 * 设置所属租户id
	 *
	 * @param tenantId 所属租户id
	 */
	@Override
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取所属租户id
	 *
	 * @return tenantId 所属租户id
	 */
	@Override
	public Integer getTenantId() {
		return this.tenantId;
	}

	/**
	 * 设置所属仓库
	 *
	 * @param branchCode 所属仓库
	 */
	@Override
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取所属仓库
	 *
	 * @return branchCode 所属仓库
	 */
	@Override
	public String getBranchCode() {
		return this.branchCode;
	}

	/**
	 * 设置货物id
	 *
	 * @param goodsId 货物id
	 */
	@Override
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 获取货物id
	 *
	 * @return goodsId 货物id
	 */
	@Override
	public Integer getGoodsId() {
		return this.goodsId;
	}

	/**
	 * 设置发生时间
	 *
	 * @param transdate 发生时间
	 */
	public void setTransdate(java.util.Date transdate) {
		this.transdate = transdate;
	}

	/**
	 * 获取发生时间
	 *
	 * @return transdate 发生时间
	 */
	public java.util.Date getTransdate() {
		return this.transdate;
	}

	/**
	 * 设置所属客户id
	 *
	 * @param customerId 所属客户id
	 */
	@Override
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 获取所属客户id
	 *
	 * @return customerId 所属客户id
	 */
	@Override
	public Integer getCustomerId() {
		return this.customerId;
	}

	/**
	 * 设置期初数量
	 *
	 * @param beginQty 期初数量
	 */
	public void setBeginQty(Integer beginQty) {
		this.beginQty = beginQty;
	}

	/**
	 * 获取期初数量
	 *
	 * @return beginQty 期初数量
	 */
	public Integer getBeginQty() {
		return this.beginQty;
	}

	/**
	 * 设置入库数量
	 *
	 * @param stockinQty 入库数量
	 */
	public void setStockinQty(Integer stockinQty) {
		this.stockinQty = stockinQty;
	}

	/**
	 * 获取入库数量
	 *
	 * @return stockinQty 入库数量
	 */
	public Integer getStockinQty() {
		return this.stockinQty;
	}

	/**
	 * 设置出库数量
	 *
	 * @param stockoutQty 出库数量
	 */
	public void setStockoutQty(Integer stockoutQty) {
		this.stockoutQty = stockoutQty;
	}

	/**
	 * 获取出库数量
	 *
	 * @return stockoutQty 出库数量
	 */
	public Integer getStockoutQty() {
		return this.stockoutQty;
	}

	/**
	 * 设置期末数量
	 *
	 * @param endQty 期末数量
	 */
	public void setEndQty(Integer endQty) {
		this.endQty = endQty;
	}

	/**
	 * 获取期末数量
	 *
	 * @return endQty 期末数量
	 */
	public Integer getEndQty() {
		return this.endQty;
	}

	public Integer getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(Integer seqNo) {
		this.seqNo = seqNo;
	}

}
