/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

/**
 * 数据更新meta对象字段
 * 
 * @auther piano.pi
 */
public class BizFieldMeta {
	/**
	 * 租户ID
	 */
	private Integer tenantId;
	
	/**
	 * 对应外键 
	 */
	private Integer boId;
	/**
	 * 字段ID(主键)
	 */
	private Integer fieldId;
	/**
	 * 字段名
	 */
	private String fieldName;
	/**
	 * 数据类型
	 */
	private String dataType;
	/**
	 * 字段标题
	 */
	private String label;
	/**
	 * 对应的数据字段
	 */
	private String dbColumn;
	private Integer length;
	private Byte scale;
	private String remark;
	

	public BizFieldMeta() {
		super();
	}

	public BizFieldMeta(Integer tenantId, Integer boId, Integer fieldId,
			String fieldName, String dataType, String dbColumn) {
		super();
		this.tenantId = tenantId;
		this.boId = boId;
		this.fieldId = fieldId;
		this.fieldName = fieldName;
		this.dataType = dataType;
		this.dbColumn = dbColumn;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public Integer getFieldId() {
		return fieldId;
	}

	public void setFieldId(Integer fieldId) {
		this.fieldId = fieldId;
	}

	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public String getDataType() {
		return dataType;
	}

	public void setDataType(String dataType) {
		this.dataType = dataType;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getDbColumn() {
		return dbColumn;
	}

	public void setDbColumn(String dbColumn) {
		this.dbColumn = dbColumn;
	}

	public Integer getLength() {
		return length;
	}

	public void setLength(Integer length) {
		this.length = length;
	}

	public Byte getScale() {
		return scale;
	}

	public void setScale(Byte scale) {
		this.scale = scale;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Integer getBoId() {
		return boId;
	}

	public void setBoId(Integer boId) {
		this.boId = boId;
	}

}
