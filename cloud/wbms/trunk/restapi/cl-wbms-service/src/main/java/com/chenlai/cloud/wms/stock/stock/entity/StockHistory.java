/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.entity;

/**
 * 库位货物历史记录表
 * 
 * @author swing.luo
 */
public class StockHistory {

	private Integer historyId;

	private String warehouseCode;

	private String prefixCode;

	private Integer rowNo;

	private Integer goodsId;

	private java.util.Date stockinTime;

	/**
	 * 设置库位货物历史ID
	 *
	 * @param historyId 库位货物历史ID
	 */
	public void setHistoryId(Integer historyId) {
		this.historyId = historyId;
	}

	/**
	 * 获取库位货物历史ID
	 *
	 * @return historyId 库位货物历史ID
	 */
	public Integer getHistoryId() {
		return this.historyId;
	}

	/**
	 * 设置库位编码
	 *
	 * @param wwarehouseCode 库位编码
	 */
	public void setWarehouseCode(String warehouseCode) {
		this.warehouseCode = warehouseCode;
	}

	/**
	 * 获取库位编码
	 *
	 * @return wwarehouseCode 库位编码
	 */
	public String getWarehouseCode() {
		return this.warehouseCode;
	}

	/**
	 * 设置库位码前缀#指库位码的除行、列、层的编码，一般是巷道编码
	 *
	 * @param prefixCode 库位码前缀#指库位码的除行、列、层的编码，一般是巷道编码
	 */
	public void setPrefixCode(String prefixCode) {
		this.prefixCode = prefixCode;
	}

	/**
	 * 获取库位码前缀#指库位码的除行、列、层的编码，一般是巷道编码
	 *
	 * @return prefixCode 库位码前缀#指库位码的除行、列、层的编码，一般是巷道编码
	 */
	public String getPrefixCode() {
		return this.prefixCode;
	}

	/**
	 * 设置行号#字段关系为：prefixCode+rowNo + columnNo + layerNo = whwarehouseCode
	 *
	 * @param rowNo 行号#字段关系为：prefixCode+rowNo + columnNo + layerNo = whwarehouseCode
	 */
	public void setRowNo(Integer rowNo) {
		this.rowNo = rowNo;
	}

	/**
	 * 获取行号#字段关系为：prefixCode+rowNo + columnNo + layerNo = whwarehouseCode
	 *
	 * @return rowNo 行号#字段关系为：prefixCode+rowNo + columnNo + layerNo = whwarehouseCode
	 */
	public Integer getRowNo() {
		return this.rowNo;
	}

	/**
	 * 设置货物id
	 *
	 * @param goodsId 货物id
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 获取货物id
	 *
	 * @return goodsId 货物id
	 */
	public Integer getGoodsId() {
		return this.goodsId;
	}

	/**
	 * 设置入库时间#取stockinscan中operatetime
	 *
	 * @param stockinTime 入库时间#取stockinscan中operatetime
	 */
	public void setStockinTime(java.util.Date stockinTime) {
		this.stockinTime = stockinTime;
	}

	/**
	 * 获取入库时间#取stockinscan中operatetime
	 *
	 * @return stockinTime 入库时间#取stockinscan中operatetime
	 */
	public java.util.Date getStockinTime() {
		return this.stockinTime;
	}

}
