/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ui.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.ui.dao.IMenuDao;
import com.chenlai.cloud.paas.ui.entity.Menu;
import com.chenlai.cloud.paas.ui.service.IMenuService;

/**
 * 表ui_menu的Service接口实现
 *
 * @author Lance.Lin
 */
@Service("menuService")
public class MenuServiceImpl implements IMenuService {

	@Autowired
	private IMenuDao menuDao;

	@Override
	public List<Menu> findMenu(String productCode) {
		List<Menu> list = menuDao.findMenu(productCode);
		// // 菜单列表
		// List<Menu> menus = null;
		// if (list != null && list.size() > 0) {
		// menus = new ArrayList<Menu>();
		// for (Menu info : list) {
		// if (info.getParentMenuId() == null) {
		// info.setChildren(getChildrenMenu(info.getMenuId(), list));
		// menus.add(info);
		// }
		// }
		//
		// // 一级模块排序
		// Collections.sort(menus);
		// for (Menu menu : menus) {
		// // 二级菜单排序
		// Collections.sort(menu.getChildren());
		//
		// // 三级菜单排序
		// List<Menu> childrenMenus = menu.getChildren();
		// for (Menu childrenMenu : childrenMenus) {
		// Collections.sort(childrenMenu.getChildren());
		// }
		// }
		// }

		return list;
	}

	/**
	 * 查找菜单下面所有的子菜单列表
	 *
	 * @param parentId 父菜单ID
	 * @param list 所有菜单数据
	 * @return
	 */
	private List<Menu> getChildrenMenu(Integer parentId, List<Menu> list) {
		List<Menu> menus = new ArrayList<Menu>();
		for (Menu menu : list) {
			Integer parentMenuId = menu.getParentMenuId();
			if (parentMenuId != null) {
				if (menu.getParentMenuId().equals(parentId)) {
					// 递归查找
					menu.setChildren(getChildrenMenu(menu.getMenuId(), list));
					menus.add(menu);
				}
			}
		}

		return menus;
	}

	@Override
	public boolean save(List<Menu> menuList) {
		if (menuList == null || menuList.size() == 0) {
			return false;
		}

		List<Menu> insertList = new ArrayList<Menu>();
		List<Menu> updateList = new ArrayList<Menu>();
		List<Menu> deleteList = new ArrayList<Menu>();
		for (Menu info : menuList) {
			if (info.inserted()) {
				insertList.add(info);
			} else if (info.updated()) {
				updateList.add(info);
			} else if (info.deleted()) {
				deleteList.add(info);
			}
		}

		// 删除
		for (Menu info : deleteList) {
			delete(info.getMenuId());
		}

		// 更新
		for (Menu info : updateList) {
			update(info);
		}

		// 新增
		for (Menu info : insertList) {
			if (!exists(info.getMenuName())) {
				insert(info);
			}
		}
		return true;
	}

	@Override
	public void insert(Menu menu) {
		menuDao.insertMenu(menu);
	}

	@Override
	public void delete(Integer menuId) {
		menuDao.deleteMenu(menuId);
	}

	@Override
	public void update(Menu menu) {
		menuDao.updateMenu(menu);
	}

	@Override
	public boolean exists(String menuName) {
		int count = menuDao.findMenuCount(menuName);
		return count == 0 ? false : true;
	}

	@Override
	public List<Menu> findAll() {
		return menuDao.findMenu(null);
	}
}