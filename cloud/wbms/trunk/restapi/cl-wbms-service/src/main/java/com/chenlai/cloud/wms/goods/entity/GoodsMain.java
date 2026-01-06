/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.goods.entity;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 货物的公共属性字段，无货号,颜色，尺码等货物特性字段
 * 
 * @author swing.luo
 */
public class GoodsMain extends AbstractStaticEntity {

	private Integer tenantId;

	private String goodsName;

	private String branchCode;

	private Integer goodsTypeId;

	private Integer packageTypeId;

	private Double unitWeight;

	private Double unitVolume;

	private String supplierName;

	private Integer customerId;

	private String barCode;

	private String brand;

	private String imgUrl;

	private String remark;

	private Double length;

	private Double width;

	private Double height;

	private List<GoodsSub> children;

	private List<String> goodsIds;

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
	 * 获取货物名称
	 *
	 * @return goodsName 货物名称
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * 设置货物名称
	 *
	 * @param goodsName 货物名称
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * 获取所属网点
	 *
	 * @return branchCode 所属网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置所属网点
	 *
	 * @param branchCode 所属网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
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
	 * @param goodsTypeId 货物类型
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
	 * 获取单件重量(kg)
	 *
	 * @return unitWeight 单件重量(kg)
	 */
	public Double getUnitWeight() {
		return unitWeight;
	}

	/**
	 * 设置单件重量(kg)
	 *
	 * @param unitWeight 单件重量(kg)
	 */
	public void setUnitWeight(Double unitWeight) {
		this.unitWeight = unitWeight;
	}

	/**
	 * 获取单件体积(m³)
	 *
	 * @return unitVolume 单件体积(m³)
	 */
	public Double getUnitVolume() {
		return unitVolume;
	}

	/**
	 * 设置单件体积(m³)
	 *
	 * @param unitVolume 单件体积(m³)
	 */
	public void setUnitVolume(Double unitVolume) {
		this.unitVolume = unitVolume;
	}

	/**
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置备注
	 *
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 获取长
	 *
	 * @return length 长
	 */
	public Double getLength() {
		return length;
	}

	/**
	 * 设置长
	 *
	 * @param length 长
	 */
	public void setLength(Double length) {
		this.length = length;
	}

	/**
	 * 获取宽
	 *
	 * @return widht 宽
	 */
	public Double getWidth() {
		return width;
	}

	/**
	 * 设置宽
	 *
	 * @param widht 宽
	 */
	public void setWidth(Double width) {
		this.width = width;
	}

	/**
	 * 获取高
	 *
	 * @return height 高
	 */
	public Double getHeight() {
		return height;
	}

	/**
	 * 设置高
	 *
	 * @param height 高
	 */
	public void setHeight(Double height) {
		this.height = height;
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
	 * 获取所属客户
	 *
	 * @return customerId 所属客户
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 设置所属客户
	 *
	 * @param customerId 所属客户
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 设置客户货号
	 *
	 * @param barCode 客户货号
	 */
	public void setBarCode(String barCode) {
		this.barCode = barCode;
	}

	/**
	 * 获取客户货号
	 *
	 * @return barCode 客户货号
	 */
	public String getBarCode() {
		return this.barCode;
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
	 * 获取品牌
	 *
	 * @return brand 品牌
	 */
	public String getBrand() {
		return this.brand;
	}

	/**
	 * 设置商品图片保存路径
	 *
	 * @param imgUrl 商品图片保存路径
	 */
	public void setImgUrl(String imgUrl) {
		this.imgUrl = imgUrl;
	}

	/**
	 * 获取商品图片保存路径
	 *
	 * @return imgUrl 商品图片保存路径
	 */
	public String getImgUrl() {
		return this.imgUrl;
	}

	public List<GoodsSub> getChildren() {
		return children;
	}

	public void setChildren(List<GoodsSub> children) {
		this.children = children;
	}

	/**
	 * 获取货物ID集合
	 *
	 * @return goodsIds 货物ID集合
	 */
	public List<String> getGoodsIds() {
		return goodsIds;
	}

	/**
	 * 设置货物ID集合
	 * 
	 * @param goodsIds 货物ID集合
	 */
	public void setGoodsIds(List<String> goodsIds) {
		this.goodsIds = goodsIds;
	}
}
