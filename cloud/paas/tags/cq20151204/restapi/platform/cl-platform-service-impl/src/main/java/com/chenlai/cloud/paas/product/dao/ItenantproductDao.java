/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.product.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.product.entity.Product;
import com.chenlai.cloud.paas.product.entity.TenantProduct;

/**
 * 产品Dao
 *
 * @author swing.luo
 */
public interface ItenantproductDao extends IPaasMarker {

	/**
	 *
	 * 保存租户购买产品信息
	 * 
	 * @param tenantProductList 产品信息
	 * @return
	 */
	public void saveTenantProduct(TenantProduct tenantProduct);

	/**
	 *
	 * 根据租户id查询产品信息
	 *
	 * @return
	 */
	public List<TenantProduct> findByTenantId(Integer tenantId);

	/**
	 *
	 * 根据租户id查询产品信息(包括所有产品)
	 *
	 * @return
	 */
	public List<TenantProduct> findTenantProduct(Integer tenantId);

	/**
	 *
	 * 根据租户id,产品编号 查询产品信息
	 *
	 * @return
	 */
	public TenantProduct findBuyedProduct(@Param("tenantId") Integer tenantId, @Param("productCode") String productCode);

	/**
	 *
	 * 更新租户下产品的信息
	 *
	 * @return void
	 */
	public void updateTenantProduct(TenantProduct product);

	/**
	 *
	 * 根据租户ID 查找 租户下产品的信息(此方法用于 登陆)
	 *
	 * @return void
	 */
	public List<Product> findByUserTenantId(Integer tenantId);
}
