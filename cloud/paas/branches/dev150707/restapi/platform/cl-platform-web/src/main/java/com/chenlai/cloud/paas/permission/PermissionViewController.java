/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.entity.BizAction;
import com.chenlai.cloud.paas.bizobject.entity.BizModule;
import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizActionService;
import com.chenlai.cloud.paas.bizobject.service.IBizModuleService;
import com.chenlai.cloud.paas.bizobject.service.IBizObjectMetaService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.permission.function.entity.OwnerType;
import com.chenlai.cloud.paas.permission.function.entity.Permission;
import com.chenlai.cloud.paas.permission.function.service.IPermissionService;
import com.chenlai.cloud.paas.permission.function.service.IRoleService;
import com.chenlai.cloud.paas.permission.function.service.IUserRoleService;
import com.chenlai.cloud.paas.permission.runtime.IPermissionCallService;
import com.chenlai.cloud.paas.product.entity.Product;
import com.chenlai.cloud.paas.product.service.IProductService;
import com.chenlai.cloud.paas.ui.menu.entity.Menu;
import com.chenlai.cloud.paas.ui.menu.service.IMenuService;
import com.chenlai.cloud.paas.user.IUserService;
import com.chenlai.cloud.paas.user.User;
import com.chenlai.cloud.paas.util.TreeNode;
import com.chenlai.cloud.paas.util.TreeUtil;

/**
 * 网点授权action
 *
 * @author swing.luo
 */
