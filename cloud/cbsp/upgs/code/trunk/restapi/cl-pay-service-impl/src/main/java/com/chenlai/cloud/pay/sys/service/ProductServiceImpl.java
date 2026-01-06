/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.sys.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.pay.sys.dao.IProductDao;

/**
 * 产品服务
 * 
 * @author swing.luo
 */
@Service("productService")
public class ProductServiceImpl implements IProductService {

	@Autowired
	private IProductDao productDao;

	@Override
	public String getProductKey(String productCode) {
		return productDao.getProductKey(productCode);
	}

}
