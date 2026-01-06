/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ui.userpref.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 用户喜好实体类
 * 
 * @author sandy.li
 */
public class UserPref extends AbstractStaticEntity {

	private static final long serialVersionUID = -4777561198602612140L;
	/**
	 * 租户ID
	 */
	private Integer tenantId;
	/**
	 * 菜单ID
	 */
	private Integer menuId;
	/**
	 * 用户ID
	 */
	private Integer userId;
	/**
	 * 用户偏好类型#可选值：
	 * 0 - Dataset配置
	 * 1 - 界面Layout配置
	 */
	private Integer prefType;
	/**
	 * 用户偏好项编码
	 * 0为数据集的名称
	 * 1为ui上的元素id
	 */
	private String prefItemCode;
	/**
	 * 用户配置信息
	 * 配置信息为json格式
	 */
	private String settings;

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public Integer getMenuId() {
		return menuId;
	}

	public void setMenuId(Integer menuId) {
		this.menuId = menuId;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public Integer getPrefType() {
		return prefType;
	}

	public void setPrefType(Integer prefType) {
		this.prefType = prefType;
	}

	public String getSettings() {
		return settings;
	}

	public void setSettings(String settings) {
		this.settings = settings;
	}

	public String getPrefItemCode() {
		return prefItemCode;
	}

	public void setPrefItemCode(String prefItemCode) {
		this.prefItemCode = prefItemCode;
	}
	
}
