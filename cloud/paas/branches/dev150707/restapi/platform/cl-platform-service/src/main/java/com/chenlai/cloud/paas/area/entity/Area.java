/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.area.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 
 * 省市信息的vo
 * 
 * @author gavinzhou
 * @version 1.0.0
 * @date：2015年9月1日-下午4:42:38
 */
public class Area extends AbstractStaticEntity {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */

	private static final long serialVersionUID = 1L;

	/**
	 * 省份
	 */
	public static int UNIT_PROVINCE = 1;

	/**
	 * 城市
	 */
	public static int UNIT_CITY = 2;

	/**
	 * 县区
	 */
	public static int UNIT_DISTRICT = 3;

	private String areaCode;

	private String areaName;

	private String parentCode;

	private String tag;

	private Integer unit;

	/**
	 * 地址编码
	 * 
	 */
	public String getAreaCode() {
		return areaCode;
	}

	/**
	 * 
	 * 地址编码
	 */
	public void setAreaCode(String areaCode) {
		this.areaCode = areaCode;
	}

	/**
	 * 
	 * 名称
	 */
	public String getAreaName() {
		return areaName;
	}

	/**
	 * 
	 * 名称
	 */
	public void setAreaName(String areaName) {
		this.areaName = areaName;
	}

	/**
	 * 
	 * 对应上级地址编码
	 */
	public String getParentCode() {
		return parentCode;
	}

	/**
	 * 
	 * 对应上级地址编码
	 */
	public void setParentCode(String parentCode) {
		this.parentCode = parentCode;
	}

	/**
	 * 
	 * 标识，取英文首字母。比如省份：p，城市：c
	 */
	public String getTag() {
		return tag;
	}

	/**
	 * 
	 * 标识，取英文首字母。比如省份：p，城市：c
	 */
	public void setTag(String tag) {
		this.tag = tag;
	}

	/**
	 * 
	 * 获取单位
	 *
	 * @return
	 */
	public Integer getUnit() {
		return unit;
	}

	/**
	 * 
	 * 设置单位
	 *
	 * @param unit
	 */
	public void setUnit(Integer unit) {
		this.unit = unit;
	}

}
