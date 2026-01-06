/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ui;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.permission.function.entity.Permission;
import com.chenlai.cloud.paas.permission.runtime.IPermissionCallService;
import com.chenlai.cloud.paas.ui.entity.Menu;
import com.chenlai.cloud.paas.ui.service.IMenuService;

/**
 * 菜单的操作入口类
 * 
 * @author Lance.Lin
 */
@RestController
@RequestMapping("/menu")
public class MenuController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IMenuService menuService;

	@Autowired
	private IPermissionCallService permissionCallService;

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Menu> query(HttpServletRequest request) {
		// 从会话中读取登录信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		Integer tenantId = sessionUser.getTenantId();
		Integer userId = sessionUser.getUserId();
		String productCode = sessionUser.getProductCode();
		List<Menu> rows = getUserMenu(tenantId, userId, productCode);
		StaticExchangeEntity<Menu> datas = new StaticExchangeEntity<Menu>();
		datas.setMain(rows);

		// 其他的信息
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("user", sessionUser); // 需要从会话中取得
		datas.setExtraInfo(map);
		return datas;
	}

	/**
	 * 
	 * 获取用户所拥有的菜单
	 *
	 * @param tenantId
	 * @param userId
	 * @param productCode 产品编号
	 */
	private List<Menu> getUserMenu(Integer tenantId, Integer userId, String productCode) {
		List<Permission> permissions = null;
		Set<String> boCodes = null;
		Set<String> actionCodes = null;
		Permission permission = null;
		try {
			permissions = permissionCallService.findAllByUser(tenantId, userId);
			boCodes = new HashSet<String>();
			actionCodes = new HashSet<String>();
			if (permissions != null && !permissions.isEmpty()) {
				for (int i = 0; i < permissions.size(); i++) {
					permission = permissions.get(i);
					boCodes.add(permission.getBoCode());
					actionCodes.add(permission.getActionCode());
				}
			}
		} catch (Exception e) {
			log.error("获取用户菜单异常", e);
		}
		return builderMenu(productCode, boCodes, actionCodes);
	}

	/**
	 * 
	 * 构建用户菜单
	 *
	 * @param boCodes
	 * @param actionCodes
	 * @param productCode
	 */
	public List<Menu> builderMenu(String productCode, Set<String> boCodes, Set<String> actionCodes) {
		// 所有菜单
		List<Menu> allMenus = null;
		// 一级节点的菜单
		List<Menu> rootMenus = null;
		// 子节点的菜单
		List<Menu> childMenus = null;
		try {
			rootMenus = new ArrayList<Menu>();
			childMenus = new ArrayList<Menu>();
			allMenus = menuService.findMenu(productCode);
			// allMenus = menuService.findAll(tenantId);
			for (Menu menu : allMenus) {
				if (isRoot(menu)) {
					// 父菜单可以添加
					rootMenus.add(menu);
				} else if (isExistPermission(menu, boCodes, actionCodes)) {
					// 判断是否存在权限
					childMenus.add(menu);
				}
			}
			return treeMenu(rootMenus, childMenus);
		} catch (Exception e) {
			log.error("获取用户菜单异常", e);
		} finally {
			allMenus = null;
			rootMenus = null;
			childMenus = null;
		}
		return null;
	}

	/**
	 * 
	 * 菜单生成树形结构
	 *
	 * @param rootMenus
	 * @param childMenus
	 * @return
	 */
	public List<Menu> treeMenu(List<Menu> rootMenus, List<Menu> childMenus) {
		Map<Integer, Menu> nodeMap = new HashMap<Integer, Menu>();
		Menu parentMenu = null;// 父节点
		List<Menu> menuList = null;
		List<Menu> subMenus = null;
		try {
			// 遍历父节点
			for (Menu menu : rootMenus) {
				nodeMap.put(menu.getMenuId(), menu);
			}
			// 遍历二三级节点
			for (Menu menu : childMenus) {
				nodeMap.put(menu.getMenuId(), menu);
			}
			// 遍历子节点
			for (Menu menu : childMenus) {
				parentMenu = nodeMap.get(menu.getParentMenuId());
				if (parentMenu == null) {
					continue;
				}
				if (parentMenu.getChildren() == null) {
					parentMenu.setChildren(new ArrayList<Menu>());
				}
				parentMenu.getChildren().add(menu);
			}
			// 过滤空节点的父节点
			menuList = new ArrayList<Menu>();
			for (Menu menu : rootMenus) {
				if (menu.getChildren() != null && !menu.getChildren().isEmpty()) {
					subMenus = new ArrayList<Menu>();
					for (Menu childMenu : menu.getChildren()) {
						if (childMenu.getChildren() != null && !childMenu.getChildren().isEmpty()) {
							subMenus.add(childMenu);
						}
					}
					if (!subMenus.isEmpty()) {
						menu.setChildren(subMenus);
						menuList.add(menu);
					}
				}
			}
			return menuList;
		} catch (Exception e) {
			log.error("获取用户菜单异常", e);
		} finally {
			if (nodeMap != null) {
				nodeMap.clear();
				nodeMap = null;
			}
			parentMenu = null;
			rootMenus = null;
			childMenus = null;
			menuList = null;
			subMenus = null;
		}
		return null;
	}

	// /**
	// *
	// * 菜单生成树形结构
	// *
	// * @param rootMenus
	// * @param childMenus
	// * @return
	// */
	// public List<Menu> treeMenu(List<Menu> rootMenus, List<Menu> childMenus) {
	// Map<Integer, Menu> rootMap = new HashMap<Integer, Menu>();
	// Menu parentMenu = null;// 父节点
	// List<Menu> menuList = null;
	// try {
	// // 遍历父节点
	// for (Menu menu : rootMenus) {
	// rootMap.put(menu.getMenuId(), menu);
	// }
	// // 遍历子节点
	// for (Menu menu : childMenus) {
	// parentMenu = rootMap.get(menu.getParentMenuId());
	// if (parentMenu == null) {
	// continue;
	// }
	// if (parentMenu.getChildren() == null) {
	// parentMenu.setChildren(new ArrayList<Menu>());
	// }
	// parentMenu.getChildren().add(menu);
	// }
	// // 过滤空节点的父节点
	// menuList = new ArrayList<Menu>();
	// for (Menu menu : rootMenus) {
	// if (menu.getChildren() != null && !menu.getChildren().isEmpty()) {
	// menuList.add(menu);
	// }
	// }
	// return menuList;
	// } catch (Exception e) {
	// log.error("获取用户菜单异常", e);
	// } finally {
	// if (rootMap != null) {
	// rootMap.clear();
	// rootMap = null;
	// }
	// parentMenu = null;
	// rootMenus = null;
	// childMenus = null;
	// menuList = null;
	// }
	// return null;
	// }

	/**
	 * 
	 * 判断菜单是否有权限
	 *
	 * @param menu
	 * @param boCodes
	 * @param actionCodes
	 * @return
	 */
	public static boolean isExistPermission(Menu menu, Set<String> boCodes, Set<String> actionCodes) {
		String boCode = menu.getBoCode();
		String actionCode = menu.getActionCode();
		// 如果菜单的bocode和actioncode同时为空，则代表不受权限控制，可以展示
		if (StringUtils.isBlank(boCode) && StringUtils.isBlank(actionCode)) {
			return true;
		}
		if (StringUtils.isBlank(boCode)) {
			return false;
		}
		if (StringUtils.isBlank(actionCode)) {
			// 如果actionCode为空，只要boCode存在即可返回true
			if (boCodes.contains(boCode)) {
				return true;
			}
		} else {
			// 菜单actionCode不为空，则需要匹配boCode以及actionCode
			if (boCodes.contains(boCode) && actionCodes.contains(actionCode)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * 判断菜单是否是父节点
	 *
	 * @param menu
	 * @return
	 */
	public static boolean isRoot(Menu menu) {
		if (menu.getParentMenuId() == null) {
			return true;
		}
		return false;
	}

	/**
	 * 添、删、改
	 * 
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<Menu> save(@RequestBody StaticExchangeEntity<Menu> condition) {
		List<Menu> list = condition.getMain();
		menuService.save(list);
		return condition;
	}

	/**
	 * 查询所有菜单列表
	 * 
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/queryMenu", method = RequestMethod.POST)
	public StaticExchangeEntity<Menu> queryMenu(HttpServletRequest request) {
		List<Menu> rows = menuService.findAll();
		StaticExchangeEntity<Menu> datas = new StaticExchangeEntity<Menu>();
		datas.setMain(rows);
		return datas;
	}

	@RequestMapping(value = "/queryparentmenu", method = RequestMethod.POST)
	public StaticExchangeEntity<Menu> queryParentMenu(HttpServletRequest request) {
		// 父菜单列表
		List<Menu> results = new ArrayList<Menu>();

		// 查询用户所有的菜单
		List<Menu> rows = menuService.findAll();
		if (rows != null && rows.size() > 0) {
			for (Menu menu : rows) {
				if (menu.getParentMenuId() == null) {
					results.add(menu);
				}
			}
		}

		StaticExchangeEntity<Menu> datas = new StaticExchangeEntity<Menu>();
		datas.setMain(results);
		return datas;
	}
}
