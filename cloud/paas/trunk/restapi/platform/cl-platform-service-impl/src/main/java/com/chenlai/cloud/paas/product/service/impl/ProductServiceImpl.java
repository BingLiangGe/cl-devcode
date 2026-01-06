/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.product.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.product.dao.IProductDao;
import com.chenlai.cloud.paas.product.entity.Product;
import com.chenlai.cloud.paas.product.service.IProductService;

/**
 * 产品Service实现类
 * 
 * @author swing.luo
 */
@Service("productService")
public class ProductServiceImpl implements IProductService {

	@Autowired
	private IProductDao productDao;

	@Override
	public List<Product> findProduct(List<String> productCodes) {
		return productDao.findProduct(productCodes);
	}
}
