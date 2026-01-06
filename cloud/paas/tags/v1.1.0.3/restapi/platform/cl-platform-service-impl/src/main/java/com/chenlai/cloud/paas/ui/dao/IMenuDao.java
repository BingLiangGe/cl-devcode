/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ui.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.ui.entity.Menu;

/**
 * 表ui_menu的DAO接口
 *
 * @author Lance.Lin
 */
public interface IMenuDao extends IPaasMarker {
	/**
	 * 查询菜单列表
	 *
	 * @return
	 */
	public List<Menu> findMenu(@Param("productCode") String productCode);

	/**
	 * 添加菜单
	 *
	 * @param menu
	 * @return
	 */
	public void insertMenu(Menu menu);

	/**
	 * 根据菜单ID删除
	 *
	 * @param menuId 菜单ID
	 * @return
	 */
	public void deleteMenu(Integer menuId);

	/**
	 * 更新菜单
	 *
	 * @param menu
	 * @return
	 */
	public void updateMenu(Menu menu);

	/**
	 * 根椐菜单名称查询记录条数判断菜单名称是否唯一
	 *
	 * @param menuName 菜单名称
	 * @return
	 */
	public Integer findMenuCount(String menuName);
}
