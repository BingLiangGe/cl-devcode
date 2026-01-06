/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.product.dao;

import java.util.List;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.product.entity.Product;

/**
 * 产品Dao
 *
 * @author swing.luo
 */
public interface IProductDao extends IPaasMarker {
	/**
	 *
	 * 查询所有产品信息
	 *
	 * @return
	 */
	public List<Product> findAll();
}
