/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.product.service;

import java.util.List;

import com.chenlai.cloud.paas.product.entity.Product;
import com.chenlai.cloud.paas.product.entity.TenantProduct;

/**
 * 产品Service
 *
 * @author swing.luo
 */
public interface ITenantProductService {

	// /**
	// *
	// * 查询所有产品信息
	// *
	// * @return
	// */
	// public List<Product> findAll();

	/**
	 *
	 * 保存租户购买产品信息
	 *
	 * @return
	 */
	public boolean saveTenantProduct(List<TenantProduct> tenantProductList);

	/**
	 *
	 * 根据租户id查询产品信息
	 *
	 * @return
	 */
	public List<TenantProduct> findByTenantId(Integer tenantId);

	/**
	 *
	 * 根据租户id查询租户购买 产品信息（此方法用于登陆验证）
	 * 
	 * @param tenantId
	 * @param nowloginTime
	 * @return List<Product> 产品列表
	 */
	public List<Product> findByUserTenantId(Integer tenantId);

}
