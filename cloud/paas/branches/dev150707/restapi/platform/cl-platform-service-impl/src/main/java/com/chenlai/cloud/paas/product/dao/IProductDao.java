/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.product.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.product.entity.Product;

/**
 * 产品Dao
 *
 * @author swing.luo
 */
public interface IProductDao extends IPaasMarker {

	/**
	 * 根据产品编码列表查询产品
	 *
	 * @param productCodes 产品编码列表
	 * @return
	 */
	public List<Product> findProduct(@Param(value = "productCodes") List<String> productCodes);
}
