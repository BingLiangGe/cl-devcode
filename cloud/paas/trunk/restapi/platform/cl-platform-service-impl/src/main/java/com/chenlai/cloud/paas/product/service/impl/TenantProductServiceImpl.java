/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.product.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.product.dao.ItenantproductDao;
import com.chenlai.cloud.paas.product.entity.Product;
import com.chenlai.cloud.paas.product.entity.TenantProduct;
import com.chenlai.cloud.paas.product.service.ITenantProductService;

/**
 * 产品Service实现类
 * 
 * @author swing.luo
 */
@Service("tenantProductService")
public class TenantProductServiceImpl implements ITenantProductService {

	@Autowired
	private ItenantproductDao tenantproductDao;

	@Override
	public boolean saveTenantProduct(List<TenantProduct> tenantProductList) {

		for (TenantProduct tenantProduct : tenantProductList) {
			tenantproductDao.saveTenantProduct(tenantProduct);
		}
		return true;
	}

	@Override
	public List<TenantProduct> findByTenantId(Integer tenantId) {
		return tenantproductDao.findByTenantId(tenantId);
	}

	@Override
	public List<Product> findByUserTenantId(Integer tenantId) {

		return tenantproductDao.findByUserTenantId(tenantId);
	}

}
