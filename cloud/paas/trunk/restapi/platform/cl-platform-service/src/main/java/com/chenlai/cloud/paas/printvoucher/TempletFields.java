/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.printvoucher;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 打印模板坐标
 *
 * @author vincent
 */
public class TempletFields extends AbstractStaticEntity {

	private static final long serialVersionUID = 6007421263425731354L;

	private Integer templateId;

	private String fieldCode;

	private String fieldName;

	private String boCode;

	private float coordinateX;

	private float coordinateY;

	private float width;

	private float height;

	private Integer visible;

	private String fontName;

	private Integer fontSize;

	private String fontColor;

	private String fontStyle;

	private Integer type;

	private int tenantId;

	private String productCode;

	/**
	 * 获取模板Id
	 *
	 * @return templateId 模板Id
	 */
	public Integer getTemplateId() {
		return templateId;
	}

	/**
	 * 设置模板Id
	 * 
	 * @param templateId 模板Id
	 */
	public void setTemplateId(Integer templateId) {
		this.templateId = templateId;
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
	 * 获取X坐标
	 *
	 * @return coordinateX X坐标
	 */
	public float getCoordinateX() {
		return coordinateX;
	}

	/**
	 * 设置X坐标
	 * 
	 * @param coordinateX X坐标
	 */
	public void setCoordinateX(float coordinateX) {
		this.coordinateX = coordinateX;
	}

	/**
	 * 获取Y坐标
	 *
	 * @return coordinateY Y坐标
	 */
	public float getCoordinateY() {
		return coordinateY;
	}

	/**
	 * 设置Y坐标
	 * 
	 * @param coordinateY Y坐标
	 */
	public void setCoordinateY(float coordinateY) {
		this.coordinateY = coordinateY;
	}

	/**
	 * 获取宽度
	 *
	 * @return width 宽度
	 */
	public float getWidth() {
		return width;
	}

	/**
	 * 设置宽度
	 * 
	 * @param width 宽度
	 */
	public void setWidth(float width) {
		this.width = width;
	}

	/**
	 * 获取高度
	 *
	 * @return height 高度
	 */
	public float getHeight() {
		return height;
	}

	/**
	 * 设置高度
	 * 
	 * @param height 高度
	 */
	public void setHeight(float height) {
		this.height = height;
	}

	/**
	 * 获取是否可见#可选值：1-可见； 0-不可见
	 *
	 * @return visible 是否可见#可选值：1-可见； 0-不可见
	 */
	public Integer getVisible() {
		return visible;
	}

	/**
	 * 设置是否可见#可选值：1-可见； 0-不可见
	 * 
	 * @param visible 是否可见#可选值：1-可见； 0-不可见
	 */
	public void setVisible(Integer visible) {
		this.visible = visible;
	}

	/**
	 * 获取字体名
	 *
	 * @return fontName 字体名
	 */
	public String getFontName() {
		return fontName;
	}

	/**
	 * 设置字体名
	 * 
	 * @param fontName 字体名
	 */
	public void setFontName(String fontName) {
		this.fontName = fontName;
	}

	/**
	 * 获取字体大小
	 *
	 * @return fontSize 字体大小
	 */
	public Integer getFontSize() {
		return fontSize;
	}

	/**
	 * 设置字体大小
	 * 
	 * @param fontSize 字体大小
	 */
	public void setFontSize(Integer fontSize) {
		this.fontSize = fontSize;
	}

	/**
	 * 获取字体颜色
	 *
	 * @return fontColor 字体颜色
	 */
	public String getFontColor() {
		return fontColor;
	}

	/**
	 * 设置字体颜色
	 * 
	 * @param fontColor 字体颜色
	 */
	public void setFontColor(String fontColor) {
		this.fontColor = fontColor;
	}

	/**
	 * 获取字体样式
	 *
	 * @return fontStyle 字体样式
	 */
	public String getFontStyle() {
		return fontStyle;
	}

	/**
	 * 设置字体样式
	 * 
	 * @param fontStyle 字体样式
	 */
	public void setFontStyle(String fontStyle) {
		this.fontStyle = fontStyle;
	}

	/**
	 * 获取打印类型#可选值：1-单行文本；2-多行文本；3-条形码
	 *
	 * @return type 打印类型#可选值：1-单行文本；2-多行文本；3-条形码
	 */
	public Integer getType() {
		return type;
	}

	/**
	 * 设置打印类型#可选值：1-单行文本；2-多行文本；3-条形码
	 * 
	 * @param type 打印类型#可选值：1-单行文本；2-多行文本；3-条形码
	 */
	public void setType(Integer type) {
		this.type = type;
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public int getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(int tenantId) {
		this.tenantId = tenantId;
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
}