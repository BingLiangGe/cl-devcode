/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.warehouse.entity;

import java.math.BigDecimal;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

public class WarehouseInfo extends AbstractStaticEntity {

	private Integer warehouseId;

	private Integer tenantId;

	private String warehouseCode;

	private String warehouseName;

	private String branchCode;

	private Integer parentId;

	private String parentName;

	private Integer warehouseType;

	private Integer sortOrder;

	private BigDecimal length;

	private BigDecimal width;

	private BigDecimal height;

	private Integer rows;

	private Integer columns;

	private Integer layers;

	private String remark;

	private String wholeCode;

	private boolean isRoot;

	private List<WarehouseInfo> childNodes;

	private List<WarehouseInfo> parentOrEqualNodes;

	private Integer isRow;

	/**
	 * 获取是否为排
	 *
	 * @return isRow 是否为排
	 */
	public Integer getIsRow() {
		return isRow;
	}

	/**
	 * 设置是否为排
	 *
	 * @param isRow 是否为排
	 */
	public void setIsRow(Integer isRow) {
		this.isRow = isRow;
	}

	/**
	 *
	 * 主键ID
	 *
	 * @return
	 */
	public Integer getWarehouseId() {
		return warehouseId;
	}

	/**
	 *
	 * 主键ID
	 *
	 * @return
	 */
	public void setWarehouseId(Integer warehouseId) {
		this.warehouseId = warehouseId;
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
	 * @return
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 *
	 * 仓库编号
	 *
	 * @return
	 */
	public String getWarehouseCode() {
		return warehouseCode;
	}

	/**
	 *
	 * 仓库编号
	 *
	 * @return
	 */
	public void setWarehouseCode(String warehouseCode) {
		this.warehouseCode = warehouseCode == null ? null : warehouseCode.trim();
	}

	/**
	 *
	 * 仓库名称
	 *
	 * @return
	 */
	public String getWarehouseName() {
		return warehouseName;
	}

	/**
	 *
	 * 仓库名称
	 *
	 * @return
	 */
	public void setWarehouseName(String warehouseName) {
		this.warehouseName = warehouseName == null ? null : warehouseName.trim();
	}

	/**
	 *
	 * 父级ID
	 *
	 * @return
	 */
	public Integer getParentId() {
		return parentId;
	}

	/**
	 *
	 * 父级ID
	 *
	 * @return
	 */
	public void setParentId(Integer parentId) {
		this.parentId = parentId;
	}

	/**
	 *
	 * 库位类型
	 *
	 * @return
	 */
	public Integer getWarehouseType() {
		return warehouseType;
	}

	/**
	 *
	 * 库位类型
	 *
	 * @return
	 */
	public void setWarehouseType(Integer warehouseType) {
		this.warehouseType = warehouseType;
	}

	/**
	 *
	 * 排序号，排序号只是针对同一层级进行排序
	 *
	 * @return
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 *
	 * 排序号，排序号只是针对同一层级进行排序
	 *
	 * @return
	 */
	public void setSortOrder(Integer sortOrder) {
		this.sortOrder = sortOrder;
	}

	/**
	 *
	 * 仓位长（单位cm）
	 *
	 * @return
	 */
	public BigDecimal getLength() {
		return length;
	}

	/**
	 *
	 * 仓位长（单位cm）
	 *
	 * @return
	 */
	public void setLength(BigDecimal length) {
		this.length = length;
	}

	/**
	 *
	 * 仓位宽（单位cm）
	 *
	 * @return
	 */
	public BigDecimal getWidth() {
		return width;
	}

	/**
	 *
	 * 仓位宽（单位cm）
	 *
	 * @return
	 */
	public void setWidth(BigDecimal width) {
		this.width = width;
	}

	/**
	 *
	 * 仓位高（单位cm）
	 *
	 * @return
	 */
	public BigDecimal getHeight() {
		return height;
	}

	/**
	 *
	 * 仓位高（单位cm）
	 *
	 * @return
	 */
	public void setHeight(BigDecimal height) {
		this.height = height;
	}

	/**
	 *
	 * 排数，指最后一级（一般是巷道）所包含的排数，只有最后一级才能输入值，而且是必填
	 *
	 * @return
	 */
	public Integer getRows() {
		return rows;
	}

	/**
	 *
	 * 排数，指最后一级（一般是巷道）所包含的排数，只有最后一级才能输入值，而且是必填
	 *
	 * @return
	 */
	public void setRows(Integer rows) {
		this.rows = rows;
	}

	/**
	 *
	 * 列数，指最后一级（一般是巷道）所包含的列数，只有最后一级才能输入值，而且是必填
	 *
	 * @return
	 */
	public Integer getColumns() {
		return columns;
	}

	/**
	 *
	 * 列数，指最后一级（一般是巷道）所包含的列数，只有最后一级才能输入值，而且是必填
	 *
	 * @return
	 */
	public void setColumns(Integer columns) {
		this.columns = columns;
	}

	/**
	 *
	 * 层数，指最后一级（一般是巷道）所包含的层数，只有最后一级才能输入值，而且是必填
	 *
	 * @return
	 */
	public Integer getLayers() {
		return layers;
	}

	/**
	 *
	 * 层数，指最后一级（一般是巷道）所包含的层数，只有最后一级才能输入值，而且是必填
	 *
	 * @return
	 */
	public void setLayers(Integer layers) {
		this.layers = layers;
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
	 * @return
	 */
	public void setRemark(String remark) {
		this.remark = remark == null ? null : remark.trim();
	}

	/**
	 *
	 * 子节点
	 *
	 * @return
	 */
	public List<WarehouseInfo> getChildNodes() {
		return childNodes;
	}

	/**
	 *
	 * 子节点
	 *
	 * @return
	 */
	public void setChildNodes(List<WarehouseInfo> childNodes) {
		this.childNodes = childNodes;
	}

	/**
	 *
	 * 为所有上级编码加本级编码的组合
	 *
	 * @return
	 */
	public String getWholeCode() {
		return wholeCode;
	}

	/**
	 *
	 * 为所有上级编码加本级编码的组合
	 *
	 * @return
	 */
	public void setWholeCode(String wholeCode) {
		this.wholeCode = wholeCode;
	}

	/**
	 *
	 * 是否是根节点 false：不是 true：是
	 *
	 * @return
	 */
	public boolean isRoot() {
		return isRoot;
	}

	/**
	 *
	 * 是否是根节点 false：不是 true：是
	 *
	 * @param isRoot
	 */
	public void setRoot(boolean isRoot) {
		this.isRoot = isRoot;
	}

	/**
	 * 获取父节点以及与父节点平级的节点集合
	 *
	 * @return parentNodes [parentNodes]
	 */
	public List<WarehouseInfo> getParentOrEqualNodes() {
		return parentOrEqualNodes;
	}

	/**
	 * 设置父节点以及与父节点平级的节点集合
	 *
	 * @param parentNodes [parentNodes]
	 */
	public void setParentOrEqualNodes(List<WarehouseInfo> parentNodes) {
		this.parentOrEqualNodes = parentNodes;
	}

	/**
	 *
	 * 所属仓库
	 *
	 * @return
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 *
	 * 所属仓库
	 *
	 * @param branchCode
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 *
	 * 所属父节点
	 *
	 * @return
	 */
	public String getParentName() {
		return parentName;
	}

	/**
	 *
	 * 所属父节点
	 *
	 * @param parentName
	 */
	public void setParentName(String parentName) {
		this.parentName = parentName;
	}

}