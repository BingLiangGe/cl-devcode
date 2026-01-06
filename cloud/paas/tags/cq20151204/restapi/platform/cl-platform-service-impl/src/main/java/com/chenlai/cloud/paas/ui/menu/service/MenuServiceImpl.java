/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ui.menu.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.ui.menu.dao.IMenuDao;
import com.chenlai.cloud.paas.ui.menu.entity.Menu;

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
		return list;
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

	@Override
	public List<Menu> findByProductMenu(String productCode, String topMenuCode) {
		return menuDao.findByProductMenu(productCode, topMenuCode);
	}

	@Override
	public List<Menu> findTopByProduct(String productCode) {
		return menuDao.findTopByProduct(productCode);
	}
}