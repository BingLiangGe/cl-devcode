package com.chenlai.cloud.paas;

import java.io.Serializable;

public class Area implements Serializable {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = -6317433986068497082L;

	/**
	 * 地区ID
	 */
	private Integer areaId;

	public Area(Integer areaId, String areaCode, String areaName, String parentCode) {
		super();
		this.areaId = areaId;
		this.areaCode = areaCode;
		this.areaName = areaName;
		this.parentCode = parentCode;
	}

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
