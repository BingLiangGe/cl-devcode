/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 运单货物明细实体类
 * 
 * @author Lance.Lin
 */
public class WayBillGoods extends DynamicEntity {

	private static final long serialVersionUID = 4154289272647899850L;

	/**
	 * 获取主键自增长
	 *
	 * @return billDetailId 主键自增长
	 */
	public Integer getBillDetailId() {
		return this.getValue("billDetailId");
	}

	/**
	 * 设置主键自增长
	 * 
	 * @param billDetailId 主键自增长
	 */
	public void setBillDetailId(Integer billDetailId) {
		this.setValue("billDetailId", billDetailId);
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return this.getValue("tenantId");
	}

	/**
	 * 设置租户ID
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.setValue("tenantId", tenantId);
	}

	/**
	 * 获取关联运单信息表
	 *
	 * @return wayBillNo 关联运单信息表
	 */
	public String getWayBillNo() {
		return this.getValue("wayBillNo");
	}

	/**
	 * 设置关联运单信息表
	 * 
	 * @param wayBillNo 关联运单信息表
	 */
	public void setWayBillNo(String wayBillNo) {
		this.setValue("wayBillNo", wayBillNo);
	}

	/**
	 * 获取货物ID
	 *
	 * @return goodsId 货物ID
	 */
	public Integer getGoodsId() {
		return this.getValue("goodsId");
	}

	/**
	 * 设置货物ID
	 * 
	 * @param goodsId 货物ID
	 */
	public void setGoodsId(Integer goodsId) {
		this.setValue("goodsId", goodsId);
	}

	/**
	 * 获取关联基础资料维护的货物信息表，加载本网点所属的中心所定义的所有的货物。可以手工输入也可以下拉选择。
	 *
	 * @return goodsName 关联基础资料维护的货物信息表，加载本网点所属的中心所定义的所有的货物。可以手工输入也可以下拉选择。
	 */
	public String getGoodsName() {
		return this.getValue("goodsName");
	}

	/**
	 * 设置关联基础资料维护的货物信息表，加载本网点所属的中心所定义的所有的货物。可以手工输入也可以下拉选择。
	 * 
	 * @param goodsName 关联基础资料维护的货物信息表，加载本网点所属的中心所定义的所有的货物。可以手工输入也可以下拉选择。
	 */
	public void setGoodsName(String goodsName) {
		this.setValue("goodsName", goodsName);
	}

	/**
	 * 获取关联基础资料维护的货物类型表，加载本网点所属的中心所定义的货物类型。
	 *
	 * @return goodsTypeId 关联基础资料维护的货物类型表，加载本网点所属的中心所定义的货物类型。
	 */
	public Integer getGoodsTypeId() {
		return this.getValue("goodsTypeId");
	}

	/**
	 * 设置关联基础资料维护的货物类型表，加载本网点所属的中心所定义的货物类型。
	 * 
	 * @param goodsTypeId 关联基础资料维护的货物类型表，加载本网点所属的中心所定义的货物类型。
	 */
	public void setGoodsTypeId(Integer goodsTypeId) {
		this.setValue("goodsTypeId", goodsTypeId);
	}

	/**
	 * 获取关联基础资料维护的包装类型表，加载本网点所属中心定义的包装类型。
	 *
	 * @return packageTypeId 关联基础资料维护的包装类型表，加载本网点所属中心定义的包装类型。
	 */
	public Integer getPackageTypeId() {
		return this.getValue("packageTypeId");
	}

	/**
	 * 设置关联基础资料维护的包装类型表，加载本网点所属中心定义的包装类型。
	 * 
	 * @param packageTypeId 关联基础资料维护的包装类型表，加载本网点所属中心定义的包装类型。
	 */
	public void setPackageTypeId(Integer packageTypeId) {
		this.setValue("packageTypeId", packageTypeId);
	}

	/**
	 * 获取件数
	 *
	 * @return quanTity 件数
	 */
	public Integer getQuantity() {
		return this.getValue("quantity");
	}

	/**
	 * 设置件数
	 * 
	 * @param quanTity 件数
	 */
	public void setQuantity(Integer quantity) {
		this.setValue("quantity", quantity);
	}

	/**
	 * 获取手动输入，单位：千克。
	 *
	 * @return weight 手动输入，单位：千克。
	 */
	public double getWeight() {
		return this.getValue("weight");
	}

	/**
	 * 设置手动输入，单位：千克。
	 * 
	 * @param weight 手动输入，单位：千克。
	 */
	public void setWeight(double weight) {
		this.setValue("weight", weight);
	}

	/**
	 * 获取手动输入，单位：米。
	 *
	 * @return length 手动输入，单位：米。
	 */
	public double getLength() {
		return this.getValue("length");
	}

