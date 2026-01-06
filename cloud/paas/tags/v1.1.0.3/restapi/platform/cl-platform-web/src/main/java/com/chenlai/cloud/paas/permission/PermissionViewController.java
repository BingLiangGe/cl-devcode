/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission;

import java.util.ArrayList;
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
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.permission.function.entity.OwnerType;
import com.chenlai.cloud.paas.permission.function.entity.Permission;
import com.chenlai.cloud.paas.permission.function.service.IPermissionService;
import com.chenlai.cloud.paas.permission.function.service.IRoleService;
import com.chenlai.cloud.paas.permission.function.service.IUserRoleService;
import com.chenlai.cloud.paas.permission.runtime.IPermissionCallService;
import com.chenlai.cloud.paas.product.entity.Product;
import com.chenlai.cloud.paas.product.service.IProductService;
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

	/**
	 * 
	 */
	private static String FIX_PRODUCT = "P-";

	private static String FIX_MODULE = "M-";

	private static String FIX_OBJECT = "O-";

	private static String FIX_ACTION = "A-";

	private static String FIX_BRANCH = "B-";

	private static String FIX_USER = "U-";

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
		SessionUser sessionUser = null;
		try {
			util = new TreeUtil();

			// 读取会话信息
			sessionUser = RedisCacheUtils.getUser(request);
			tenantId = sessionUser.getTenantId();
			branchCode = sessionUser.getBranchCode();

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
				if (user.getUserId().equals(sessionUser.getUserId())) {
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
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		List<Permission> permissionList = permissionService.findAllPermissionByUserId(sessionUser.getTenantId(), userId);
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
			SessionUser sessionUser = RedisCacheUtils.getUser(request);

			// 查询用户的权限树
			List<TreeNode> arrays = getUserBizTree(sessionUser.getTenantId(), sessionUser.getUserId(), null, sessionUser.isAdmin());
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
			}

			resultMap.put("nodeList", treeNodes);
		} catch (Exception e) {
			log.error("获取用户的权限数据异常", e);
		}
		return resultMap;
	}

	/**
	 * 
	 * 获取用户业务信息
	 *
	 * @param tenantId 租户id
	 * @param branchCode 网点编号
	 * @param checkedIds 默认选择id
	 * @param isAdmin 是否超级管理员
	 * @return
	 */
	private List<TreeNode> getUserBizTree(Integer tenantId, Integer sysUserId, List<String> checkedIds, boolean isAdmin) {
		List<BizAction> actionList = null;
		try {
			// 查询用户所拥有的权限菜单
			actionList = bizActionService.findUserMenuByUserId(tenantId, sysUserId);
			return getTree(tenantId, actionList, checkedIds);
		} catch (Exception e) {
			log.error("getTree error:", e);
		}
		return null;
	}

	/**
	 * 
	 * 网点信息
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param checkedIds
	 * @return
	 */
	private List<TreeNode> getTree(Integer tenantId, List<BizAction> actionList, List<String> checkedIds) {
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
			moduleList = bizModuleService.find(tenantId);

			// 查询业务对象
			BizObjectMeta queryParam = new BizObjectMeta();
			queryParam.setTenantId(tenantId);
			objectList = bizObjectMetaService.find(queryParam);

			// 查询产品
			productList = productService.findAll();
			// 遍历业务动作
			for (BizAction action : actionList) {
				String id = builderActionCode(action.getBoCode(), action.getActionCode());
				String text = action.getActionName();
				String pid = FIX_OBJECT + action.getBoCode();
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
			// 遍历业务对象
			for (BizObjectMeta o : objectList) {
				String id = FIX_OBJECT + o.getBoCode();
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
	 * 
	 * 获取用户当前网点及子网点信息，构建成树形结构
	 *
	 * @return
	 */
	@RequestMapping(value = "/roleauth/branchdata", method = RequestMethod.POST)
	public List<TreeNode> branchdata(HttpServletRequest request) {
		SessionUser sessionUser = null;
		TreeUtil util = new TreeUtil();
		List<Branch> branchList = null;
		TreeNode node = null;
		String branchCode = null;
		Integer tenantId = null;
		try {
			// 读取会话信息
			sessionUser = RedisCacheUtils.getUser(request);
			branchCode = sessionUser.getBranchCode();
			tenantId = sessionUser.getTenantId();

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
			sessionUser = null;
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
		Integer tenantId = null;
		Integer userId = null;
		SessionUser sessionUser = null;
		List<TreeNode> bizData = null;
		List<TreeNode> userData = null;
		Map<String, Object> resultMap = new HashMap<String, Object>();
		try {
			// 读取会话信息
			sessionUser = RedisCacheUtils.getUser(request);
			userId = sessionUser.getUserId();
			tenantId = sessionUser.getTenantId();

			bizData = getRoleBizData(tenantId, roleId, userId, sessionUser.isAdmin());
			userData = getRoleUserData(tenantId, roleId, branchCode);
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
	 * @param tenantId
	 * @param roleId
	 * @param userId
	 * @param isAdmin 是否超级管理员
	 * @return
	 */
	private List<TreeNode> getRoleBizData(Integer tenantId, Integer roleId, Integer userId, boolean isAdmin) {
		List<String> checkedIds = null;
		List<BizAction> actionList = null;
		List<TreeNode> nodeList = null;
		try {
			actionList = bizActionService.findByOwner(tenantId, OwnerType.ROLE.getValue(), roleId.toString());
			if (actionList != null && !actionList.isEmpty()) {
				checkedIds = new ArrayList<String>();
				for (BizAction action : actionList) {
					String id = builderActionCode(action.getBoCode(), action.getActionCode());
					checkedIds.add(id);
				}
			}
			nodeList = getUserBizTree(tenantId, userId, checkedIds, isAdmin);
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
	 * @return
	 */
	private List<TreeNode> getRoleUserData(Integer tenantId, Integer roleId, String branchCode) {
		TreeUtil util = new TreeUtil();
		List<Integer> checkedIds = null;
		List<User> userList = null;
		TreeNode node = null;
		try {
			userList = userService.findByBranch(tenantId, branchCode);
			checkedIds = userRoleService.findUserByRoleId(roleId);
			for (User user : userList) {
				node = new TreeNode();
				node.setId(user.getUserId().toString());
				node.setText(user.getUserName());
				if (checkedIds != null && checkedIds.contains(user.getUserId())) {
					node.setChecked(true);
				}
				util.addNode(node);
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
		SessionUser sessionUser = null;
		List<Permission> permissions = null;
		List<String> actionCodes = null;
		try {
			// 读取会话信息
			sessionUser = RedisCacheUtils.getUser(request);

			permissions = permissionCallService.findByUserAndBocode(sessionUser.getTenantId(), sessionUser.getUserId(), boCode);
			if (permissions != null && !permissions.isEmpty()) {
				actionCodes = new ArrayList<String>();
				for (Permission permission : permissions) {
					actionCodes.add(permission.getActionCode());
				}
			}
			resultMap.put("userId", sessionUser.getUserId());
			resultMap.put("userCode", sessionUser.getUserCode());
			resultMap.put("branchCode", sessionUser.getBranchCode());
			resultMap.put("actionCodes", actionCodes);
		} finally {
			sessionUser = null;
		}
		return resultMap;
	}

	private static String builderActionCode(String boCode, String actionCode) {
		return FIX_ACTION + boCode + "~" + actionCode;
	}
}
