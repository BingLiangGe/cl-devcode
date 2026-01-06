package com.chenlai.cloud.wms.goods.packagetype.entity;

import java.math.BigDecimal;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

public class PackageType extends AbstractStaticEntity {

	private Integer packageTypeId;

	private Integer tenantId;

	private String branchCode;

	private String packageTypeCode;

	private String packageTypeName;

	private Integer parentId;

	private Integer goodsTypeId;

	private BigDecimal length;

	private BigDecimal width;

	private BigDecimal height;

	private String unit;

	private Integer level;

	private Integer packQuantity;

	private String remark;

	private BigDecimal maxWeight;

	private Integer inUse;

	/**
	 * 获取使用中（状态）
	 *
	 * @return 使用中（状态）
	 */
	public Integer getInUse() {
		return inUse;
	}

	/**
	 * 设置使用中（状态）
	 *
	 * @param inUse 使用中（状态）
	 */
	public void setInUse(Integer inUse) {
		this.inUse = inUse;
	}

	/**
	 * 
	 * 获取限重
	 *
	 * @return maxWeight
	 */
	public BigDecimal getMaxWeight() {
		return maxWeight;
	}

	/**
	 * 
	 * 设置限重
	 *
	 * @param maxWeight
	 */
	public void setMaxWeight(BigDecimal maxWeight) {
		this.maxWeight = maxWeight;
	}

	/**
	 * 
	 * 包装类型ID
	 *
	 * @return
	 */
	public Integer getPackageTypeId() {
		return packageTypeId;
	}

	/**
	 * 
	 * 包装类型ID
	 *
	 * @param packageTypeId
	 */
	public void setPackageTypeId(Integer packageTypeId) {
		this.packageTypeId = packageTypeId;
	}

	/**
	 * 
	 * 租户ID
	 *
	 * @return
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 
	 * 租户ID
	 *
	 * @param tenantId
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 
	 * 财务中心
	 *
	 * @return
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 
	 * 财务中心
	 *
	 * @param branchCode
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 
	 * 包装类型编码
	 *
	 * @return
	 */
	public String getPackageTypeCode() {
		return packageTypeCode;
	}

	/**
	 * 
	 * 包装类型编码
	 *
	 * @param packageTypeCode
	 */
	public void setPackageTypeCode(String packageTypeCode) {
		this.packageTypeCode = packageTypeCode;
	}

	/**
	 * 
	 * 包装类型名称
	 *
	 * @return
	 */
	public String getPackageTypeName() {
		return packageTypeName;
	}

	/**
	 * 
	 * 包装类型名称
	 *
	 * @param packageTypeName
	 */
	public void setPackageTypeName(String packageTypeName) {
		this.packageTypeName = packageTypeName;
	}

	/**
	 * 
	 * 父级id
	 *
	 * @return
	 */
	public Integer getParentId() {
		return parentId;
	}

	/**
	 * 
	 * 父级id
	 *
	 * @param parentId
	 */
	public void setParentId(Integer parentId) {
		this.parentId = parentId;
	}

	/**
	 * 
	 * 货物类型
	 *
	 * @return
	 */
	public Integer getGoodsTypeId() {
		return goodsTypeId;
	}

	/**
	 * 
	 * 货物类型
	 *
	 * @param goodsTypeId
	 */
	public void setGoodsTypeId(Integer goodsTypeId) {
		this.goodsTypeId = goodsTypeId;
	}

	/**
	 * 
	 * 长
	 *
	 * @return
	 */
	public BigDecimal getLength() {
		return length;
	}

	/**
	 * 
	 * 长
	 *
	 * @param length
	 */
	public void setLength(BigDecimal length) {
		this.length = length;
	}

	/**
	 * 
	 * 宽
	 *
	 * @return
	 */
	public BigDecimal getWidth() {
		return width;
	}

	/**
	 * 
	 * 宽
	 */
	public void setWidth(BigDecimal width) {
		this.width = width;
	}

	/**
	 * 
	 * 高
	 *
	 * @return
	 */
	public BigDecimal getHeight() {
		return height;
	}

	/**
	 * 
	 * 高
	 *
	 * @param height
	 */
	public void setHeight(BigDecimal height) {
		this.height = height;
	}

	/**
	 * 
	 * 单位
	 *
	 * @return
	 */
	public String getUnit() {
		return unit;
	}

	/**
	 * 
	 * 单位
	 *
	 * @param unit
	 */
	public void setUnit(String unit) {
		this.unit = unit;
	}

	/**
	 * 
	 * 包装等级
	 *
	 * @return
	 */
	public Integer getLevel() {
		return level;
	}

	/**
	 * 
	 * 包装等级
	 *
	 * @param level
	 */
	public void setLevel(Integer level) {
		this.level = level;
	}

	/**
	 * 
	 * 包装数量
	 *
	 * @return
	 */
	public Integer getPackQuantity() {
		return packQuantity;
	}

	/**
	 * 
	 * 包装数量
	 *
	 * @param packQuantity
	 */
	public void setPackQuantity(Integer packQuantity) {
		this.packQuantity = packQuantity;
	}

	/**
	 * 
	 * 备注
	 *
	 * @return
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 
	 * 备注
	 *
	 * @param remark
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

}