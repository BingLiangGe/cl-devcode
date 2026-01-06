/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ui;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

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
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.product.entity.Product;
import com.chenlai.cloud.paas.product.service.IProductService;
import com.chenlai.cloud.paas.util.TreeNode;
import com.chenlai.cloud.paas.util.TreeUtil;

/**
 * 业务对象以及动作查询Controller
 * 
 * @author swing.luo
 */
@RestController
@RequestMapping("/bizview")
public class BizViewController {

	@Autowired
	private IBizModuleService bizModuleService;

	@Autowired
	private IBizObjectMetaService bizObjectMetaService;

	@Autowired
	private IBizActionService bizActionService;

	@Autowired
	private IProductService productService;

	private static String FIX_PRODUCT = "P-";

	private static String FIX_MODULE = "M-";

	/**
	 * 
	 * 获取业务对象的树形
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/getbiztree", method = RequestMethod.POST)
	public Map<String, Object> getBizTree(HttpServletRequest request) {
		TreeUtil util = new TreeUtil();
		Map<String, Object> resultMap = new HashMap<String, Object>();

		// 从会话中读取登录信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Integer tenantId = sessionUser.getTenantId();

		List<BizModule> moduleList = null;
		List<BizObjectMeta> objectList = null;
		TreeNode node = null;
		List<TreeNode> nodeList = null;
		List<Product> productList = null;
		try {
			// 模块list
			moduleList = bizModuleService.find(tenantId);
			// 业务对象list
			BizObjectMeta queryParam = new BizObjectMeta();
			queryParam.setTenantId(tenantId);
			objectList = bizObjectMetaService.find(queryParam);

			// 查询产品
			productList = productService.findAll();
			// 遍历业务对象
			for (BizObjectMeta o : objectList) {
				String id = o.getBoCode();
				String text = o.getBoName();
				String pid = FIX_MODULE + o.getModuleId();
				node = new TreeNode(id, text, pid);
				node.setLast(true);
				util.addNode(node);
			}
			// 遍历业务模块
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
			// TMS节点
			nodeList = util.buildCleanTree();
			resultMap.put("status", 1);
			resultMap.put("nodeList", nodeList);
		} catch (Exception e) {
			resultMap.put("status", 0);
			resultMap.put("error", "系统异常");
		} finally {
			moduleList = null;
			objectList = null;
			node = null;
			util.release();
		}
		return resultMap;
	}

	/**
	 * 根据业务编号获取业务动作列表
	 * 
	 *
	 * @param boCode
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/getactionitems", method = RequestMethod.POST)
	public Map<String, Object> getActionItems(String boCode, HttpServletRequest request) {
		Map<String, Object> resultMap = new HashMap<String, Object>();

		// 从会话中读取登录信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Integer tenantId = sessionUser.getTenantId();

		List<BizAction> actionList = null;
		try {
			// 模块list
			actionList = bizActionService.findByBoCode(tenantId, boCode);
			resultMap.put("status", 1);
			resultMap.put("items", actionList);
		} catch (Exception e) {
			resultMap.put("status", 0);
			resultMap.put("error", "系统异常");
		} finally {
			actionList = null;
		}
		return resultMap;
	}
}
