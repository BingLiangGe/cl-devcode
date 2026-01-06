/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.product.service;

import java.util.List;

import com.chenlai.cloud.paas.product.entity.Product;

/**
 * 产品Service
 *
 * @author swing.luo
 */
public interface IProductService {
	/**
	 * 根据产品编码列表查询产品
	 *
	 * @param productCodes 产品编码列表
	 * @return
	 */
	public List<Product> findProduct(List<String> productCodes);

}