	/**
	 * 设置手动输入，单位：米。
	 * 
	 * @param length 手动输入，单位：米。
	 */
	public void setLength(double length) {
		this.setValue("length", length);
	}

	/**
	 * 获取手动输入，单位：米。
	 *
	 * @return width 手动输入，单位：米。
	 */
	public double getWidth() {
		return this.getValue("width");
	}

	/**
	 * 设置手动输入，单位：米。
	 * 
	 * @param width 手动输入，单位：米。
	 */
	public void setWidth(double width) {
		this.setValue("width", width);
	}

	/**
	 * 获取手动输入，单位：米。
	 *
	 * @return height 手动输入，单位：米。
	 */
	public double getHeight() {
		return this.getValue("height");
	}

	/**
	 * 设置手动输入，单位：米。
	 * 
	 * @param height 手动输入，单位：米。
	 */
	public void setHeight(double height) {
		this.setValue("height", height);
	}

	/**
	 * 获取计算或手工输入，单位：立方米。
	 *
	 * @return volume 计算或手工输入，单位：立方米。
	 */
	public double getVolume() {
		return this.getValue("volume");
	}

	/**
	 * 设置计算或手工输入，单位：立方米。
	 * 
	 * @param volume 计算或手工输入，单位：立方米。
	 */
	public void setVolume(double volume) {
		this.setValue("volume", volume);
	}

	/**
	 * 获取下拉选项有：1：体积，2：重量，3：件数
	 *
	 * @return calfeeMode 下拉选项有：1：体积，2：重量，3：件数
	 */
	public Integer getCalfeeMode() {
		return this.getValue("calfeeMode");
	}

	/**
	 * 设置下拉选项有：1：体积，2：重量，3：件数
	 * 
	 * @param calfeeMode 下拉选项有：1：体积，2：重量，3：件数
	 */
	public void setCalfeeMode(Integer calfeeMode) {
		this.setValue("calfeeMode", calfeeMode);
	}

	/**
	 * 获取手动输入
	 *
	 * @return goodsValue 手动输入
	 */
	public double getGoodsValue() {
		return this.getValue("goodsValue");
	}

	/**
	 * 设置手动输入
	 * 
	 * @param goodsValue 手动输入
	 */
	public void setGoodsValue(double goodsValue) {
		this.setValue("goodsValue", goodsValue);
	}

	/**
	 * 获取可函数进行计算，也可以手动输入。
	 *
	 * @return freight 可函数进行计算，也可以手动输入。
	 */
	public double getFreight() {
		return this.getValue("freight");
	}

	/**
	 * 设置可函数进行计算，也可以手动输入。
	 * 
	 * @param freight 可函数进行计算，也可以手动输入。
	 */
	public void setFreight(double freight) {
		this.setValue("freight", freight);
	}

	/**
	 * 获取使用函数计算，不可输入
	 *
	 * @return insurance 使用函数计算，不可输入
	 */
	public double getInsurance() {
		return this.getValue("insurance");
	}

	/**
	 * 设置使用函数计算，不可输入
	 * 
	 * @param insurance 使用函数计算，不可输入
	 */
	public void setInsurance(double insurance) {
		this.setValue("insurance", insurance);
	}

	/**
	 * 获取使用函数计算，不可输入
	 *
	 * @return transferFee 使用函数计算，不可输入
	 */
	public double getTransferFee() {
		return this.getValue("transferFee");
	}

	/**
	 * 设置使用函数计算，不可输入
	 * 
	 * @param transferFee 使用函数计算，不可输入
	 */
	public void setTransferFee(double transferFee) {
		this.setValue("transferFee", transferFee);
	}

	/**
	 * 获取使用函数计算，此字段隐藏
	 *
	 * @return deliveryFee 使用函数计算，此字段隐藏
	 */
	public double getDeliveryFee() {
		return this.getValue("deliveryFee");
	}

	/**
	 * 设置使用函数计算，此字段隐藏
	 * 
	 * @param deliveryFee 使用函数计算，此字段隐藏
	 */
	public void setDeliveryFee(double deliveryFee) {
		this.setValue("deliveryFee", deliveryFee);
	}

	/**
	 * 获取操作网点编号
	 *
	 * @return branchCode 操作网点编号
	 */
	public String getBranchCode() {
		return this.getValue("branchCode");
	}

	/**
	 * 设置操作网点编号
	 * 
	 * @param branchCode 操作网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.setValue("branchCode", branchCode);
	}

	@Override
	public String toString() {
		return "WayBillGoods [getBillDetailId()=" + getBillDetailId() + ", getTenantId()=" + getTenantId() + ", getWayBillNo()=" + getWayBillNo()
				+ ", getGoodsId()=" + getGoodsId() + ", getGoodsTypeId()=" + getGoodsTypeId() + ", getBranchCode()=" + getBranchCode() + "]";
	}
}
