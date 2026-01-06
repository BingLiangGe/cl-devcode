/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.goods.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 商品货物实体
 * 
 * @author swing.luo
 */
public class Goods extends AbstractStaticEntity {

	private Integer tenantId;

	private Integer goodsId;

	private String goodsCode;

	private String goodsName;

	private String branchCode;

	private Integer goodsTypeId;

	private String goodsTypeName;

	private Integer packageTypeId;

	private String packageTypeName;

	private Double unitWeight;

	private Double unitVolume;

	private String remark;

	private Double length;

	private Double width;

	private Double height;

	private String supplierName;

	private Integer customerId;

	// 增加客户编号和名称 Bill XU
	private String customerCode;

	private String customerName;

	private String ext1;

	private String ext2;

	private String ext3;

	private String ext4;

	private String ext5;

	// 辅助属性 货物属性（尺寸：xx, 颜色：ff）
	private String properties;

	private String ext6;

	private String ext7;

	private String ext8;

	private String ext9;

	private String ext10;

	private String barCode;

	private String brand;

	private String imgUrl;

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
	 * 获取货物ID#自增长
	 *
	 * @return goodsId 货物ID#自增长
	 */
	public Integer getGoodsId() {
		return goodsId;
	}

	/**
	 * 设置货物ID#自增长
	 *
	 * @param goodsId 货物ID#自增长
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 获取货物代码#条形码也是这个
	 *
	 * @return goodsCode 货物代码#条形码也是这个
	 */
	public String getGoodsCode() {
		return goodsCode;
	}

	/**
	 * 设置货物代码#条形码也是这个
	 *
	 * @param goodsCode 货物代码#条形码也是这个
	 */
	public void setGoodsCode(String goodsCode) {
		this.goodsCode = goodsCode;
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
	 * 获取货物类型名称
	 *
	 * @return goodsTypeName 货物类型
	 */
	public String getGoodsTypeName() {
		return goodsTypeName;
	}

	/**
	 * 设置货物类型名称
	 *
	 * @param goodsTypeName 货物类型名称
	 */
	public void setGoodsTypeName(String goodsTypeName) {
		this.goodsTypeName = goodsTypeName;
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
	 * 获取包装类型名称
	 *
	 * @return packageTypeName 包装类型名称
	 */
	public String getPackageTypeName() {
		return packageTypeName;
	}

	/**
	 * 设置包装类型名称
	 *
	 * @param packageTypeName 包装类型名称
	 */
	public void setPackageTypeName(String packageTypeName) {
		this.packageTypeName = packageTypeName;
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
	 * 获取客户编号
	 * 
	 * @return
	 */
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * 设置客户编号
	 * 
	 * @param customerCode
	 */
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	/**
	 * 获取客户名称
	 * 
	 * @return
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * 设置客户名称
	 * 
	 * @param customerName
	 */
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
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
	 * 获取扩展字段1
	 *
	 * @return ext1 扩展字段1
	 */
	public String getExt1() {
		return ext1;
	}

	/**
	 * 设置扩展字段1
	 *
	 * @param ext1 扩展字段1
	 */
	public void setExt1(String ext1) {
		this.ext1 = ext1;
	}

	/**
	 * 获取扩展字段2
	 *
	 * @return ext2 扩展字段2
	 */
	public String getExt2() {
		return ext2;
	}

	/**
	 * 设置扩展字段2
	 *
	 * @param ext2 扩展字段2
	 */
	public void setExt2(String ext2) {
		this.ext2 = ext2;
	}

	/**
	 * 获取扩展字段3
	 *
	 * @return ext3 扩展字段3
	 */
	public String getExt3() {
		return ext3;
	}

	/**
	 * 设置扩展字段3
	 *
	 * @param ext3 扩展字段3
	 */
	public void setExt3(String ext3) {
		this.ext3 = ext3;
	}

	/**
	 * 获取扩展字段4
	 *
	 * @return ext4 扩展字段4
	 */
	public String getExt4() {
		return ext4;
	}

	/**
	 * 设置扩展字段4
	 *
	 * @param ext4 扩展字段4
	 */
	public void setExt4(String ext4) {
		this.ext4 = ext4;
	}

	/**
	 * 获取扩展字段5
	 *
	 * @return ext5 扩展字段5
	 */
	public String getExt5() {
		return ext5;
	}

	/**
	 * 设置扩展字段5
	 *
	 * @param ext5 扩展字段5
	 */
	public void setExt5(String ext5) {
		this.ext5 = ext5;
	}

	public String getProperties() {
		return properties;
	}

	public void setProperties(String properties) {
		this.properties = properties;
	}

	/**
	 * 设置根据货物类型产生的属性值
	 *
	 * @param ext6 根据货物类型产生的属性值
	 */
	public void setExt6(String ext6) {
		this.ext6 = ext6;
	}

	/**
	 * 获取根据货物类型产生的属性值
	 *
	 * @return ext6 根据货物类型产生的属性值
	 */
	public String getExt6() {
		return this.ext6;
	}

	/**
	 * 设置根据货物类型产生的属性值
	 *
	 * @param ext7 根据货物类型产生的属性值
	 */
	public void setExt7(String ext7) {
		this.ext7 = ext7;
	}

	/**
	 * 获取根据货物类型产生的属性值
	 *
	 * @return ext7 根据货物类型产生的属性值
	 */
	public String getExt7() {
		return this.ext7;
	}

	/**
	 * 设置根据货物类型产生的属性值
	 *
	 * @param ext8 根据货物类型产生的属性值
	 */
	public void setExt8(String ext8) {
		this.ext8 = ext8;
	}

	/**
	 * 获取根据货物类型产生的属性值
	 *
	 * @return ext8 根据货物类型产生的属性值
	 */
	public String getExt8() {
		return this.ext8;
	}

	/**
	 * 设置根据货物类型产生的属性值
	 *
	 * @param ext9 根据货物类型产生的属性值
	 */
	public void setExt9(String ext9) {
		this.ext9 = ext9;
	}

	/**
	 * 获取根据货物类型产生的属性值
	 *
	 * @return ext9 根据货物类型产生的属性值
	 */
	public String getExt9() {
		return this.ext9;
	}

	/**
	 * 设置根据货物类型产生的属性值
	 *
	 * @param ext10 根据货物类型产生的属性值
	 */
	public void setExt10(String ext10) {
		this.ext10 = ext10;
	}

	/**
	 * 获取根据货物类型产生的属性值
	 *
	 * @return ext10 根据货物类型产生的属性值
	 */
	public String getExt10() {
		return this.ext10;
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
}
