/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.product;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.authentication.annotation.DisableAuth;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.product.entity.Product;
import com.chenlai.cloud.paas.product.entity.TenantProduct;
import com.chenlai.cloud.paas.product.service.IProductService;
import com.chenlai.cloud.paas.product.service.ITenantProductService;
import com.chenlai.cloud.paas.solution.service.ISolutionService;

/**
 * 产品controller
 *
 * @author swing.luo
 */
@RestController
@RequestMapping(value = "/product")
public class ProductController {

	@Autowired
	private IProductService productService;

	@Autowired
	private ITenantProductService tenantProductService;

	@Autowired
	private ISolutionService solutionService;

	/**
	 *
	 * 根据用户查询所属产品
	 *
	 * @param tenantCode
	 * @param userCode
	 * @return
	 */
	@DisableAuth
	@RequestMapping(value = "/findbyuser"/* , method = RequestMethod.POST */)
	public Map<String, Object> findbyuser(String tenantCode, String userCode) {
		if (StringUtils.isBlank(tenantCode)) {
			throw new CLException("product-1001");
		}
		if (StringUtils.isBlank(userCode)) {
			throw new CLException("product-1002");
		}

		// 从会话中读取登录信息
		UserSession userSession = UserSessionContext.getSessionContext();

		// 查询产品信息
		List<Product> products = productService.findProduct(userSession.getProductCodes());
		if (products == null || products.isEmpty()) {
			throw new CLException("product-1000");
		}

		// 结果集
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("products", products);

		return resultMap;
	}

	/**
	 *
	 * 根据租户id查询所属产品
	 *
	 * @param tenantId
	 * @return
	 */
	@RequestMapping(value = "/findByTenantId", method = RequestMethod.POST)
	public StaticExchangeEntity<TenantProduct> findByTenantId(@RequestBody StaticExchangeEntity<TenantProduct> condition) {
		StaticExchangeEntity<TenantProduct> result = new StaticExchangeEntity<TenantProduct>();
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> criteria = condition.getSimpleCriteria();
			Integer tenantId = (Integer) criteria.get("tenantId");
			if (tenantId == null) {
				throw new CLException("product-1001");
			}
			List<TenantProduct> tenantProducts = tenantProductService.findByTenantId(tenantId);
			result.setMain(tenantProducts);
		}
		return result;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Product> query(@RequestBody StaticExchangeEntity<Product> condition) {
		// 从会话中读取登录信息
		UserSession userSession = UserSessionContext.getSessionContext();

		// 查询参数
		Map<String, Object> criteria = condition.getSimpleCriteria();
		Integer tenantId = null;
		if (criteria != null && !criteria.isEmpty()) {
			tenantId = (Integer) criteria.get("tenantId");
		}
		if (tenantId == null) {
			tenantId = userSession.getTenantId();
		}

		// 查询产品编码列表
		List<String> productCodes = solutionService.findProduct(tenantId);
		if (productCodes == null || productCodes.isEmpty()) {
			return condition;
		}

		// 查询产品信息
		List<Product> products = productService.findProduct(productCodes);
		condition.setMain(products);

		return condition;
	}
}
