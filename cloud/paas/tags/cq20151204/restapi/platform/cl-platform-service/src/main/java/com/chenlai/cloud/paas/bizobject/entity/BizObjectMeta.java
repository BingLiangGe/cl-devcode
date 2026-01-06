/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 数据更新Meta对象
 * 
 * @auther piano.pi
 */
public class BizObjectMeta extends AbstractStaticEntity {

	private static final long serialVersionUID = 1088878412718246961L;

	private Integer tenantId;

	private String boCode;

	private String boName;

	private Integer moduleId;

	private String keyField;

	private String codeField;

	private String nameField;

	private String parentField;

	private String templates;

	private String dbschema;

	private String dbtable;

	private String dbIndentifyColumn;

	private String contextRule;

	private String queryContextRule;

	private String autoincField;

	private String dbpk;

	private String recordClass;

	private String fixedIndexFields;

	private String indexFields;

	private String filter;

	private Integer readOnly;

	private String remark;

	private String versionField;

	private String dataSource;

	private String productCode;

	private Integer includePAAS = 1;

	public BizObjectMeta() {
		super();
	}

	public BizObjectMeta(Integer tenantId, String boCode) {
		super();
		this.tenantId = tenantId;
		this.boCode = boCode;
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
	 * 获取业务对象编码
	 *
	 * @return boCode 业务对象编码
	 */
	public String getBoCode() {
		return boCode;
	}

	/**
	 * 设置业务对象编码
	 * 
	 * @param boCode 业务对象编码
	 */
	public void setBoCode(String boCode) {
		this.boCode = boCode;
	}

	/**
	 * 获取业务对象名称
	 *
	 * @return boName 业务对象名称
	 */
	public String getBoName() {
		return boName;
	}

	/**
	 * 设置业务对象名称
	 * 
	 * @param boName 业务对象名称
	 */
	public void setBoName(String boName) {
		this.boName = boName;
	}

	/**
	 * 获取业务模块ID
	 *
	 * @return moduleId 业务模块ID
	 */
	public Integer getModuleId() {
		return moduleId;
	}

	/**
	 * 设置业务模块ID
	 * 
	 * @param moduleId 业务模块ID
	 */
	public void setModuleId(Integer moduleId) {
		this.moduleId = moduleId;
	}

	/**
	 * 获取主键字段名
	 *
	 * @return keyField 主键字段名
	 */
	public String getKeyField() {
		return keyField;
	}

	/**
	 * 设置主键字段名
	 * 
	 * @param keyField 主键字段名
	 */
	public void setKeyField(String keyField) {
		this.keyField = keyField;
	}

	/**
	 * 获取业务对象的编码字段名，一般基础资料需要配置
	 *
	 * @return codeField 业务对象的编码字段名，一般基础资料需要配置
	 */
	public String getCodeField() {
		return codeField;
	}

	/**
	 * 设置业务对象的编码字段名，一般基础资料需要配置
	 * 
	 * @param codeField 业务对象的编码字段名，一般基础资料需要配置
	 */
	public void setCodeField(String codeField) {
		this.codeField = codeField;
	}

	/**
	 * 获取业务对象的显示名称字段名，一般基础资料需要配置
	 *
	 * @return nameField 业务对象的显示名称字段名，一般基础资料需要配置
	 */
	public String getNameField() {
		return nameField;
	}

	/**
	 * 设置业务对象的显示名称字段名，一般基础资料需要配置
	 * 
	 * @param nameField 业务对象的显示名称字段名，一般基础资料需要配置
	 */
	public void setNameField(String nameField) {
		this.nameField = nameField;
	}

	/**
	 * 获取父级字段名，用于树形结构的数据
	 *
	 * @return parentField 父级字段名，用于树形结构的数据
	 */
	public String getParentField() {
		return parentField;
	}

	/**
	 * 设置父级字段名，用于树形结构的数据
	 * 
	 * @param parentField 父级字段名，用于树形结构的数据
	 */
	public void setParentField(String parentField) {
		this.parentField = parentField;
	}

	/**
	 * 获取模板表，字段可手工增加，也可先建立模板，从模板里导入
	 *
	 * @return templates 模板表，字段可手工增加，也可先建立模板，从模板里导入
	 */
	public String getTemplates() {
		return templates;
	}

	/**
	 * 设置模板表，字段可手工增加，也可先建立模板，从模板里导入
	 * 
	 * @param templates 模板表，字段可手工增加，也可先建立模板，从模板里导入
	 */
	public void setTemplates(String templates) {
		this.templates = templates;
	}

	/**
	 * 获取数据表所对应的schema
	 *
	 * @return dbschema 数据表所对应的schema
	 */
	public String getDbschema() {
		return dbschema;
	}

	/**
	 * 设置数据表所对应的schema
	 * 
	 * @param dbschema 数据表所对应的schema
	 */
	public void setDbschema(String dbschema) {
		this.dbschema = dbschema;
	}

	/**
	 * 获取对应数据库表
	 *
	 * @return dbtable 对应数据库表
	 */
	public String getDbtable() {
		return dbtable;
	}

	/**
	 * 设置对应数据库表
	 * 
	 * @param dbtable 对应数据库表
	 */
	public void setDbtable(String dbtable) {
		this.dbtable = dbtable;
	}

	/**
	 * 获取枚举表的表示字段
	 *
	 * @return dbIndentifyColumn 枚举表的表示字段
	 */
	public String getDbIndentifyColumn() {
		return dbIndentifyColumn;
	}

	/**
	 * 设置枚举表的表示字段
	 * 
	 * @param dbIndentifyColumn 枚举表的表示字段
	 */
	public void setDbIndentifyColumn(String dbIndentifyColumn) {
		this.dbIndentifyColumn = dbIndentifyColumn;
	}

	/**
	 * 获取字段上下文规则，格式参考相应文档
	 *
	 * @return contextRule 字段上下文规则，格式参考相应文档
	 */
	public String getContextRule() {
		return contextRule;
	}

	/**
	 * 设置字段上下文规则，格式参考相应文档
	 * 
	 * @param contextRule 字段上下文规则，格式参考相应文档
	 */
	public void setContextRule(String contextRule) {
		this.contextRule = contextRule;
	}

	/**
	 * 获取查询条件字段上下文规则，格式与contextrule字段相同
	 *
	 * @return queryContextRule 查询条件字段上下文规则，格式与contextrule字段相同
	 */
	public String getQueryContextRule() {
		return queryContextRule;
	}

	/**
	 * 设置查询条件字段上下文规则，格式与contextrule字段相同
	 * 
	 * @param queryContextRule 查询条件字段上下文规则，格式与contextrule字段相同
	 */
	public void setQueryContextRule(String queryContextRule) {
		this.queryContextRule = queryContextRule;
	}

	/**
	 * 获取自增长字段名
	 *
	 * @return autoincField 自增长字段名
	 */
	public String getAutoincField() {
		return autoincField;
	}

	/**
	 * 设置自增长字段名
	 * 
	 * @param autoincField 自增长字段名
	 */
	public void setAutoincField(String autoincField) {
		this.autoincField = autoincField;
	}

	/**
	 * 获取说明
	 *
	 * @return remark 说明
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置说明
	 * 
	 * @param remark 说明
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 获取数据库PK字段，多个字段用逗号分隔
	 *
	 * @return dbpk 数据库PK字段，多个字段用逗号分隔
	 */
	public String getDbpk() {
		return dbpk;
	}

	/**
	 * 设置数据库PK字段，多个字段用逗号分隔
	 * 
	 * @param dbpk 数据库PK字段，多个字段用逗号分隔
	 */
	public void setDbpk(String dbpk) {
		this.dbpk = dbpk;
	}

	/**
	 * 获取实体类名,实体类名为java的全限定名
	 *
	 * @return recordClass 实体类名,实体类名为java的全限定名
	 */
	public String getRecordClass() {
		return recordClass;
	}

	/**
	 * 设置实体类名,实体类名为java的全限定名
	 * 
	 * @param recordClass 实体类名,实体类名为java的全限定名
	 */
	public void setRecordClass(String recordClass) {
		this.recordClass = recordClass;
	}

	/**
	 * 获取固定排序字段,多个排序字段之间用逗号分隔
	 *
	 * @return fixedIndexFields 固定排序字段,多个排序字段之间用逗号分隔
	 */
	public String getFixedIndexFields() {
		return fixedIndexFields;
	}

	/**
	 * 设置固定排序字段,多个排序字段之间用逗号分隔
	 * 
	 * @param fixedIndexFields 固定排序字段,多个排序字段之间用逗号分隔
	 */
	public void setFixedIndexFields(String fixedIndexFields) {
		this.fixedIndexFields = fixedIndexFields;
	}

	/**
	 * 获取排序字段,多个字段名用逗号分隔
	 *
	 * @return indexFields 排序字段,多个字段名用逗号分隔
	 */
	public String getIndexFields() {
		return indexFields;
	}

	/**
	 * 设置排序字段,多个字段名用逗号分隔
	 * 
	 * @param indexFields 排序字段,多个字段名用逗号分隔
	 */
	public void setIndexFields(String indexFields) {
		this.indexFields = indexFields;
	}

	/**
	 * 获取筛选条件,筛选条件为一个javascript表达式
	 *
	 * @return filter 筛选条件,筛选条件为一个javascript表达式
	 */
	public String getFilter() {
		return filter;
	}

	/**
	 * 设置筛选条件,筛选条件为一个javascript表达式
	 * 
	 * @param filter 筛选条件,筛选条件为一个javascript表达式
	 */
	public void setFilter(String filter) {
		this.filter = filter;
	}

	/**
	 * 获取是否只读,1-只读，0-可编辑
	 *
	 * @return readOnly 是否只读,1-只读，0-可编辑
	 */
	public Integer getReadOnly() {
		return readOnly;
	}

	/**
	 * 设置是否只读,1-只读，0-可编辑
	 * 
	 * @param readOnly 是否只读,1-只读，0-可编辑
	 */
	public void setReadOnly(Integer readOnly) {
		this.readOnly = readOnly;
	}

	/**
	 * 获取版本字段
	 *
	 * @return versionField 版本字段
	 */
	public String getVersionField() {
		return versionField;
	}

	/**
	 * 设置版本字段
	 * 
	 * @param versionField 版本字段
	 */
	public void setVersionField(String versionField) {
		this.versionField = versionField;
	}

	/**
	 * 获取数据来源
	 *
	 * @return dataSource 数据来源
	 */
	public String getDataSource() {
		return dataSource;
	}

	/**
	 * 设置数据来源
	 * 
	 * @param dataSource 数据来源
	 */
	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
	}

	/**
	 * 获取产品代码
	 *
	 * @return productCode 产品代码
	 */
	public String getProductCode() {
		return productCode;
	}

	/**
	 * 设置产品代码
	 * 
	 * @param productCode 产品代码
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	/**
	 * 获取查询时是否包括PAAS产品的数据，0：不包括 1：包括，默认为1包括PAAS数据
	 *
	 * @return includePAAS 查询时是否包括PAAS产品的数据，0：不包括 1：包括，默认为1包括PAAS数据
	 */
	public Integer getIncludePAAS() {
		return includePAAS;
	}

	/**
	 * 设置查询时是否包括PAAS产品的数据，0：不包括 1：包括，默认为1包括PAAS数据
	 * 
	 * @param includePAAS 查询时是否包括PAAS产品的数据，0：不包括 1：包括，默认为1包括PAAS数据
	 */
	public void setIncludePAAS(Integer includePAAS) {
		this.includePAAS = includePAAS;
	}

	@Override
	public String toString() {
		return "BizObjectMeta [tenantId=" + tenantId + ", boCode=" + boCode + ", boName=" + boName + ", moduleId=" + moduleId + ", keyField="
				+ keyField + ", dbtable=" + dbtable + "]";
	}
}
