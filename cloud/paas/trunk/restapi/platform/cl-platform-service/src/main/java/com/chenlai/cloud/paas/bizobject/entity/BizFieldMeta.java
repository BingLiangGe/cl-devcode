/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 数据更新meta对象字段
 * 
 * @auther Terry.Zhong
 */
public class BizFieldMeta extends AbstractStaticEntity {
	private static final long serialVersionUID = -5642677715286827787L;

	private Integer tenantId;

	private String boCode;

	private String fieldCode;

	private String shortCode;

	private String fieldName;

	private Integer fieldType;

	private String dataType;

	private String dbColumn;

	private Integer length;

	private Integer scale;

	private Integer displayOrder;

	private Integer displayWidth;

	private String displayTip;

	private Integer uniqued;

	private Integer required;

	private Integer readonly;

	private Integer disabled;

	private Integer visible;

	private String displayFormat;

	private String editMask;

	private String defaultExpr;

	private String defaultValue;

	private Integer valueStyle;

	private Integer valueCountLimit;

	private String parentFieldCode;

	private String nullText;

	private String editControl;

	private String formula;

	private String urlExpr;

	private String urlTarget;

	private String lookupSource;

	private String realSource;

	private String lookupParam;

	private String dataRange;

	private String customValidator;

	private String regularExpr;

	private String regularMessage;

	private Integer i18nSupport;

	private Integer predefined;

	private String detailBocode;

	private Integer sysdefined;

	private Integer mergeSame;

	private String mergeSameBy;

	private Integer aggraded;

	private String aggradedBy;

	private String remark;

	private String displayName;

	private String queryOperator;

	private Integer tabindex;

	private String productCode;

	public BizFieldMeta() {
		super();
	}

	public BizFieldMeta(Integer tenantId, String boCode, String fieldCode) {
		super();
		this.tenantId = tenantId;
		this.boCode = boCode;
		this.fieldCode = fieldCode;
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
	 * 获取字段编码
	 *
	 * @return fieldCode 字段编码
	 */
	public String getFieldCode() {
		return fieldCode;
	}

	/**
	 * 设置字段编码
	 * 
	 * @param fieldCode 字段编码
	 */
	public void setFieldCode(String fieldCode) {
		this.fieldCode = fieldCode;
	}

	/**
	 * 获取shortCode#字段短名#该字段一般用于大数据量查询中，如果设置了字段短名，则前后端均采用短名，用于减少前后端数据传输量。如："waybillNo"可使用短名"a"。
	 *
	 * @return shortCode shortCode#字段短名#该字段一般用于大数据量查询中，如果设置了字段短名，则前后端均采用短名，用于减少前后端数据传输量。如："waybillNo"可使用短名"a"。
	 */
	public String getShortCode() {
		return shortCode;
	}

	/**
	 * 设置shortCode#字段短名#该字段一般用于大数据量查询中，如果设置了字段短名，则前后端均采用短名，用于减少前后端数据传输量。如："waybillNo"可使用短名"a"。
	 * 
	 * @param shortCode shortCode#字段短名#该字段一般用于大数据量查询中，如果设置了字段短名，则前后端均采用短名，用于减少前后端数据传输量。如："waybillNo"可使用短名"a"。
	 */
	public void setShortCode(String shortCode) {
		this.shortCode = shortCode;
	}

	/**
	 * 获取字段名称
	 *
	 * @return fieldName 字段名称
	 */
	public String getFieldName() {
		return fieldName;
	}

	/**
	 * 设置字段名称
	 * 
	 * @param fieldName 字段名称
	 */
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	/**
	 * 获取字段类别，0-业务字段,1-查询条件字段
	 *
	 * @return fieldType 字段类别，0-业务字段,1-查询条件字段
	 */
	public Integer getFieldType() {
		return fieldType;
	}

	/**
	 * 设置字段类别，0-业务字段,1-查询条件字段
	 * 
	 * @param fieldType 字段类别，0-业务字段,1-查询条件字段
	 */
	public void setFieldType(Integer fieldType) {
		this.fieldType = fieldType;
	}

	/**
	 * 获取数据类型: S-String, N-Number,B-Boolean,D-Date
	 *
	 * @return dataType 数据类型: S-String, N-Number,B-Boolean,D-Date
	 */
	public String getDataType() {
		return dataType;
	}

	/**
	 * 设置数据类型: S-String, N-Number,B-Boolean,D-Date
	 * 
	 * @param dataType 数据类型: S-String, N-Number,B-Boolean,D-Date
	 */
	public void setDataType(String dataType) {
		this.dataType = dataType;
	}

	/**
	 * 获取对应的数据字段
	 *
	 * @return dbColumn 对应的数据字段
	 */
	public String getDbColumn() {
		return dbColumn;
	}

	/**
	 * 设置对应的数据字段
	 * 
	 * @param dbColumn 对应的数据字段
	 */
	public void setDbColumn(String dbColumn) {
		this.dbColumn = dbColumn;
	}

	/**
	 * 获取数据存储长度
	 *
	 * @return length 数据存储长度
	 */
	public Integer getLength() {
		return length;
	}

	/**
	 * 设置数据存储长度
	 * 
	 * @param length 数据存储长度
	 */
	public void setLength(Integer length) {
		this.length = length;
	}

	/**
	 * 获取小数位数
	 *
	 * @return scale 小数位数
	 */
	public Integer getScale() {
		return scale;
	}

	/**
	 * 设置小数位数
	 * 
	 * @param scale 小数位数
	 */
	public void setScale(Integer scale) {
		this.scale = scale;
	}

	/**
	 * 获取显示顺序
	 *
	 * @return displayOrder 显示顺序
	 */
	public Integer getDisplayOrder() {
		return displayOrder;
	}

	/**
	 * 设置显示顺序
	 * 
	 * @param displayOrder 显示顺序
	 */
	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}

