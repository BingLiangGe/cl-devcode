/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ui.menu;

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

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.permission.function.entity.Permission;
import com.chenlai.cloud.paas.permission.runtime.IPermissionCallService;
import com.chenlai.cloud.paas.ui.menu.entity.Menu;
import com.chenlai.cloud.paas.ui.menu.service.IMenuService;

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
	public StaticExchangeEntity<Menu> query() {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();
		String productCode = userSession.getProductCode();

		List<Menu> rows = getUserMenu(tenantId, userId, productCode);
		StaticExchangeEntity<Menu> datas = new StaticExchangeEntity<Menu>();
		datas.setMain(rows);

		// 其他的信息
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("user", userSession); // 需要从会话中取得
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
		int size = 0;
		try {
			permissions = permissionCallService.findAllByUser(tenantId, userId);
			boCodes = new HashSet<String>();
			actionCodes = new HashSet<String>();
			if (permissions != null && !permissions.isEmpty()) {
				size = permissions.size();
				for (int i = 0; i < size; i++) {
					permission = permissions.get(i);
					boCodes.add(permission.getBoCode());
					actionCodes.add(permission.getActionCode());
				}
			}
			return builderMenu(productCode, boCodes, actionCodes);
		} catch (Exception e) {
			log.error("获取用户菜单异常", e);
			throw e;
		} finally {
			permissions = null;
			boCodes = null;
			actionCodes = null;
			permission = null;
			size = 0;
		}

	}

	/**
	 *
	 * 构建用户菜单
	 *
	 * @param boCodes
	 * @param actionCodes
	 * @param productCode
	 */
	private List<Menu> builderMenu(String productCode, Set<String> boCodes, Set<String> actionCodes) {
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
			throw e;
		} finally {
			allMenus = null;
			rootMenus = null;
			childMenus = null;
		}
	}

	/**
	 *
	 * 菜单生成树形结构
	 *
	 * @param rootMenus
	 * @param childMenus
	 * @return
	 */
	private List<Menu> treeMenu(List<Menu> rootMenus, List<Menu> childMenus) {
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

			// 子级菜单
			List<Menu> children = null;
			// 子子级菜单
			List<Menu> grandson = null;
			// 遍历子节点
			for (Menu menu : childMenus) {
				// 判断该节点的父节点是否存在
				parentMenu = nodeMap.get(menu.getParentMenuId());
				if (parentMenu == null) {
					continue;
				}
				// 将当前节点放到父节点的children中
				children = parentMenu.getChildren();
				if (children == null) {
					children = new ArrayList<Menu>();
					parentMenu.setChildren(children);
				}
				children.add(menu);
				children = null;
			}
			// 过滤空节点的父节点
			menuList = new ArrayList<Menu>();
			for (Menu menu : rootMenus) {
				if ("0".equals(menu.getMenuCode())) {
					menuList.add(menu);
					continue;
				}
				children = menu.getChildren();
				if (children != null && !children.isEmpty()) {
					subMenus = new ArrayList<Menu>();
					for (Menu childMenu : children) {
						grandson = menu.getChildren();
						if (grandson != null && !grandson.isEmpty()) {
							subMenus.add(childMenu);
						}
					}
					if (!subMenus.isEmpty()) {
						menu.setChildren(subMenus);
						menuList.add(menu);
					}
				}
				// 使用完清空
				children = null;
				grandson = null;
			}
			return menuList;
		} catch (Exception e) {
			log.error("获取用户菜单异常", e);
			throw e;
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
	}

	/**
	 *
	 * 判断菜单是否有权限
	 *
	 * @param menu
	 * @param boCodes
	 * @param actionCodes
	 * @return
	 */
	private static boolean isExistPermission(Menu menu, Set<String> boCodes, Set<String> actionCodes) {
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
	private static boolean isRoot(Menu menu) {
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
		List<Menu> menus = menuService.findAll();
		if (menus != null && menus.size() > 0) {
			for (Menu menu : menus) {
				if (menu.getParentMenuId() == null) {
					results.add(menu);
				}
			}
		}
		StaticExchangeEntity<Menu> datas = new StaticExchangeEntity<Menu>();
		datas.setMain(results);
		return datas;
	}
	
	/**
	 * 根据产品编码查询顶级菜单
	 *
	 * @param productCode
	 * @return
	 */
	@RequestMapping(value = "/findTopByProduct", method = RequestMethod.POST)
	public StaticExchangeEntity<Menu> findTopMenu(@RequestBody StaticExchangeEntity<Menu> condition) {
		StaticExchangeEntity<Menu> result = new StaticExchangeEntity<Menu>();
		if(condition != null && condition.getSimpleCriteria() != null){
			Map<String, Object> criteria = condition.getSimpleCriteria();
			String productCode = (String)criteria.get("productCode");
			if (productCode == null) {
				throw new CLException("module-1000");
			}
			List<Menu> Menus = menuService.findTopByProduct(productCode);
			if (Menus == null || Menus.isEmpty()) {
				throw new CLException("module-1003");
			}
			result.setMain(Menus);
		}
		return result;
	}
	/**
	 * 根据产品编码和模块编码查询三级菜单
	 *
	 * @param productCode
	 * @param menuCode
	 * @return
	 */
	@RequestMapping(value = "/findByProductMenu", method = RequestMethod.POST)
	public StaticExchangeEntity<Menu> findByProductModule(@RequestBody StaticExchangeEntity<Menu> condition) {
		StaticExchangeEntity<Menu> result = new StaticExchangeEntity<Menu>();
		if(condition != null && condition.getSimpleCriteria() != null){
			Map<String, Object> criteria = condition.getSimpleCriteria();
			String productCode = (String)criteria.get("productCode");
			if (productCode == null) {
				throw new CLException("module-1000");
			}
			String topMenuCode = (String)criteria.get("topMenuCode");
			if (topMenuCode == null) {
				throw new CLException("module-1002");
			}
			List<Menu> Menus = menuService.findByProductMenu(productCode,topMenuCode);
			if (Menus == null || Menus.isEmpty()) {
				throw new CLException("module-1003");
			}
			result.setMain(Menus);
		}
		return result;
	}
}
