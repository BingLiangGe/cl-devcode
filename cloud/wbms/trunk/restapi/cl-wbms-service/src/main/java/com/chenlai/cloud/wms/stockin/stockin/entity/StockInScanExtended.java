/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.stockin.entity;

/**
 * PDA上架扫描类扩展类
 * 
 * @author infi.wang
 */
public class StockInScanExtended extends StockInScan {

	private Integer orderQuantity;

	private Integer stockQuantity;

	private double packageVolume;

	private Integer feeId;

	private double amount;

	private double plength;

	private double pwidth;

	private double pheight;

	private double totalPackageVolume;

	private String wholeCode;

	private double wlength;

	private double wwidth;

	private double wheight;

	private double warehouseVolume;

	private double unitVolumeRatio;

	private Integer isStock;

	private Integer similarGoods;

	private String rowWarehouseCode;

	private Integer rowNo;

	private Integer columnNo;

	private Integer layerNo;

	private String orderCode;

	private String goodsCode;

	private String goodsName;

	private String supplierName;

	private Integer goodsTypeId;

	private Integer packageTypeId;

	/**
	 * 获取商品编号
	 *
	 * @return goodsCode 商品编号
	 */
	public String getGoodsCode() {
		return goodsCode;
	}

	/**
	 * 设置商品编号
	 *
	 * @param goodsCode 商品编号
	 */
	public void setGoodsCode(String goodsCode) {
		this.goodsCode = goodsCode;
	}

	/**
	 * 获取商品名称
	 *
	 * @return goodsName 商品名称
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * 设置商品名称
	 *
	 * @param goodsName 商品名称
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * 获取供应商名称
	 *
	 * @return supplierName 供应商名称
	 */
	public String getSupplierName() {
		return supplierName;
	}

	/**
	 * 设置供应商名称
	 *
	 * @param supplierName 供应商名称
	 */
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	/**
	 * 获取商品类型
	 *
	 * @return goodsTypeId 商品类型
	 */
	public Integer getGoodsTypeId() {
		return goodsTypeId;
	}

	/**
	 * 设置商品类型
	 *
	 * @param goodsTypeId 商品类型
	 */
	public void setGoodsTypeId(Integer goodsTypeId) {
		this.goodsTypeId = goodsTypeId;
	}

	/**
	 * 获取包装类型
	 *
	 * @return packageTypeId 包装类型
	 */
	public Integer getPackageTypeId() {
		return packageTypeId;
	}

	/**
	 * 设置包装类型
	 *
	 * @param packageTypeId 包装类型
	 */
	public void setPackageTypeId(Integer packageTypeId) {
		this.packageTypeId = packageTypeId;
	}

	/**
	 * 获取订单编号
	 *
	 * @return orderCode 订单编号
	 */
	public String getOrderCode() {
		return orderCode;
	}

