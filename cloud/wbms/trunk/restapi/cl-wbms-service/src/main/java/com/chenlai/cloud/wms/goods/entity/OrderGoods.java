/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.goods.entity;

/**
 * 订单的货物属性
 * 
 * @author infi.wang
 */
public class OrderGoods extends Goods {

	private String warehouseCodes;

	private Integer quantity;

	private String warehouseCode;

	private Integer orderId;

	private Integer seqNo;

	private double packLength;

	private double packWidth;

	private double packHeight;

	private Integer totalPackageVolume;

	private double quantityIn;

	private double volumeIn;

	private Integer stockDetailId;

	private String lotNo;

	private String goodsNo;

	private String packageVolumeStr;

	private String goodsNos;

	private String prefixCode;

	private double warehouseVolume;

	private double goodsVolumeRatio;

	private double totalPackageHeight;

	private double warehouseHeight;

	private Integer rowNo;

	private Integer columnNo;

	private Integer layerNo;

	private Integer totalQuantity;

	private Integer arriveQuantity;

	private Integer availableQuantity;

	private Integer unQualifiedQuantity;

	private Integer waitDownquantity;

	private Integer waitOutQuantity;

	private String pickListCode;

	private String orderCode;

	private String operateTime;

	private String changkuCode = null; // 仓库编号

	private String changkuName = null; // 仓库名称

	private String quyuCode = null;// 区域名称

	private String quyuName = null;// 区域名称

	private double totalVolume;

	/**
	 * 获取包装体积和
	 *
	 * @return totalVolume 包装体积和
	 */
	public double getTotalVolume() {
		return totalVolume;
	}

	/**
	 * 设置包装体积和
	 *
	 * @param totalVolume 包装体积和
	 */
	public void setTotalVolume(double totalVolume) {
		this.totalVolume = totalVolume;
	}

	/**
	 * 获取到货数量
	 *
	 * @return arriveQuantity 到货数量
	 */
	public Integer getArriveQuantity() {
		return arriveQuantity;
	}

	/**
	 * 设置到货数量
	 *
	 * @param arriveQuantity 到货数量
	 */
	public void setArriveQuantity(Integer arriveQuantity) {
		this.arriveQuantity = arriveQuantity;
	}

	/**
	 * 获取可用库存数量
	 *
	 * @return availableQuantity 可用库存数量
	 */
	public Integer getAvailableQuantity() {
		return availableQuantity;
	}

	/**
	 * 设置可用库存数量
	 *
	 * @param availableQuantity 可用库存数量
	 */
	public void setAvailableQuantity(Integer availableQuantity) {
		this.availableQuantity = availableQuantity;
	}

	/**
	 * 获取不合格数量
	 *
	 * @return unQualifiedQuantity 不合格数量
	 */
	public Integer getUnQualifiedQuantity() {
		return unQualifiedQuantity;
	}

	/**
	 * 设置不合格数量
	 *
	 * @param unQualifiedQuantity 不合格数量
	 */
	public void setUnQualifiedQuantity(Integer unQualifiedQuantity) {
		this.unQualifiedQuantity = unQualifiedQuantity;
	}

	/**
	 * 获取待下架数量
	 *
	 * @return waitDownquantity 待下架数量
	 */
	public Integer getWaitDownquantity() {
		return waitDownquantity;
	}

	/**
	 * 设置待下架数量
	 *
	 * @param waitDownquantity 待下架数量
	 */
	public void setWaitDownquantity(Integer waitDownquantity) {
		this.waitDownquantity = waitDownquantity;
	}

	/**
	 * 获取待出库数量
	 *
	 * @return waitOutQuantity 待出库数量
	 */
	public Integer getWaitOutQuantity() {
		return waitOutQuantity;
	}

	/**
	 * 设置待出库数量
	 *
	 * @param waitOutQuantity 待出库数量
	 */
	public void setWaitOutQuantity(Integer waitOutQuantity) {
		this.waitOutQuantity = waitOutQuantity;
	}

	/**
	 * 获取总数量
	 *
	 * @return totalQuantity 总数量
	 */
	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	/**
	 * 设置总数量
	 *
	 * @param totalQuantity 总数量
	 */
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	/**
	 * 获取排号
	 *
	 * @return rowNo 排号
	 */
	public Integer getRowNo() {
		return rowNo;
	}

	/**
	 * 设置排号
	 *
	 * @param rowNo 排号
	 */
	public void setRowNo(Integer rowNo) {
		this.rowNo = rowNo;
	}

	/**
	 * 获取列号
	 *
	 * @return columnNo 列号
	 */
	public Integer getColumnNo() {
		return columnNo;
	}

	/**
	 * 设置列号
	 *
	 * @param columnNo 列号
	 */
	public void setColumnNo(Integer columnNo) {
		this.columnNo = columnNo;
	}

	/**
	 * 获取层号
	 *
	 * @return layerNo 层号
	 */
	public Integer getLayerNo() {
		return layerNo;
	}

	/**
	 * 设置层号
	 *
	 * @param layerNo 层号
	 */
	public void setLayerNo(Integer layerNo) {
		this.layerNo = layerNo;
	}

