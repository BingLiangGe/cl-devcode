/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.product;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.authentication.annotation.DisableAuth;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.product.entity.Product;
import com.chenlai.cloud.paas.product.service.IProductService;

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
		Map<String, Object> resultMap = new HashMap<String, Object>();
		List<Product> products = null;
		products = productService.findAll();
		if (products == null || products.isEmpty()) {
			throw new CLException("product-1000");
		}
		resultMap.put("products", products);
		return resultMap;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Product> query() {
		// 查询对象
		List<Product> products = productService.findAll();

		StaticExchangeEntity<Product> datas = new StaticExchangeEntity<Product>();
		datas.setMain(products);

		return datas;
	}
}
