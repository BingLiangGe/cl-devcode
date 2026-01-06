/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

/**
 * 数据更新Meta对象
 * 
 * @auther piano.pi
 */
public class BizObjectMeta {
	/**
	 * 租户ID
	 */
	private Integer tenantId;
	
	/**
	 * 业务对象ID(主键)
	 */
	private Integer boId;
	
	/**
	 * 业务对象编码
	 */
	private String boCode;
	
	/**
	 * 业务对象名称
	 */
	private String boName;
	
	/**
	 * 业务模块ID
	 */
	private Integer moduleId;
	
	/**
	 * 主键字段名
	 */
	private String keyField;
	
	/**
	 * 对应数据库表
	 */
	private String dbtable;
	
	/**
	 * 枚举表的表示字段
	 */
	private String dbIndentifyColumn;
	
	/**
	 * 说明
	 */
	private String remark;
	
	public BizObjectMeta() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BizObjectMeta(Integer tenantId, String boCode, String boName) {
		super();
		this.tenantId = tenantId;
		this.boCode = boCode;
		this.boName = boName;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public Integer getBoId() {
		return boId;
	}

	public void setBoId(Integer boId) {
		this.boId = boId;
	}

	public String getBoCode() {
		return boCode;
	}

	public void setBoCode(String boCode) {
		this.boCode = boCode;
	}

	public String getBoName() {
		return boName;
	}

	public void setBoName(String boName) {
		this.boName = boName;
	}

	public Integer getModuleId() {
		return moduleId;
	}

	public void setModuleId(Integer moduleId) {
		this.moduleId = moduleId;
	}

	public String getKeyField() {
		return keyField;
	}

	public void setKeyField(String keyField) {
		this.keyField = keyField;
	}

	public String getDbtable() {
		return dbtable;
	}

	public void setDbtable(String dbtable) {
		this.dbtable = dbtable;
	}

	public String getDbIndentifyColumn() {
		return dbIndentifyColumn;
	}

	public void setDbIndentifyColumn(String dbIndentifyColumn) {
		this.dbIndentifyColumn = dbIndentifyColumn;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

}
