/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * jslet列表属性实体
 * 
 * @auther Terry.Zhong
 */
public class ViewBizFieldMeta extends AbstractStaticEntity {

	private static final long serialVersionUID = -2606329893383057865L;

	private String name;

	private String label;

	private String type;

	private Integer length;

	private Integer scale;

	private Integer displayOrder;

	private Integer displayWidth;

	private String tip;

	private Boolean unique;

	private Boolean required;

	private Boolean readOnly;

	private Boolean disabled;

	private Boolean visible;

	private String diaplayFormat;

	private String editMask;

	private String defaultExpr;

	private String defaultValue;

	private Integer valueStyle;

	private Integer valueCountLimit;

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

	private String subDataset;

	private Boolean mergeSame;

	private String mergeSameBy;

	private Boolean aggraded;

	private String aggradedBy;

	public ViewBizFieldMeta() {
		super();
	}

	/**
	 * 获取字段编码
	 *
	 * @return name 字段编码
	 */
	public String getName() {
		return name;
	}

	/**
	 * 设置字段编码
	 * 
	 * @param name 字段编码
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * 获取字段名称
	 *
	 * @return label 字段名称
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * 设置字段名称
	 * 
	 * @param label 字段名称
	 */
	public void setLabel(String label) {
		this.label = label;
	}

	/**
	 * 获取数据类型: S-String, N-Number,B-Boolean,D-Date
	 *
	 * @return type 数据类型: S-String, N-Number,B-Boolean,D-Date
	 */
	public String getType() {
		return type;
	}

	/**
	 * 设置数据类型: S-String, N-Number,B-Boolean,D-Date
	 * 
	 * @param type 数据类型: S-String, N-Number,B-Boolean,D-Date
	 */
	public void setType(String type) {
		this.type = type;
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
	 * @return tip 提示信息
	 */
	public String getTip() {
		return tip;
	}

	/**
	 * 设置提示信息
	 * 
	 * @param tip 提示信息
	 */
	public void setTip(String tip) {
		this.tip = tip;
	}

	/**
	 * 获取唯一
	 *
	 * @return unique 唯一
	 */
	public Boolean getUnique() {
		return unique;
	}

	/**
	 * 设置唯一
	 * 
	 * @param unique 唯一
	 */
	public void setUnique(Boolean unique) {
		this.unique = unique;
	}

	/**
	 * 获取必填
	 *
	 * @return required 必填
	 */
	public Boolean getRequired() {
		return required;
	}

	/**
	 * 设置必填
	 * 
	 * @param required 必填
	 */
	public void setRequired(Boolean required) {
		this.required = required;
	}

	/**
	 * 获取只读
	 *
	 * @return readOnly 只读
	 */
	public Boolean getReadOnly() {
		return readOnly;
	}

	/**
	 * 设置只读
	 * 
	 * @param readOnly 只读
	 */
	public void setReadOnly(Boolean readOnly) {
		this.readOnly = readOnly;
	}

	/**
	 * 获取可编辑
	 *
	 * @return disabled 可编辑
	 */
	public Boolean getDisabled() {
		return disabled;
	}

	/**
	 * 设置可编辑
	 * 
	 * @param disabled 可编辑
	 */
	public void setDisabled(Boolean disabled) {
		this.disabled = disabled;
	}

	/**
	 * 获取可见性
	 *
	 * @return visible 可见性
	 */
	public Boolean getVisible() {
		return visible;
	}

	/**
	 * 设置可见性
	 * 
	 * @param visible 可见性
	 */
	public void setVisible(Boolean visible) {
		this.visible = visible;
	}

	/**
	 * 获取显示格式
	 *
	 * @return diaplayFormat 显示格式
	 */
	public String getDiaplayFormat() {
		return diaplayFormat;
	}

	/**
	 * 设置显示格式
	 * 
	 * @param diaplayFormat 显示格式
	 */
	public void setDiaplayFormat(String diaplayFormat) {
		this.diaplayFormat = diaplayFormat;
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
	 * 获取公式字段
	 *
	 * @return formula 公式字段
	 */
	public String getFormula() {
		return formula;
	}

	/**
	 * 设置公式字段
	 * 
	 * @param formula 公式字段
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
	 * 获取业务对象明细集
	 *
	 * @return subDataset 业务对象明细集
	 */
	public String getSubDataset() {
		return subDataset;
	}

	/**
	 * 设置业务对象明细集
	 * 
	 * @param subDataset 业务对象明细集
	 */
	public void setSubDataset(String subDataset) {
		this.subDataset = subDataset;
	}

	/**
	 * 获取来源业务对象,字段查找来源，此字段应填入bo_bizobjectmeta的bocode值
	 *
	 * @return lookupSource 来源业务对象,字段查找来源，此字段应填入bo_bizobjectmeta的bocode值
	 */
	public String getLookupSource() {
		return lookupSource;
	}

	/**
	 * 设置来源业务对象,字段查找来源，此字段应填入bo_bizobjectmeta的bocode值
	 * 
	 * @param lookupSource 来源业务对象,字段查找来源，此字段应填入bo_bizobjectmeta的bocode值
	 */
	public void setLookupSource(String lookupSource) {
		this.lookupSource = lookupSource;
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
	 * @return mergeSame 合并相同项,0-不合并，1-合并
	 */
	public Boolean getMergeSame() {
		return mergeSame;
	}

	/**
	 * 设置合并相同项,0-不合并，1-合并
	 * 
	 * @param mergeSame 合并相同项,0-不合并，1-合并
	 */
	public void setMergeSame(Boolean mergeSame) {
		this.mergeSame = mergeSame;
	}

	/**
	 * 获取合并相同项分组字段,只有mergeSame=1时有效，多个字段之间用逗号分隔
	 *
	 * @return mergeSameBy 合并相同项分组字段,只有mergeSame=1时有效，多个字段之间用逗号分隔
	 */
	public String getMergeSameBy() {
		return mergeSameBy;
	}

	/**
	 * 设置合并相同项分组字段,只有mergeSame=1时有效，多个字段之间用逗号分隔
	 * 
	 * @param mergeSameBy 合并相同项分组字段,只有mergeSame=1时有效，多个字段之间用逗号分隔
	 */
	public void setMergeSameBy(String mergeSameBy) {
		this.mergeSameBy = mergeSameBy;
	}

	/**
	 * 获取是否汇总,0-不汇总，1-汇总
	 *
	 * @return aggraded 是否汇总,0-不汇总，1-汇总
	 */
	public Boolean getAggraded() {
		return aggraded;
	}

	/**
	 * 设置是否汇总,0-不汇总，1-汇总
	 * 
	 * @param aggraded 是否汇总,0-不汇总，1-汇总
	 */
	public void setAggraded(Boolean aggraded) {
		this.aggraded = aggraded;
	}

	/**
	 * 获取汇总的分组字段,aggradedBy所指定的字段值相同时，只是汇总一次，多个字段之间用逗号分隔
	 *
	 * @return aggradedBy 汇总的分组字段,aggradedBy所指定的字段值相同时，只是汇总一次，多个字段之间用逗号分隔
	 */
	public String getAggradedBy() {
		return aggradedBy;
	}

	/**
	 * 设置汇总的分组字段,aggradedBy所指定的字段值相同时，只是汇总一次，多个字段之间用逗号分隔
	 * 
	 * @param aggradedBy 汇总的分组字段,aggradedBy所指定的字段值相同时，只是汇总一次，多个字段之间用逗号分隔
	 */
	public void setAggradedBy(String aggradedBy) {
		this.aggradedBy = aggradedBy;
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
}
