/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ui.menu.service;

import java.util.List;

import com.chenlai.cloud.paas.ui.menu.entity.Menu;

/**
 * 表ui_menu的Service接口
 *
 * @author Lance.Lin
 */
public interface IMenuService {
	/**
	 * 查询菜单列表
	 *
	 * @param productCodes 产品编码列表
	 * @return
	 */
	public List<Menu> findMenu(List<String> productCodes);

	/**
	 *
	 * 将表单数据更新回数据库中
	 *
	 * @param menuList 列表数据，包括新增、修改及删除的数据
	 */
	public boolean save(List<Menu> menuList);

	/**
	 * 添加菜单
	 *
	 * @param menu
	 * @return
	 */
	public void insert(Menu menu);

	/**
	 * 根据菜单ID删除
	 *
	 * @param menuId 菜单ID
	 * @return
	 */
	public void delete(Integer menuId);

	/**
	 * 更新菜单
	 *
	 * @param menu
	 * @return
	 */
	public void update(Menu menu);

	/**
	 * 根椐菜单名称查询记录条数判断菜单名称是否唯一
	 *
	 * @param menuName 菜单名称
	 * @return
	 */
	public boolean exists(String menuName);

	/**
	 * 查询所有菜单数据
	 *
	 * @param productCode
	 * @return
	 */
	public List<Menu> findAll();

	/**
	 * 根据产品编码和顶级菜单编码查询三级菜单
	 *
	 * @param productCode
	 * @param menuCode
	 * @return
	 */
	public List<Menu> findByProductMenu(String productCode, String topMenuCode);

	/**
	 * 根据产品编码查询顶级菜单
	 *
	 * @param productCode
	 * @return
	 */
	public List<Menu> findTopByProduct(String productCode);

}