	/**
	 * 获取显示宽度
	 *
	 * @return displayWidth 显示宽度
	 */
	public Integer getDisplayWidth() {
		return displayWidth;
	}

	/**
	 * 设置显示宽度
	 * 
	 * @param displayWidth 显示宽度
	 */
	public void setDisplayWidth(Integer displayWidth) {
		this.displayWidth = displayWidth;
	}

	/**
	 * 获取提示信息
	 *
	 * @return displayTip 提示信息
	 */
	public String getDisplayTip() {
		return displayTip;
	}

	/**
	 * 设置提示信息
	 * 
	 * @param displayTip 提示信息
	 */
	public void setDisplayTip(String displayTip) {
		this.displayTip = displayTip;
	}

	/**
	 * 获取是否唯一
	 *
	 * @return uniqued 是否唯一
	 */
	public Integer getUniqued() {
		return uniqued;
	}

	/**
	 * 设置是否唯一
	 * 
	 * @param uniqued 是否唯一
	 */
	public void setUniqued(Integer uniqued) {
		this.uniqued = uniqued;
	}

	/**
	 * 获取必填
	 *
	 * @return required 必填
	 */
	public Integer getRequired() {
		return required;
	}

	/**
	 * 设置必填
	 * 
	 * @param required 必填
	 */
	public void setRequired(Integer required) {
		this.required = required;
	}

	/**
	 * 获取只读
	 *
	 * @return readonly 只读
	 */
	public Integer getReadonly() {
		return readonly;
	}

	/**
	 * 设置只读
	 * 
	 * @param readonly 只读
	 */
	public void setReadonly(Integer readonly) {
		this.readonly = readonly;
	}

	/**
	 * 获取可编辑
	 *
	 * @return disabled 可编辑
	 */
	public Integer getDisabled() {
		return disabled;
	}

	/**
	 * 设置可编辑
	 * 
	 * @param disabled 可编辑
	 */
	public void setDisabled(Integer disabled) {
		this.disabled = disabled;
	}

	/**
	 * 获取可见性
	 *
	 * @return visible 可见性
	 */
	public Integer getVisible() {
		return visible;
	}

	/**
	 * 设置可见性
	 * 
	 * @param visible 可见性
	 */
	public void setVisible(Integer visible) {
		this.visible = visible;
	}

	/**
	 * 获取显示格式
	 *
	 * @return displayFormat 显示格式
	 */
	public String getDisplayFormat() {
		return displayFormat;
	}

	/**
	 * 设置显示格式
	 * 
	 * @param displayFormat 显示格式
	 */
	public void setDisplayFormat(String displayFormat) {
		this.displayFormat = displayFormat;
	}

	/**
	 * 获取录入掩码
	 *
	 * @return editMask 录入掩码
	 */
	public String getEditMask() {
		return editMask;
	}

	/**
	 * 设置录入掩码
	 * 
	 * @param editMask 录入掩码
	 */
	public void setEditMask(String editMask) {
		this.editMask = editMask;
	}

	/**
	 * 获取缺省值表达式
	 *
	 * @return defaultExpr 缺省值表达式
	 */
	public String getDefaultExpr() {
		return defaultExpr;
	}

	/**
	 * 设置缺省值表达式
	 * 
	 * @param defaultExpr 缺省值表达式
	 */
	public void setDefaultExpr(String defaultExpr) {
		this.defaultExpr = defaultExpr;
	}

