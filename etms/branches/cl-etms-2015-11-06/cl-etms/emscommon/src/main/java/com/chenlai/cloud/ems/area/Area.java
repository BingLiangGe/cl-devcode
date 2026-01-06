package com.chenlai.cloud.ems.area;

import com.chenlai.cloud.ems.entity.AbstractStaticEntity;

public class Area extends AbstractStaticEntity {

	/**
	 * 地区ID
	 */
	private Integer areaId;

	/**
	 * 地区Code
	 */
	private String areaCode;

	/**
	 * 地区名称
	 */
	private String areaName;

	/**
	 * 父级Code
	 */
	private String parentCode;

	public Integer getAreaId() {
		return areaId;
	}

	public void setAreaId(Integer areaId) {
		this.areaId = areaId;
	}

	public String getAreaCode() {
		return areaCode;
	}

	public void setAreaCode(String areaCode) {
		this.areaCode = areaCode;
	}

	public String getAreaName() {
		return areaName;
	}

	public void setAreaName(String areaName) {
		this.areaName = areaName;
	}

	public String getParentCode() {
		return parentCode;
	}

	public void setParentCode(String parentCode) {
		this.parentCode = parentCode;
	}

}
