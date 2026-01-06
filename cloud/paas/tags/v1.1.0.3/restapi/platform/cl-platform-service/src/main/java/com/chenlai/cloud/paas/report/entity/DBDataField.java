/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.report.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 数据库字段描述
 * 
 * @author Bill XU
 *
 */
public class DBDataField extends AbstractStaticEntity {

	private String fieldName;
	private String fieldType;
	private int fieldLength;
	
	public DBDataField(String fieldName, String fieldType, int fieldLength) {
		super();
		this.fieldName = fieldName;
		this.fieldType = fieldType;
		this.fieldLength = fieldLength;
	}
	public String getFieldName() {
		return fieldName;
	}
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}
	public String getFieldType() {
		return fieldType;
	}
	public void setFieldType(String fieldType) {
		this.fieldType = fieldType;
	}
	public int getFieldLength() {
		return fieldLength;
	}
	public void setFieldLength(int fieldLength) {
		this.fieldLength = fieldLength;
	}
	
	
}