	/**
	 * 获取库位号前缀
	 *
	 * @return prefixCode 库位号前缀
	 */
	public String getPrefixCode() {
		return prefixCode;
	}

	/**
	 * 设置库位号前缀
	 *
	 * @param prefixCode 库位号前缀
	 */
	public void setPrefixCode(String prefixCode) {
		this.prefixCode = prefixCode;
	}

	/**
	 * 获取库位体积
	 *
	 * @return warehouseVolume 库位体积
	 */
	public double getWarehouseVolume() {
		return warehouseVolume;
	}

	/**
	 * 设置库位体积
	 *
	 * @param warehouseVolume 库位体积
	 */
	public void setWarehouseVolume(double warehouseVolume) {
		this.warehouseVolume = warehouseVolume;
	}

	/**
	 * 获取货物体积占库位体积的百分比
	 *
	 * @return goodsVolumeRatio 货物体积占库位体积的百分比
	 */
	public double getGoodsVolumeRatio() {
		return goodsVolumeRatio;
	}

	/**
	 * 设置货物体积占库位体积的百分比
	 *
	 * @param goodsVolumeRatio 货物体积占库位体积的百分比
	 */
	public void setGoodsVolumeRatio(double goodsVolumeRatio) {
		this.goodsVolumeRatio = goodsVolumeRatio;
	}

	/**
	 * 获取库位中所有商品的总高度
	 *
	 * @return totalPackageHeight 库位中所有商品的总高度
	 */
	public double getTotalPackageHeight() {
		return totalPackageHeight;
	}

	/**
	 * 设置库位中所有商品的总高度
	 *
	 * @param totalPackageHeight 库位中所有商品的总高度
	 */
	public void setTotalPackageHeight(double totalPackageHeight) {
		this.totalPackageHeight = totalPackageHeight;
	}

	/**
	 * 获取库位高度
	 *
	 * @return warehouseHeight 库位高度
	 */
	public double getWarehouseHeight() {
		return warehouseHeight;
	}

	/**
	 * 设置库位高度
	 *
	 * @param warehouseHeight 库位高度
	 */
	public void setWarehouseHeight(double warehouseHeight) {
		this.warehouseHeight = warehouseHeight;
	}

	/**
	 * 获取包装体积字符串表达式
	 *
	 * @return packageVolumeStr 包装体积字符串表达式
	 */
	public String getPackageVolumeStr() {
		return packageVolumeStr;
	}

	/**
	 * 设置包装体积字符串表达式
	 *
	 * @param packageVolumeStr 包装体积字符串表达式
	 */
	public void setPackageVolumeStr(String packageVolumeStr) {
		this.packageVolumeStr = packageVolumeStr;
	}

	/**
	 * 获取条码数组
	 *
	 * @return 条码数组
	 */
	public String getGoodsNos() {
		return goodsNos;
	}

	/**
	 * 
	 * 设置条码数组
	 *
	 * @param goodsNos 条码数组
	 */
	public void setGoodsNos(String goodsNos) {
		this.goodsNos = goodsNos;
	}

	/**
	 * 获取库存明细ID
	 *
	 * @return stockDetailId 库存明细ID
	 */
	public Integer getStockDetailId() {
		return stockDetailId;
	}

	/**
	 * 设置库存明细ID
	 *
	 * @param stockDetailId 库存明细ID
	 */
	public void setStockDetailId(Integer stockDetailId) {
		this.stockDetailId = stockDetailId;
	}

	/**
	 * 
	 * 获取订单编号
	 *
	 * @return
	 */
	public String getOrderCode() {
		return orderCode;
	}