	/**
	 * 获取缺省值
	 *
	 * @return defaultValue 缺省值
	 */
	public String getDefaultValue() {
		return defaultValue;
	}

	/**
	 * 设置缺省值
	 * 
	 * @param defaultValue 缺省值
	 */
	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}

	/**
	 * 获取字段值类型：0-正常，1-From...to类型值，2-多值
	 *
	 * @return valueStyle 字段值类型：0-正常，1-From...to类型值，2-多值
	 */
	public Integer getValueStyle() {
		return valueStyle;
	}

	/**
	 * 设置字段值类型：0-正常，1-From...to类型值，2-多值
	 * 
	 * @param valueStyle 字段值类型：0-正常，1-From...to类型值，2-多值
	 */
	public void setValueStyle(Integer valueStyle) {
		this.valueStyle = valueStyle;
	}

	/**
	 * 获取多值限制，当valuestyle为2-多值时有效
	 *
	 * @return valueCountLimit 多值限制，当valuestyle为2-多值时有效
	 */
	public Integer getValueCountLimit() {
		return valueCountLimit;
	}

	/**
	 * 设置多值限制，当valuestyle为2-多值时有效
	 * 
	 * @param valueCountLimit 多值限制，当valuestyle为2-多值时有效
	 */
	public void setValueCountLimit(Integer valueCountLimit) {
		this.valueCountLimit = valueCountLimit;
	}

	/**
	 * 获取父级字段ID
	 *
	 * @return parentFieldCode 父级字段ID
	 */
	public String getParentFieldCode() {
		return parentFieldCode;
	}

	/**
	 * 设置父级字段ID
	 * 
	 * @param parentFieldCode 父级字段ID
	 */
	public void setParentFieldCode(String parentFieldCode) {
		this.parentFieldCode = parentFieldCode;
	}

	/**
	 * 获取空值时的显示值
	 *
	 * @return nullText 空值时的显示值
	 */
	public String getNullText() {
		return nullText;
	}

	/**
	 * 设置空值时的显示值
	 * 
	 * @param nullText 空值时的显示值
	 */
	public void setNullText(String nullText) {
		this.nullText = nullText;
	}

	/**
	 * 获取缺省的编辑控件
	 *
	 * @return editControl 缺省的编辑控件
	 */
	public String getEditControl() {
		return editControl;
	}

	/**
	 * 设置缺省的编辑控件
	 * 
	 * @param editControl 缺省的编辑控件
	 */
	public void setEditControl(String editControl) {
		this.editControl = editControl;
	}

	/**
	 * 获取公式字段，如果此字段有值，则表示为公式字段，dbcolumn将无需配置，公式语法参考javascript
	 *
	 * @return formula 公式字段，如果此字段有值，则表示为公式字段，dbcolumn将无需配置，公式语法参考javascript
	 */
	public String getFormula() {
		return formula;
	}

	/**
	 * 设置公式字段，如果此字段有值，则表示为公式字段，dbcolumn将无需配置，公式语法参考javascript
	 * 
	 * @param formula 公式字段，如果此字段有值，则表示为公式字段，dbcolumn将无需配置，公式语法参考javascript
	 */
	public void setFormula(String formula) {
		this.formula = formula;
	}

	/**
	 * 获取点击字段值的跳转URL的表达式
	 *
	 * @return urlExpr 点击字段值的跳转URL的表达式
	 */
	public String getUrlExpr() {
		return urlExpr;
	}

	/**
	 * 设置点击字段值的跳转URL的表达式
	 * 
	 * @param urlExpr 点击字段值的跳转URL的表达式
	 */
	public void setUrlExpr(String urlExpr) {
		this.urlExpr = urlExpr;
	}

	/**
	 * 获取点击字段值的跳转URL的目标
	 *
	 * @return urlTarget 点击字段值的跳转URL的目标
	 */
	public String getUrlTarget() {
		return urlTarget;
	}

	/**
	 * 设置点击字段值的跳转URL的目标
	 * 
	 * @param urlTarget 点击字段值的跳转URL的目标
	 */
	public void setUrlTarget(String urlTarget) {
		this.urlTarget = urlTarget;
	}

	/**
	 * 获取字段查找来源，此字段应填入bo_bizobjectmeta的bocode值
	 *
	 * @return lookupSource 字段查找来源，此字段应填入bo_bizobjectmeta的bocode值
	 */
	public String getLookupSource() {
		return lookupSource;
	}

	/**
	 * 设置字段查找来源，此字段应填入bo_bizobjectmeta的bocode值
	 * 
	 * @param lookupSource 字段查找来源，此字段应填入bo_bizobjectmeta的bocode值
	 */
	public void setLookupSource(String lookupSource) {
		this.lookupSource = lookupSource;
	}

	/**
	 * 获取真实来源业务对象,如果设置了此属性，则会以lookupSource作为数据集名字，结构和数据来自realSource
	 *
	 * @return realSource 真实来源业务对象,如果设置了此属性，则会以lookupSource作为数据集名字，结构和数据来自realSource
	 */
	public String getRealSource() {
		return realSource;
	}

	/**
	 * 设置真实来源业务对象,如果设置了此属性，则会以lookupSource作为数据集名字，结构和数据来自realSource
	 * 
	 * @param realSource 真实来源业务对象,如果设置了此属性，则会以lookupSource作为数据集名字，结构和数据来自realSource
	 */
	public void setRealSource(String realSource) {
		this.realSource = realSource;
	}

	/**
	 * 获取数据范围，值为json字符串，如：{min: xxx, max:yyy}
	 *
	 * @return dataRange 数据范围，值为json字符串，如：{min: xxx, max:yyy}
	 */
	public String getDataRange() {
		return dataRange;
	}

	/**
	 * 设置数据范围，值为json字符串，如：{min: xxx, max:yyy}
	 * 
	 * @param dataRange 数据范围，值为json字符串，如：{min: xxx, max:yyy}
	 */
	public void setDataRange(String dataRange) {
		this.dataRange = dataRange;
	}

	/**
	 * 获取自定义的字段validator
	 *
	 * @return customValidator 自定义的字段validator
	 */
	public String getCustomValidator() {
		return customValidator;
	}

	/**
	 * 设置自定义的字段validator
	 * 
	 * @param customValidator 自定义的字段validator
	 */
	public void setCustomValidator(String customValidator) {
		this.customValidator = customValidator;
	}

	/**
	 * 获取正则表达式校验规则
	 *
	 * @return regularExpr 正则表达式校验规则
	 */
	public String getRegularExpr() {
		return regularExpr;
	}

	/**
	 * 设置正则表达式校验规则
	 * 
	 * @param regularExpr 正则表达式校验规则
	 */
	public void setRegularExpr(String regularExpr) {
		this.regularExpr = regularExpr;
	}

	/**
	 * 获取正则表达式校验不通过时的提示信息
	 *
	 * @return regularMessage 正则表达式校验不通过时的提示信息
	 */
	public String getRegularMessage() {
		return regularMessage;
	}

	/**
	 * 设置正则表达式校验不通过时的提示信息
	 * 
	 * @param regularMessage 正则表达式校验不通过时的提示信息
	 */
	public void setRegularMessage(String regularMessage) {
		this.regularMessage = regularMessage;
	}

	/**
	 * 获取是否支持国际化
	 *
	 * @return i18nSupport 是否支持国际化
	 */
	public Integer getI18nSupport() {
		return i18nSupport;
	}

	/**
	 * 设置是否支持国际化
	 * 
	 * @param i18nSupport 是否支持国际化
	 */
	public void setI18nSupport(Integer i18nSupport) {
		this.i18nSupport = i18nSupport;
	}

	/**
	 * 获取是否预设字段
	 *
	 * @return predefined 是否预设字段
	 */
	public Integer getPredefined() {
		return predefined;
	}

	/**
	 * 设置是否预设字段
	 * 
	 * @param predefined 是否预设字段
	 */
	public void setPredefined(Integer predefined) {
		this.predefined = predefined;
	}

	/**
	 * 获取业务对象明细集
	 *
	 * @return detailBocode 业务对象明细集
	 */
	public String getDetailBocode() {
		return detailBocode;
	}

	/**
	 * 设置业务对象明细集
	 * 
	 * @param detailBocode 业务对象明细集
	 */
	public void setDetailBocode(String detailBocode) {
		this.detailBocode = detailBocode;
	}

	/**
	 * 获取是否系统字段
	 *
	 * @return sysdefined 是否系统字段
	 */
	public Integer getSysdefined() {
		return sysdefined;
	}

	/**
	 * 设置是否系统字段
	 * 
	 * @param sysdefined 是否系统字段
	 */
	public void setSysdefined(Integer sysdefined) {
		this.sysdefined = sysdefined;
	}

	/**
	 * 获取查找字段附加参数,格式为json格式：{属性名: 属性值}
	 *
	 * @return lookupParam 查找字段附加参数,格式为json格式：{属性名: 属性值}
	 */
	public String getLookupParam() {
		return lookupParam;
	}

	/**
	 * 设置查找字段附加参数,格式为json格式：{属性名: 属性值}
	 * 
	 * @param lookupParam 查找字段附加参数,格式为json格式：{属性名: 属性值}
	 */
	public void setLookupParam(String lookupParam) {
		this.lookupParam = lookupParam;
	}

	/**
	 * 获取合并相同项,0-不合并，1-合并
	 *
	 * @return mergesame 合并相同项,0-不合并，1-合并
	 */
	public Integer getMergeSame() {
		return mergeSame;
	}

	/**
	 * 设置合并相同项,0-不合并，1-合并
	 * 
	 * @param mergesame 合并相同项,0-不合并，1-合并
	 */
	public void setMergeSame(Integer mergeSame) {
		this.mergeSame = mergeSame;
	}

	/**
	 * 获取合并相同项分组字段,只有mergeSame=1时有效，多个字段之间用逗号分隔
	 *
	 * @return mergesameby 合并相同项分组字段,只有mergeSame=1时有效，多个字段之间用逗号分隔
	 */
	public String getMergeSameBy() {
		return mergeSameBy;
	}

	/**
	 * 设置合并相同项分组字段,只有mergeSame=1时有效，多个字段之间用逗号分隔
	 * 
	 * @param mergesameby 合并相同项分组字段,只有mergeSame=1时有效，多个字段之间用逗号分隔
	 */
	public void setMergeSameBy(String mergeSameBy) {
		this.mergeSameBy = mergeSameBy;
	}

	/**
	 * 获取是否汇总,0-不汇总，1-汇总
	 *
	 * @return aggraded 是否汇总,0-不汇总，1-汇总
	 */
	public Integer getAggraded() {
		return aggraded;
	}

	/**
	 * 设置是否汇总,0-不汇总，1-汇总
	 * 
	 * @param aggraded 是否汇总,0-不汇总，1-汇总
	 */
	public void setAggraded(Integer aggraded) {
		this.aggraded = aggraded;
	}

	/**
	 * 获取汇总的分组字段,aggradedBy所指定的字段值相同时，只是汇总一次，多个字段之间用逗号分隔
	 *
	 * @return aggradedby 汇总的分组字段,aggradedBy所指定的字段值相同时，只是汇总一次，多个字段之间用逗号分隔
	 */
	public String getAggradedBy() {
		return aggradedBy;
	}

	/**
	 * 设置汇总的分组字段,aggradedBy所指定的字段值相同时，只是汇总一次，多个字段之间用逗号分隔
	 * 
	 * @param aggradedby 汇总的分组字段,aggradedBy所指定的字段值相同时，只是汇总一次，多个字段之间用逗号分隔
	 */
	public void setAggradedBy(String aggradedBy) {
		this.aggradedBy = aggradedBy;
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
	 * 获取显示名称即别名
	 *
	 * @return displayName 显示名称即别名
	 */
	public String getDisplayName() {
		return displayName;
	}

	/**
	 * 设置显示名称即别名
	 * 
	 * @param displayName 显示名称即别名
	 */
	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	/**
	 * 获取查询操作符#用于查询条件时，可选值：=, like,likefirst(匹配开头), likelast(匹配结尾), >, >=, <, <=
	 *
	 * @return queryOperator 查询操作符#用于查询条件时，可选值：=, like,likefirst(匹配开头), likelast(匹配结尾), >, >=, <, <=
	 */
	public String getQueryOperator() {
		return queryOperator;
	}

	/**
	 * 设置查询操作符#用于查询条件时，可选值：=, like,likefirst(匹配开头), likelast(匹配结尾), >, >=, <, <=
	 * 
	 * @param queryOperator 查询操作符#用于查询条件时，可选值：=, like,likefirst(匹配开头), likelast(匹配结尾), >, >=, <, <=
	 */
	public void setQueryOperator(String queryOperator) {
		this.queryOperator = queryOperator;
	}

	/**
	 * 获取快捷键的序号
	 *
	 * @return tabindex 快捷键的序号
	 */
	public Integer getTabindex() {
		return tabindex;
	}

	/**
	 * 设置快捷键的序号
	 * 
	 * @param tabindex 快捷键的序号
	 */
	public void setTabindex(Integer tabindex) {
		this.tabindex = tabindex;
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

	@Override
	public String toString() {
		return "BizFieldMeta [tenantId=" + tenantId + ", boCode=" + boCode + ", fieldCode=" + fieldCode + ", fieldName=" + fieldName + ", dataType="
				+ dataType + ", dbColumn=" + dbColumn + "]";
	}
}
