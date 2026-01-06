/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.warehouse.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

public class WarehouseType extends AbstractStaticEntity {

	private Integer warehouseTypeId;

	private Integer tenantId;

	private String warehouseTypeCode;

	private String warehouseTypeName;

	private Integer parentId;

	private Byte selfcontain;

	private String remark;

	private Integer length;

	private Integer validchars;

	/**
	 *
	 * 编码长度#该级别的编码长度
	 *
	 * @return
	 */
	public Integer getLength() {
		return length;
	}

	/**
	 *
	 * 编码长度#该级别的编码长度
	 *
	 * @param length
	 */
	public void setLength(Integer length) {
		this.length = length;
	}

	/**
	 *
	 * 有效字符#可选值：0-无限制，1-大写字母，2-数字，3-大写字母或者数字
	 *
	 * @return
	 */
	public Integer getValidchars() {
		return validchars;
	}

	/**
	 *
	 * 有效字符#可选值：0-无限制，1-大写字母，2-数字，3-大写字母或者数字
	 *
	 * @param validchars
	 */
	public void setValidchars(Integer validchars) {
		this.validchars = validchars;
	}

	/**
	 *
	 * 主键Id
	 *
	 * @return
	 */
	public Integer getWarehouseTypeId() {
		return warehouseTypeId;
	}

	/**
	 *
	 * 主键Id
	 *
	 * @return
	 */
	public void setWarehouseTypeId(Integer warehouseTypeId) {
		this.warehouseTypeId = warehouseTypeId;
	}

	/**
	 *
	 * 租户id
	 *
	 * @return
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 *
	 * 租户id
	 *
	 * @return
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 *
	 * 库位类型编码
	 *
	 * @return
	 */
	public String getWarehouseTypeCode() {
		return warehouseTypeCode;
	}

	/**
	 *
	 * 库位类型编码
	 *
	 * @return
	 */
	public void setWarehouseTypeCode(String warehouseTypeCode) {
		this.warehouseTypeCode = warehouseTypeCode;
	}

	/**
	 *
	 * 库位类型名称
	 *
	 * @return
	 */
	public String getWarehouseTypeName() {
		return warehouseTypeName;
	}

	/**
	 *
	 * 库位类型名称
	 *
	 * @return
	 */
	public void setWarehouseTypeName(String warehouseTypeName) {
		this.warehouseTypeName = warehouseTypeName;
	}

	/**
	 *
	 * 父级ID.
	 *
	 * @return
	 */
	public Integer getParentId() {
		return parentId;
	}

	/**
	 *
	 * 父级ID.
	 *
	 * @return
	 */
	public void setParentId(Integer parentId) {
		this.parentId = parentId;
	}

	/**
	 *
	 * 是否自包含#自包含是指某种库位类型是否可以包含本身，缺省非自包含.
	 *
	 * @return
	 */
	public Byte getSelfcontain() {
		return selfcontain;
	}

	/**
	 *
	 * 是否自包含#自包含是指某种库位类型是否可以包含本身，缺省非自包含.
	 *
	 * @return
	 */
	public void setSelfcontain(Byte selfcontain) {
		this.selfcontain = selfcontain;
	}

	/**
	 *
	 * 备注.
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
		this.remark = remark;
	}

}