	/**
	 * 设置订单编号
	 *
	 * @param orderCode 订单编号
	 */
	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}

	/**
	 * 获取排序号
	 *
	 * @return rowNo 排序号
	 */
	public Integer getRowNo() {
		return rowNo;
	}

	/**
	 * 设置排序号
	 *
	 * @param rowNo 排序号
	 */
	public void setRowNo(Integer rowNo) {
		this.rowNo = rowNo;
	}

	/**
	 * 获取列序号
	 *
	 * @return columnNo 列序号
	 */
	public Integer getColumnNo() {
		return columnNo;
	}

	/**
	 * 设置列序号
	 *
	 * @param columnNo 列序号
	 */
	public void setColumnNo(Integer columnNo) {
		this.columnNo = columnNo;
	}

	/**
	 * 获取层序号
	 *
	 * @return layerNo 层序号
	 */
	public Integer getLayerNo() {
		return layerNo;
	}

	/**
	 * 设置层序号
	 *
	 * @param layerNo 层序号
	 */
	public void setLayerNo(Integer layerNo) {
		this.layerNo = layerNo;
	}

	/**
	 * 获取 商品包装长度
	 *
	 * @return plength 商品包装长度
	 */
	public double getPlength() {
		return plength;
	}

	/**
	 * 设置 商品包装长度
	 *
	 * @param plength 商品包装长度
	 */
	public void setPlength(double plength) {
		this.plength = plength;
	}

	/**
	 * 获取 商品包装宽度
	 *
	 * @return pwidth 商品包装宽度
	 */
	public double getPwidth() {
		return pwidth;
	}

	/**
	 * 设置 商品包装宽度
	 *
	 * @param pwidth 商品包装宽度
	 */
	public void setPwidth(double pwidth) {
		this.pwidth = pwidth;
	}

	/**
	 * 获取 商品包装高度
	 *
	 * @return pheight 商品包装高度
	 */
	public double getPheight() {
		return pheight;
	}

	/**
	 * 设置 商品包装高度
	 *
	 * @param pheight 商品包装高度
	 */
	public void setPheight(double pheight) {
		this.pheight = pheight;
	}

	/**
	 * 获取 商品包装体积
	 *
	 * @return totalPackageVolume 商品包装体积
	 */
	public double getTotalPackageVolume() {
		return totalPackageVolume;
	}

	/**
	 * 设置 商品包装体积
	 *
	 * @param totalPackageVolume 商品包装体积
	 */
	public void setTotalPackageVolume(double totalPackageVolume) {
		this.totalPackageVolume = totalPackageVolume;
	}

	/**
	 * 获取 仓位前缀编号
	 *
	 * @return wholeCode 仓位前缀编号
	 */
	public String getWholeCode() {
		return wholeCode;
	}

	/**
	 * 设置 仓位前缀编号
	 *
	 * @param wholeCode 仓位前缀编号
	 */
	public void setWholeCode(String wholeCode) {
		this.wholeCode = wholeCode;
	}

	/**
	 * 获取 仓位长度
	 *
	 * @return wlength 仓位长度
	 */
	public double getWlength() {
		return wlength;
	}

	/**
	 * 设置 仓位长度
	 *
	 * @param wlength 仓位长度
	 */
	public void setWlength(double wlength) {
		this.wlength = wlength;
	}

	/**
	 * 获取 仓位宽度
	 *
	 * @return wwidth 仓位宽度
	 */
	public double getWwidth() {
		return wwidth;
	}

	/**
	 * 设置 仓位宽度
	 *
	 * @param wwidth 仓位宽度
	 */
	public void setWwidth(double wwidth) {
		this.wwidth = wwidth;
	}

	/**
	 * 获取 仓位高度
	 *
	 * @return wheight 仓位高度
	 */
	public double getWheight() {
		return wheight;
	}

	/**
	 * 设置 仓位高度
	 *
	 * @param wheight 仓位高度
	 */
	public void setWheight(double wheight) {
		this.wheight = wheight;
	}

	/**
	 * 获取 仓位体积
	 *
	 * @return warehouseVolume 仓位体积
	 */
	public double getWarehouseVolume() {
		return warehouseVolume;
	}

	/**
	 * 设置 仓位体积
	 *
	 * @param warehouseVolume 仓位体积
	 */
	public void setWarehouseVolume(double warehouseVolume) {
		this.warehouseVolume = warehouseVolume;
	}

	/**
	 * 获取 商品所占体积比例
	 *
	 * @return unitVolumeRatio 商品所占体积比例
	 */
	public double getUnitVolumeRatio() {
		return unitVolumeRatio;
	}

	/**
	 * 设置 商品所占体积比例
	 *
	 * @param unitVolumeRatio 商品所占体积比例
	 */
	public void setUnitVolumeRatio(double unitVolumeRatio) {
		this.unitVolumeRatio = unitVolumeRatio;
	}

	/**
	 * 获取 是否已经入库
	 *
	 * @return isStock 是否已经入库
	 */
	public Integer getIsStock() {
		return isStock;
	}

	/**
	 * 设置 是否已经入库
	 *
	 * @param isStock 是否已经入库
	 */
	public void setIsStock(Integer isStock) {
		this.isStock = isStock;
	}

	/**
	 * 获取 同类商品
	 *
	 * @return similarGoods 同类商品
	 */
	public Integer getSimilarGoods() {
		return similarGoods;
	}

	/**
	 * 设置 同类商品
	 *
	 * @param similarGoods 同类商品
	 */
	public void setSimilarGoods(Integer similarGoods) {
		this.similarGoods = similarGoods;
	}

	/**
	 * 获取排的仓位编码
	 *
	 * @return rowWarehouseCode 排的仓位编码
	 */
	public String getRowWarehouseCode() {
		return rowWarehouseCode;
	}

	/**
	 * 设置排的仓位编码
	 *
	 * @param rowWarehouseCode 排的仓位编码
	 */
	public void setRowWarehouseCode(String rowWarehouseCode) {
		this.rowWarehouseCode = rowWarehouseCode;
	}

	/**
	 * 获取订单中商品总数
	 *
	 * @return orderQuantity 订单中商品总数
	 */
	public Integer getOrderQuantity() {
		return orderQuantity;
	}

	/**
	 * 设置订单中商品总数
	 *
	 * @param orderQuantity 订单中商品总数
	 */
	public void setOrderQuantity(Integer orderQuantity) {
		this.orderQuantity = orderQuantity;
	}

	/**
	 * 获取已入库商品数量
	 *
	 * @return stockQuantity 已入库商品数量
	 */
	public Integer getStockQuantity() {
		return stockQuantity;
	}

	/**
	 * 设置已入库商品数量
	 *
	 * @param stockQuantity 已入库商品数量
	 */
	public void setStockQuantity(Integer stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	/**
	 * 获取订单中商品包装总体积
	 *
	 * @return packageVolume 订单中商品包装总体积
	 */
	public double getPackageVolume() {
		return packageVolume;
	}

	/**
	 * 设置订单中商品包装总体积
	 *
	 * @param packageVolume 订单中商品包装总体积
	 */
	public void setPackageVolume(double packageVolume) {
		this.packageVolume = packageVolume;
	}

	/**
	 * 获取订单费用ID
	 *
	 * @return feeId 订单费用ID
	 */
	public Integer getFeeId() {
		return feeId;
	}

	/**
	 * 设置订单费用ID
	 *
	 * @param feeId 订单费用ID
	 */
	public void setFeeId(Integer feeId) {
		this.feeId = feeId;
	}

	/**
	 * 获取订单费用金额
	 *
	 * @return amount 订单费用金额
	 */
	public double getAmount() {
		return amount;
	}

	/**
	 * 设置订单费用金额
	 *
	 * @param amount 订单费用金额
	 */
	public void setAmount(double amount) {
		this.amount = amount;
	}

}