	/**
	 * 
	 * 设置订单编号
	 *
	 * @param orderCode
	 */
	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}

	/**
	 * 获取包装总体积
	 *
	 * @return totalPackageVolume 包装总体积
	 */
	public Integer getTotalPackageVolume() {
		return totalPackageVolume;
	}

	/**
	 * 设置包装总体积
	 *
	 * @param totalPackageVolume 包装总体积
	 */
	public void setTotalPackageVolume(Integer totalPackageVolume) {
		this.totalPackageVolume = totalPackageVolume;
	}

	/**
	 * 获取剩余数量
	 *
	 * @return quantityIn 剩余数量
	 */
	public double getQuantityIn() {
		return quantityIn;
	}

	/**
	 * 设置剩余数量
	 *
	 * @param quantityIn 剩余数量
	 */
	public void setQuantityIn(double quantityIn) {
		this.quantityIn = quantityIn;
	}

	/**
	 * 获取剩余体积
	 *
	 * @return volumeIn 剩余体积
	 */
	public double getVolumeIn() {
		return volumeIn;
	}

	/**
	 * 设置剩余体积
	 *
	 * @param volumeIn 剩余体积
	 */
	public void setVolumeIn(double volumeIn) {
		this.volumeIn = volumeIn;
	}

	/**
	 * 获取商品包装宽度
	 *
	 * @return packWidth 商品包装宽度
	 */
	public double getPackWidth() {
		return packWidth;
	}

	/**
	 * 设置商品包装宽度
	 *
	 * @param packWidth 商品包装宽度
	 */
	public void setPackWidth(double packWidth) {
		this.packWidth = packWidth;
	}

	/**
	 * 获取商品包装高度
	 *
	 * @return packHeight 商品包装高度
	 */
	public double getPackHeight() {
		return packHeight;
	}

	/**
	 * 设置商品包装高度
	 *
	 * @param packHeigth 商品包装高度
	 */
	public void setPackHeight(double packHeight) {
		this.packHeight = packHeight;
	}

	/**
	 * 获取商品包装长度
	 *
	 * @return packLength 商品包装长度
	 */
	public double getPackLength() {
		return packLength;
	}

	/**
	 * 设置商品包装长度
	 *
	 * @param packLength 商品包装长度
	 */
	public void setPackLength(double packLength) {
		this.packLength = packLength;
	}

	/**
	 * 获取订单中货物件数
	 *
	 * @return Quantity 订单中货物件数
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置订单中货物件数
	 *
	 * @param Quantity 订单中货物件数
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取库位号(多个)
	 *
	 * @return warehouseCodes 库位号
	 */
	public String getWarehouseCodes() {
		return warehouseCodes;
	}

	/**
	 * 设置库位号(多个)
	 *
	 * @param warehouseCodes 库位号
	 */
	public void setWarehouseCodes(String warehouseCodes) {
		this.warehouseCodes = warehouseCodes;
	}

	/**
	 * 获取库位号(单个)
	 *
	 * @return warehouseCodes 库位号
	 */
	public String getWarehouseCode() {
		return warehouseCode;
	}

	/**
	 * 设置库位号 (单个)
	 *
	 * @param warehouseCodes 库位号
	 */
	public void setWarehouseCode(String warehouseCode) {
		this.warehouseCode = warehouseCode;
	}

	/**
	 * 获取序号
	 *
	 * @return seqNo 序号
	 */
	public Integer getSeqNo() {
		return seqNo;
	}

	/**
	 * 设置序号
	 *
	 * @param seqNo 序号
	 */
	public void setSeqNo(Integer seqNo) {
		this.seqNo = seqNo;
	}

	/**
	 * 获取订单编号
	 *
	 * @return orderId 订单编号
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 设置订单编号
	 *
	 * @param orderId 订单编号
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	/**
	 * 获取批次号
	 *
	 * @return lotNo 批次号
	 */
	public String getLotNo() {
		return lotNo;
	}

	/**
	 * 设置批次号
	 *
	 * @param lotNo 批次号
	 */
	public void setLotNo(String lotNo) {
		this.lotNo = lotNo;
	}

	/**
	 * 设置货物编号
	 *
	 * @param goodsNo 货物编号
	 */
	public void setGoodsNo(String goodsNo) {
		this.goodsNo = goodsNo;
	}

	/**
	 * 获取货物编号
	 *
	 * @return goodsNo 货物编号
	 */
	public String getGoodsNo() {
		return this.goodsNo;
	}

	/**
	 * 获取拣货单编号
	 * 
	 * @return pickListCode 拣货单编号
	 */
	public String getPickListCode() {
		return pickListCode;
	}

	/**
	 * 设置拣货单编号
	 * 
	 * @param pickListCode 拣货单编号
	 */
	public void setPickListCode(String pickListCode) {
		this.pickListCode = pickListCode;
	}

	/**
	 * 获取拣货单操作时间
	 *
	 * @return
	 */
	public String getOperateTime() {
		return operateTime;
	}

	/**
	 * 
	 * 设置拣货单操作时间
	 *
	 * @param operateTime
	 */
	public void setOperateTime(String operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 
	 * 获取仓库编号
	 *
	 * @return
	 */
	public String getChangkuCode() {
		return changkuCode;
	}

	/**
	 * 
	 * 设置仓库编号
	 *
	 * @param changkuCode
	 */
	public void setChangkuCode(String changkuCode) {
		this.changkuCode = changkuCode;
	}

	/**
	 * 
	 * 获取仓库名称
	 *
	 * @return
	 */
	public String getChangkuName() {
		return changkuName;
	}

	/**
	 * 
	 * 设置仓库名称
	 *
	 * @param changkuName
	 */
	public void setChangkuName(String changkuName) {
		this.changkuName = changkuName;
	}

	/**
	 * 
	 * 获取区域编号
	 *
	 * @return
	 */
	public String getQuyuCode() {
		return quyuCode;
	}

	/**
	 * 
	 * 设置区域编号
	 *
	 * @param quyuCode
	 */
	public void setQuyuCode(String quyuCode) {
		this.quyuCode = quyuCode;
	}

	/**
	 * 
	 * 获取区域名称
	 *
	 * @return
	 */
	public String getQuyuName() {
		return quyuName;
	}

	/**
	 * 
	 * 设置区域名称
	 *
	 * @param quyuCode
	 */
	public void setQuyuName(String quyuName) {
		this.quyuName = quyuName;
	}
}
