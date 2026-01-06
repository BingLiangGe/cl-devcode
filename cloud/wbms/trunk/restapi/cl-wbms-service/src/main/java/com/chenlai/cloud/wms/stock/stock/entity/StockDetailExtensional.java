/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.entity;

/**
 * 库存明细表的扩展类（用于查询）
 * 
 * @author infi.wang
 */
public class StockDetailExtensional extends StockDetail {

	private double warehouseLength;

	private double warehouseWidth;

	private double warehouseHeight;

	private double occupancyRate;

	private double inOccupancyRate;

	private String barCode;

	private String brand;

	private String supplierName;

	private String packageTypeName;

	private String ext1;

	private String ext2;

	private String ext3;

	private String ext4;

	private String ext5;

	private String ext6;

	private String ext7;

	private String ext8;

	private String ext9;

	private String ext10;

	private Integer totalQuantity;

	private String goodsNos;

	private Integer goodsTypeId;

	/**
	 * 获取货号
	 *
	 * @return barCode 货号
	 */
	public String getBarCode() {
		return barCode;
	}

	/**
	 * 设置货号
	 *
	 * @param barCode 货号
	 */
	public void setBarCode(String barCode) {
		this.barCode = barCode;
	}

	/**
	 * 获取品牌
	 *
	 * @return brand 品牌
	 */
	public String getBrand() {
		return brand;
	}

	/**
	 * 设置品牌
	 *
	 * @param brand 品牌
	 */
	public void setBrand(String brand) {
		this.brand = brand;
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
	 * 获取包装名称
	 *
	 * @return packageTypeName 包装名称
	 */
	public String getPackageTypeName() {
		return packageTypeName;
	}

	/**
	 * 设置包装名称
	 *
	 * @param packageTypeName 包装名称
	 */
	public void setPackageTypeName(String packageTypeName) {
		this.packageTypeName = packageTypeName;
	}

	/**
	 * 获取扩展属性1
	 *
	 * @return ext1 扩展属性1
	 */
	public String getExt1() {
		return ext1;
	}

	/**
	 * 设置扩展属性1
	 *
	 * @param ext1 扩展属性1
	 */
	public void setExt1(String ext1) {
		this.ext1 = ext1;
	}

	/**
	 * 获取扩展属性2
	 *
	 * @return ext2 扩展属性2
	 */
	public String getExt2() {
		return ext2;
	}

	/**
	 * 设置扩展属性2
	 *
	 * @param ext2 扩展属性2
	 */
	public void setExt2(String ext2) {
		this.ext2 = ext2;
	}

	/**
	 * 获取扩展属性3
	 *
	 * @return ext3 扩展属性3
	 */
	public String getExt3() {
		return ext3;
	}

	/**
	 * 设置扩展属性3
	 *
	 * @param ext3 扩展属性3
	 */
	public void setExt3(String ext3) {
		this.ext3 = ext3;
	}

	/**
	 * 获取扩展属性4
	 *
	 * @return ext4 扩展属性4
	 */
	public String getExt4() {
		return ext4;
	}

	/**
	 * 设置扩展属性4
	 *
	 * @param ext4 扩展属性4
	 */
	public void setExt4(String ext4) {
		this.ext4 = ext4;
	}

	/**
	 * 获取扩展属性5
	 *
	 * @return ext5 扩展属性5
	 */
	public String getExt5() {
		return ext5;
	}

	/**
	 * 设置扩展属性5
	 *
	 * @param ext5 扩展属性5
	 */
	public void setExt5(String ext5) {
		this.ext5 = ext5;
	}

	/**
	 * 获取扩展属性6
	 *
	 * @return ext6 扩展属性6
	 */
	public String getExt6() {
		return ext6;
	}

	/**
	 * 设置扩展属性6
	 *
	 * @param ext6 扩展属性6
	 */
	public void setExt6(String ext6) {
		this.ext6 = ext6;
	}

	/**
	 * 获取扩展属性7
	 *
	 * @return ext7 扩展属性7
	 */
	public String getExt7() {
		return ext7;
	}

	/**
	 * 设置扩展属性7
	 *
	 * @param ext7 扩展属性7
	 */
	public void setExt7(String ext7) {
		this.ext7 = ext7;
	}

	/**
	 * 获取扩展属性8
	 *
	 * @return ext8 扩展属性8
	 */
	public String getExt8() {
		return ext8;
	}

	/**
	 * 设置扩展属性8
	 *
	 * @param ext8 扩展属性8
	 */
	public void setExt8(String ext8) {
		this.ext8 = ext8;
	}

	/**
	 * 获取扩展属性9
	 *
	 * @return ext9 扩展属性9
	 */
	public String getExt9() {
		return ext9;
	}

	/**
	 * 设置扩展属性9
	 *
	 * @param ext9 扩展属性9
	 */
	public void setExt9(String ext9) {
		this.ext9 = ext9;
	}

	/**
	 * 获取扩展属性10
	 *
	 * @return ext10 扩展属性10
	 */
	public String getExt10() {
		return ext10;
	}

	/**
	 * 设置扩展属性10
	 *
	 * @param ext10 扩展属性10
	 */
	public void setExt10(String ext10) {
		this.ext10 = ext10;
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
	 * 获取货物类型
	 *
	 * @return goodsTypeId 货物类型
	 */
	public Integer getGoodsTypeId() {
		return goodsTypeId;
	}

	/**
	 * 设置货物类型
	 *
	 * @param goodsNos 货物类型
	 */
	public void setGoodsTypeId(Integer goodsTypeId) {
		this.goodsTypeId = goodsTypeId;
	}

	/**
	 * 获取货物代码数组
	 *
	 * @return goodsNos 货物代码数组
	 */
	public String getGoodsNos() {
		return goodsNos;
	}

	/**
	 * 设置货物代码数组
	 *
	 * @param goodsNos 货物代码数组
	 */
	public void setGoodsNos(String goodsNos) {
		this.goodsNos = goodsNos;
	}

	/**
	 * 获取库位长度
	 *
	 * @return warehouseLength 库位长度
	 */
	public double getWarehouseLength() {
		return warehouseLength;
	}

	/**
	 * 设置库位长度
	 *
	 * @param warehouseLength 库位长度
	 */
	public void setWarehouseLength(double warehouseLength) {
		this.warehouseLength = warehouseLength;
	}

	/**
	 * 获取库位宽度
	 *
	 * @return warehouseWidth 库位宽度
	 */
	public double getWarehouseWidth() {
		return warehouseWidth;
	}

	/**
	 * 设置库位宽度
	 *
	 * @param warehouseWidth 库位宽度
	 */
	public void setWarehouseWidth(double warehouseWidth) {
		this.warehouseWidth = warehouseWidth;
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
	 * 获取货物体积占用率
	 *
	 * @return occupancyRate 货物体积占用率
	 */
	public double getOccupancyRate() {
		return occupancyRate;
	}

	/**
	 * 设置货物体积占用率
	 *
	 * @param occupancyRate 货物体积占用率
	 */
	public void setOccupancyRate(double occupancyRate) {
		this.occupancyRate = occupancyRate;
	}

	/**
	 * 获取未占用的空间百分比
	 *
	 * @return inOccupancyRate 未占用的空间百分比
	 */
	public double getInOccupancyRate() {
		return inOccupancyRate;
	}

	/**
	 * 设置未占用的空间百分比
	 *
	 * @param inOccupancyRate 未占用的空间百分比
	 */
	public void setInOccupancyRate(double inOccupancyRate) {
		this.inOccupancyRate = inOccupancyRate;
	}
}
