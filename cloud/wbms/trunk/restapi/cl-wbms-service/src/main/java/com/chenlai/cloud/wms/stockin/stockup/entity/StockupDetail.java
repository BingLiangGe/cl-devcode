/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockup.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 上架清单明细
 *
 * @author abin.ge
 */
public class StockupDetail extends AbstractStaticEntity {
	private Integer stockupId;

	private Integer tenantId;

	private Integer orderId;

	private Integer goodsId;

	private String warehouseCode;

	private Integer seqno;

	private Integer quantity;

	private Integer stockDetailId;

	private String goodsCode;

	/**
	 * 获取 上架订单id
	 *
	 * @return stockupId #上架订单id
	 */
	public Integer getStockupId() {
		return stockupId;
	}

	/**
	 * 设置 上架订单id
	 *
	 * @param stockupId #上架订单id
	 */
	public void setStockupId(Integer stockupId) {
		this.stockupId = stockupId;
	}

	/**
	 * 获取租户id
	 *
	 * @return tenantId / #租户id
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantId / #租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取入库订单id
	 *
	 * @return orderId / orderId#入库订单id
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 设置入库订单id
	 *
	 * @param orderId / orderId#入库订单id
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	/**
	 * 获取货物id
	 *
	 * @return goodsId / #货物id
	 */
	public Integer getGoodsId() {
		return goodsId;
	}

	/**
	 * 设置货物id
	 *
	 * @param goodsId / #货物id
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 获取仓库编码
	 *
	 * @return warehouseCode #仓库编码
	 */
	public String getWarehouseCode() {
		return warehouseCode;
	}

	/**
	 * 设置 仓库编码
	 *
	 * @param warehouseCode #仓库编码
	 */
	public void setWarehouseCode(String warehouseCode) {
		this.warehouseCode = warehouseCode;
	}

	/**
	 * 获取 顺序号
	 *
	 * @return seqno #顺序号
	 */
	public Integer getSeqno() {
		return seqno;
	}

	/**
	 * 设置 顺序号
	 *
	 * @param seqno #顺序号
	 */
	public void setSeqno(Integer seqno) {
		this.seqno = seqno;
	}

	/**
	 * 获取上架数量
	 *
	 * @return quantity #上架数量
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置上架数量
	 *
	 * @param quantity #上架数量
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取库存明细id
	 *
	 * @return stockdetailId #库存明细id
	 */
	public Integer getStockDetailId() {
		return stockDetailId;
	}

	/**
	 * 设置 库存明细id
	 *
	 * @param stockdetailId #库存明细id
	 */
	public void setStockDetailId(Integer stockdetailId) {
		this.stockDetailId = stockdetailId;
	}

	/**
	 * 获取获取货物编码
	 *
	 * @return goodsCode [goodsCode]
	 */
	public String getGoodsCode() {
		return goodsCode;
	}

	/**
	 * 设置获取货物编码
	 *
	 * @param goodsCode [goodsCode]
	 */
	public void setGoodsCode(String goodsCode) {
		this.goodsCode = goodsCode;
	}

}
