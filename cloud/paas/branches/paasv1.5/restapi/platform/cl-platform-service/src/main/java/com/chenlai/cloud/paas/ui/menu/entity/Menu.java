/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ui.menu.entity;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 菜单实体对象，用于存储前台展示的菜单数据
 * 
 * @author Lance.Lin
 */
public class Menu extends AbstractStaticEntity implements Comparable<Menu> {

	private static final long serialVersionUID = -3974006230138138503L;

	private Integer menuId;

	private String menuCode;

	private String menuName;

	private Integer parentMenuId;

	private String icon;

	private String url;

	private String remark;

	private List<Menu> children;

	private String boCode;

	private String actionCode;

	private Integer displayOrder;

	private String productCode;

	private Integer autoOpen;

	@Override
	public int compareTo(Menu targetMenu) {
		if (this.displayOrder == null || targetMenu.getDisplayOrder() == null) {
			return 0;
		}

		if (this.displayOrder.intValue() == targetMenu.getDisplayOrder().intValue()) {
			return this.menuId.compareTo(targetMenu.getMenuId());
		}

		return this.displayOrder.compareTo(targetMenu.getDisplayOrder());
	}

	/**
	 * 获取菜单ID，主键自增长
	 *
	 * @return menuId 菜单ID，主键自增长
	 */
	public Integer getMenuId() {
		return menuId;
	}

	/**
	 * 设置菜单ID，主键自增长
	 * 
	 * @param menuId 菜单ID，主键自增长
	 */
	public void setMenuId(Integer menuId) {
		this.menuId = menuId;
	}

	/**
	 * 获取菜单编码
	 *
	 * @return menuCode 菜单编码
	 */
	public String getMenuCode() {
		return menuCode;
	}

	/**
	 * 设置菜单编码
	 * 
	 * @param menuCode 菜单编码
	 */
	public void setMenuCode(String menuCode) {
		this.menuCode = menuCode;
	}

	/**
	 * 获取菜单名称
	 *
	 * @return menuName 菜单名称
	 */
	public String getMenuName() {
		return menuName;
	}

	/**
	 * 设置菜单名称
	 * 
	 * @param menuName 菜单名称
	 */
	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	/**
	 * 获取父菜单ID
	 *
	 * @return parentMenuId 父菜单ID
	 */
	public Integer getParentMenuId() {
		return parentMenuId;
	}

	/**
	 * 设置父菜单ID
	 * 
	 * @param parentMenuId 父菜单ID
	 */
	public void setParentMenuId(Integer parentMenuId) {
		this.parentMenuId = parentMenuId;
	}

	/**
	 * 获取菜单图标
	 *
	 * @return icon 菜单图标
	 */
	public String getIcon() {
		return icon;
	}

	/**
	 * 设置菜单图标
	 * 
	 * @param icon 菜单图标
	 */
	public void setIcon(String icon) {
		this.icon = icon;
	}

	/**
	 * 获取访问地址
	 *
	 * @return url 访问地址
	 */
	public String getUrl() {
		return url;
	}

	/**
	 * 设置访问地址
	 * 
	 * @param url 访问地址
	 */
	public void setUrl(String url) {
		this.url = url;
	}

	/**
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置备注
	 * 
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 获取子菜单列表
	 *
	 * @return children 子菜单列表
	 */
	public List<Menu> getChildren() {
		return children;
	}

	/**
	 * 设置子菜单列表
	 * 
	 * @param children 子菜单列表
	 */
	public void setChildren(List<Menu> children) {
		this.children = children;
	}

	/**
	 * 获取 业务对象编号
	 *
	 * @return boCode 业务对象编号
	 */
	public String getBoCode() {
		return boCode;
	}

	/**
	 * 设置 业务对象编号
	 *
	 * @param boCode 业务对象编号
	 */
	public void setBoCode(String boCode) {
		this.boCode = boCode;
	}

	/**
	 * 获取/ 业务动作编号
	 *
	 * @return actionCode / 业务动作编号
	 */
	public String getActionCode() {
		return actionCode;
	}

	/**
	 * 设置/ 业务动作编号
	 *
	 * @param actionCode / 业务动作编号
	 */
	public void setActionCode(String actionCode) {
		this.actionCode = actionCode;
	}

	/**
	 * 获取菜单或者模块的展现顺序
	 *
	 * @return displayOrder 菜单或者模块的展现顺序
	 */
	public Integer getDisplayOrder() {
		return displayOrder;
	}

	/**
	 * 设置菜单或者模块的展现顺序
	 * 
	 * @param displayOrder 菜单或者模块的展现顺序
	 */
	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}

	/**
	 * 获取产品编码
	 *
	 * @return productCode 产品编码
	 */
	public String getProductCode() {
		return productCode;
	}

	/**
	 * 设置产品编码
	 * 
	 * @param productCode 产品编码
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	@Override
	public String toString() {
		return "Menu [menuId=" + menuId + ", menuName=" + menuName + ", displayOrder=" + displayOrder + "]";
	}

	/**
	 * 
	 * 是否默认打开，1：打开 0：不打开
	 * 
	 * @author gavinzhou
	 */
	public Integer getAutoOpen() {
		return autoOpen;
	}

	/**
	 * 
	 * 是否默认打开，1：打开 0：不打开
	 * 
	 * @author gavinzhou
	 * @param autoOpen
	 */
	public void setAutoOpen(Integer autoOpen) {
		this.autoOpen = autoOpen;
	}

}
