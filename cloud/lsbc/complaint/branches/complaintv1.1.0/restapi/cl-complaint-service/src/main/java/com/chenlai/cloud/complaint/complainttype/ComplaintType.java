/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.complaint.complainttype;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 投诉类型实体类
 * 
 * @author hardy.cui
 */
public class ComplaintType extends AbstractStaticEntity {

	private static final long serialVersionUID = 307542703058316161L;

	private Integer typeId;

	private Integer tenantId;

	private String typeCode;

	private String typeName;

	private String remark;

	/**
	 * 获取投诉类型ID
	 *
	 * @return typeId 投诉类型ID
	 */
	public Integer getTypeId() {
		return typeId;
	}

	/**
	 * 设置投诉类型ID
	 *
	 * @param typeId 投诉类型ID
	 */
	public void setTypeId(Integer typeId) {
		this.typeId = typeId;
	}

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
	 * 获取类型编码
	 *
	 * @return typeCode 类型编码
	 */
	public String getTypeCode() {
		return typeCode;
	}

	/**
	 * 设置类型编码
	 *
	 * @param typeCode 类型编码
	 */
	public void setTypeCode(String typeCode) {
		this.typeCode = typeCode;
	}

	/**
	 * 获取类型名称
	 *
	 * @return typeName 类型名称
	 */
	public String getTypeName() {
		return typeName;
	}

	/**
	 * 设置类型名称
	 *
	 * @param typeName 类型名称
	 */
	public void setTypeName(String typeName) {
		this.typeName = typeName;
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
}