@RestController
public class PermissionViewController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IBizModuleService bizModuleService;

	@Autowired
	private IBizObjectMetaService bizObjectMetaService;

	@Autowired
	private IBizActionService bizActionService;

	@Autowired
	private IRoleService roleService;

	@Autowired
	private IUserRoleService userRoleService;

	@Autowired
	private IPermissionService permissionService;

	@Autowired
	private IUserService userService;

	@Autowired
	private IProductService productService;

	@Autowired
	private IPermissionCallService permissionCallService;

	@Autowired
	private IMenuService menuService;

	/**
	 *
	 */
	private static String FIX_PRODUCT = "P-";

	private static String FIX_MODULE = "M-";

	private static String FIX_OBJECT = "O-";

	private static String FIX_ACTION = "A-";

	private static String FIX_BRANCH = "B-";

	private static String FIX_USER = "U-";

	private static String FIX_SPLIT = "S-";

	/**
	 *
	 * 获取用户当前网点及子网点信息，构建成树形结构
	 *
	 * @return
	 */
	@RequestMapping(value = "/userauth/getusertree", method = RequestMethod.POST)
	public List<TreeNode> getUserTree(HttpServletRequest request) {
		TreeUtil util = new TreeUtil();
		List<Branch> branchList = null;
		List<String> branchCodes = null;

		TreeNode node = null;
		String branchCode = null;
		Integer tenantId = null;
		try {
			util = new TreeUtil();

			// 读取会话信息
			UserSession userSession = UserSessionContext.getSessionContext();
			tenantId = userSession.getTenantId();
			branchCode = userSession.getBranchCode();

			// 查询网点
			branchList = branchService.findBranchAndSubBranch(branchCode, tenantId);
			// 获取网点编号
			branchCodes = new ArrayList<String>();
			for (Branch branch : branchList) {
				branchCodes.add(branch.getBranchCode());
			}
			List<User> users = userService.findInBranchs(tenantId, branchCodes);

			// 遍历用户
			for (User user : users) {
				// 过滤掉当前登录用户，自己不能给自己授权
				if (user.getUserId().equals(userSession.getUserId())) {
					continue;
				}
				node = new TreeNode(FIX_USER + user.getUserId().toString(), user.getUserName(), FIX_BRANCH + user.getBranchCode());
				node.setCls(TreeNode.CLS_USER);
				node.setType("USER");
				node.setLast(true);
				util.addNode(node);
			}

			// 遍历网点
			for (Branch branch : branchList) {
				node = new TreeNode();
				node.setId(FIX_BRANCH + branch.getBranchCode());
				node.setText(branch.getBranchName());
				node.setParentId(FIX_BRANCH + branch.getParentBranch());
				node.setCls(TreeNode.CLS_BRANCH);
				node.setType("BRANCH");
				util.addNode(node);
			}
			return util.buildCleanTree();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			branchList = null;
			branchCodes = null;
			node = null;
			branchCode = null;
			tenantId = null;
			if (util != null) {
				util.release();
				util = null;
			}
		}
		return null;
	}

	/**
	 *
	 * 获取用户已有的权限
	 *
	 * @param userId
	 * @return
	 */
	@RequestMapping(value = "/userauth/getuserauth", method = RequestMethod.POST)
	public Map<String, Object> getUserAuth(String userId, HttpServletRequest request) {
		List<String> codes = null;
		// 去掉前缀
		userId = StringUtils.removeStart(userId, FIX_USER);

		// 读取会话信息
		UserSession userSession = UserSessionContext.getSessionContext();
		List<Permission> permissionList = permissionService.findAllPermissionByUserId(userSession.getTenantId(), userId);
		if (permissionList != null && permissionList.size() > 0) {
			codes = new ArrayList<String>();
			for (Permission p : permissionList) {
				codes.add(builderActionCode(p.getBoCode(), p.getActionCode()));
			}
		}

		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("rows", codes);
		return resultMap;
	}

	/**
	 *
	 * 获取用户的角色以及授权信息
	 *
	 * @return
	 */
	@RequestMapping(value = "/userauth/getbiztree", method = RequestMethod.POST)
	public Map<String, Object> getUserBiz(HttpServletRequest request) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		try {
			// 读取会话信息
			UserSession userSession = UserSessionContext.getSessionContext();

			// 产品编码列表
			List<String> productCodes = userSession.getProductCodes();
			Integer userId = userSession.getUserId();
			boolean isAdmin = userSession.isAdmin();

			// 查询用户的权限树
			List<TreeNode> arrays = getUserBizTree(userSession.getTenantId(), productCodes, userId, null, isAdmin);
			List<TreeNode> treeNodes = null;

			if (arrays != null && arrays.size() > 0) {
				// 实例化对象
				treeNodes = new ArrayList<>();

				// 删除一级节点的空节点
				for (TreeNode node : arrays) {
					if (!node.isLast() && isEmpty(node)) {
						// nodeList.remove(node);
					} else {
						treeNodes.add(node);
					}
				}
				sortTree(treeNodes, productCodes);
			}
			resultMap.put("nodeList", treeNodes);
		} catch (Exception e) {
			log.error("获取用户的权限数据异常", e);
		}
		return resultMap;
	}

	/**
	 * 获取用户业务信息
	 *
	 * @param tenantId 租户ID
	 * @param productCodes 产品编码列表
	 * @param sysUserId 用户ID
	 * @param checkedIds 选中的权限ID集合
	 * @param isAdmin 是否超级管理员
	 * @return
	 */
	private List<TreeNode> getUserBizTree(Integer tenantId, List<String> productCodes, Integer sysUserId, List<String> checkedIds, boolean isAdmin) {
		List<BizAction> actionList = null;
		try {
			// 查询用户所拥有的权限菜单
			actionList = bizActionService.findUserMenuByUserId(tenantId, sysUserId, productCodes);
			return getTree(tenantId, productCodes, actionList, checkedIds);
		} catch (Exception e) {
			log.error("getTree error:", e);
		}
		return null;
	}

	/**
	 *
	 * 网点信息
	 *
	 * @param tenantId 租户ID
	 * @param productCodes 产品编码列表
	 * @param actionList 操作列表
	 * @param checkedIds 默认选择id
	 * @return
	 */
	private List<TreeNode> getTree(Integer tenantId, List<String> productCodes, List<BizAction> actionList, List<String> checkedIds) {
		TreeUtil util = new TreeUtil();
		List<BizModule> moduleList = null;
		List<BizObjectMeta> objectList = null;
		List<Product> productList = null;
		try {
			if (tenantId == null) {
				throw new CLException("9999", "tenantId不能为空");
			}
			if (actionList == null || actionList.isEmpty()) {
				return null;
			}

			// 查询模块
			moduleList = bizModuleService.find(productCodes);

			// 查询业务对象
			BizObjectMeta queryParam = new BizObjectMeta();
			queryParam.setTenantId(0);
			queryParam.setProductCodes(productCodes);
			objectList = bizObjectMetaService.find(queryParam);

			// 查询产品
			productList = productService.findProduct(productCodes);

			// 遍历业务动作
			for (BizAction action : actionList) {
				// 没有业务对象的操作不展现
				if (checkBoCode(objectList, action.getBoCode())) {
					String id = builderActionCode(action.getBoCode(), action.getActionCode());
					String text = action.getActionName();
					String pid = FIX_OBJECT + action.getBoCode() + FIX_SPLIT + action.getProductCode();
					TreeNode node = new TreeNode(id, text, pid);
					node.setLast(true);
					// 设置类型,页面根据此字段需要做处理
					node.setType("A");
					if (checkedIds != null && checkedIds.contains(id)) {
						node.setChecked(true);
						node.setStatus(TreeNode.CHECKED);
					} else {
						node.setStatus(TreeNode.UNCHECKED);
					}
					util.addNode(node);
				}
			}

			// 遍历业务对象
			for (BizObjectMeta o : objectList) {
				String id = FIX_OBJECT + o.getBoCode() + FIX_SPLIT + o.getProductCode();
				String text = o.getBoName();
				String pid = FIX_MODULE + o.getModuleId();
				if (util.isExistsParent(id)) {
					util.addNode(new TreeNode(id, text, pid));
				}
			}

			// 遍历模块
			for (BizModule m : moduleList) {
				String id = FIX_MODULE + m.getModuleId();
				String text = m.getModuleName();
				// 父id
				String pid = FIX_MODULE + m.getParentModuleId();
				if (m.getParentModuleId() == 0) {
					pid = FIX_PRODUCT + m.getProductCode();
				}
				util.addNode(new TreeNode(id, text, pid));
			}

			// 遍历产品
			for (Product product : productList) {
				String id = FIX_PRODUCT + product.getProductCode();
				String text = product.getProductName();
				if (util.isExistsParent(id)) {
					util.addNode(new TreeNode(id, text, null));
				}
			}
			return util.buildCleanTree();
		} finally {
			moduleList = null;
			objectList = null;
			actionList = null;
			util.release();
			util = null;
		}
	}

	/**
	 * 当前的操作没有对应的业务对象，则不进行展示
	 *
	 * @param objectList 业务对象列表
	 * @param boCode 业务对象编码
	 * @return true:存在 false:不存在
	 */
	private boolean checkBoCode(List<BizObjectMeta> objectList, String boCode) {
		if (objectList != null && objectList.size() > 0) {
			for (BizObjectMeta bizObjectMeta : objectList) {
				if (boCode.equals(bizObjectMeta.getBoCode())) {
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * 按菜单显示排序值排序
	 *
	 * @param treeNodes 权限树数据
	 * @param productCodes 产品编码列表
	 */
	private void sortTree(List<TreeNode> treeNodes, List<String> productCodes) {
		// 获取所有菜单
		List<Menu> allMenus = menuService.findMenu(productCodes);
		final Map<String, Menu> menuOrderMap = new HashMap<>();
		Menu oldMenu = null;

		// 取菜单的显示排序值
		for (Menu menu : allMenus) {
			String menuBoCode = menu.getBoCode();
			if (menuBoCode == null || "".equals(menuBoCode)) {
				continue;
			}

			oldMenu = menuOrderMap.get(menuBoCode);
			if (oldMenu == null || menu.compareTo(oldMenu) < 0) {
				// 如果重复，取比较小的显示排序值
				menuOrderMap.put(menuBoCode, menu);
			}
		}

		// 重新排序权限
		Comparator<TreeNode> comparator = new Comparator<TreeNode>() {
			@Override
			public int compare(TreeNode o1, TreeNode o2) {
				// 获取业务编码
				String boCode1 = o1.getId().replace(FIX_OBJECT, "").split(FIX_SPLIT)[0];
				String boCode2 = o2.getId().replace(FIX_OBJECT, "").split(FIX_SPLIT)[0];
				if (menuOrderMap.get(boCode1) == null || menuOrderMap.get(boCode2) == null) {
					return 0;
				}
				Integer displayOrder1 = menuOrderMap.get(boCode1).getDisplayOrder();
				Integer displayOrder2 = menuOrderMap.get(boCode2).getDisplayOrder();
				if (displayOrder1 == null) {
					displayOrder1 = 0;
				}
				if (displayOrder2 == null) {
					displayOrder2 = 0;
				}
				return displayOrder1.compareTo(displayOrder2);
			}
		};

		// 权限格式为：产品-模块-菜单-事件，所以在第三层做排序
		List<TreeNode> modules = null;
		List<TreeNode> children = null;
		for (TreeNode treeNode : treeNodes) {
			// 模块组
			modules = treeNode.getChildren();
			if (modules != null && modules.size() > 0) {
				for (TreeNode module : modules) {
					// 菜单
					children = module.getChildren();
					if (children != null && children.size() > 0) {
						Collections.sort(children, comparator);
						module.setChildren(children);
					}
				}
			}
		}
	}

	/**
	 *
	 * 获取用户当前网点及子网点信息，构建成树形结构
	 *
	 * @return
	 */
	@RequestMapping(value = "/roleauth/branchdata", method = RequestMethod.POST)
	public List<TreeNode> branchdata(HttpServletRequest request) {
		TreeUtil util = new TreeUtil();
		List<Branch> branchList = null;
		TreeNode node = null;
		String branchCode = null;
		Integer tenantId = null;
		try {
			// 读取会话信息
			UserSession userSession = UserSessionContext.getSessionContext();
			branchCode = userSession.getBranchCode();
			tenantId = userSession.getTenantId();

			// 获取网点信息
			branchList = branchService.findBranchAndSubBranch(branchCode, tenantId);
			util = new TreeUtil();
			for (Branch branch : branchList) {
				node = new TreeNode();
				node.setId(branch.getBranchCode());
				node.setText(branch.getBranchName());
				node.setParentId(branch.getParentBranch());
				if (StringUtils.equals(branchCode, branch.getBranchCode())) {
					node.setRoot(true);
				}
				util.addNode(node);
			}
			return util.buildTree();
		} finally {
			// 释放资源
			util.release();
			branchList = null;
			node = null;
			branchCode = null;
			tenantId = null;
		}
	}

	/**
	 *
	 * 获取角色当前网点及子网点信息，构建成树形结构
	 *
	 * @return
	 */
	@RequestMapping(value = "/roleauth/roledata", method = RequestMethod.POST)
	public Map<String, Object> rolebizdata(Integer roleId, String branchCode, HttpServletRequest request) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		try {
			// 读取会话信息
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer userId = userSession.getUserId();
			Integer tenantId = userSession.getTenantId();
			List<String> productCodes = userSession.getProductCodes();
			boolean isAdmin = userSession.isAdmin();

			// 查询权限数据
			List<TreeNode> bizData = getRoleBizData(tenantId, productCodes, roleId, userId, isAdmin);

			// 排序
			sortTree(bizData, productCodes);

			// 查询用户数据
			List<TreeNode> userData = getRoleUserData(tenantId, roleId, branchCode, userId);
			resultMap.put("biz", bizData);
			resultMap.put("user", userData);
			return resultMap;
		} catch (Exception e) {
			log.error("获取角色网点信息异常", e);
		}

		return null;
	}

	/**
	 *
	 * 获取网点业务数据
	 *
	 * @param tenantId 租户ID
	 * @param productCodes 产品编码列表
	 * @param roleId 角色ID
	 * @param userId 用户ID
	 * @param isAdmin 是否超级管理员
	 * @return
	 */
	private List<TreeNode> getRoleBizData(Integer tenantId, List<String> productCodes, Integer roleId, Integer userId, boolean isAdmin) {
		List<String> checkedIds = null;
		List<BizAction> actionList = null;
		List<TreeNode> nodeList = null;
		try {
			actionList = bizActionService.findByOwner(tenantId, OwnerType.ROLE.getValue(), roleId.toString(), productCodes);
			if (actionList != null && !actionList.isEmpty()) {
				checkedIds = new ArrayList<String>();
				for (BizAction action : actionList) {
					String id = builderActionCode(action.getBoCode(), action.getActionCode());
					checkedIds.add(id);
				}
			}
			nodeList = getUserBizTree(tenantId, productCodes, userId, checkedIds, isAdmin);
			if (nodeList != null) {
				// 删除一级节点的空节点
				for (TreeNode node : nodeList) {
					if (!node.isLast() && isEmpty(node)) {
						nodeList.remove(node);
					}
				}
			}
			return nodeList;
		} catch (Exception e) {
			log.error("获取角色网点信息异常", e);
		} finally {
			checkedIds = null;
			actionList = null;
			nodeList = null;
		}
		return null;
	}

	/**
	 *
	 * 获取角色的用户信息
	 *
	 * @param tenantId
	 * @param roleId
	 * @param branchCode
	 * @param currUserId
	 * @return
	 */
	private List<TreeNode> getRoleUserData(Integer tenantId, Integer roleId, String branchCode, int currUserId) {
		TreeUtil util = new TreeUtil();
		List<Integer> checkedIds = null;
		List<User> userList = null;
		TreeNode node = null;
		try {
			userList = userService.findByBranch(tenantId, branchCode);
			checkedIds = userRoleService.findUserByRoleId(roleId);
			for (User user : userList) {
				if (user.getUserId().intValue() != currUserId) {
					node = new TreeNode();
					node.setId(user.getUserId().toString());
					node.setText(user.getUserName());
					if (checkedIds != null && checkedIds.contains(user.getUserId())) {
						node.setChecked(true);
					}
					util.addNode(node);
				}
			}
			return util.buildTree();
		} catch (Exception e) {
			log.error("获取角色网点信息异常", e);
		} finally {
			util.release();
			checkedIds = null;
			userList = null;
		}
		return null;
	}

	/**
	 *
	 * 判断节点是否存在子节点
	 *
	 * @param node
	 * @return
	 */
	private static boolean isEmpty(TreeNode node) {
		if (node.getChildren() == null || node.getChildren().isEmpty()) {
			return true;
		}
		return false;
	}

	/**
	 *
	 * 获取当前用户指定模块下的业务动作权限
	 *
	 * @return
	 */
	@RequestMapping(value = "/permission/findaction", method = RequestMethod.POST)
	public Map<String, Object> findPermission(String boCode, HttpServletRequest request) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		List<Permission> permissions = null;
		List<String> actionCodes = null;
		// 读取会话信息
		UserSession userSession = UserSessionContext.getSessionContext();

		permissions = permissionCallService.findByUserAndBocode(userSession.getTenantId(), userSession.getUserId(), boCode);
		if (permissions != null && !permissions.isEmpty()) {
			actionCodes = new ArrayList<String>();
			for (Permission permission : permissions) {
				actionCodes.add(permission.getActionCode());
			}
		}
		resultMap.put("userId", userSession.getUserId());
		resultMap.put("userCode", userSession.getUserCode());
		resultMap.put("branchCode", userSession.getBranchCode());
		resultMap.put("actionCodes", actionCodes);
		return resultMap;
	}

	private static String builderActionCode(String boCode, String actionCode) {
		return FIX_ACTION + boCode + "~" + actionCode;
	}
}
