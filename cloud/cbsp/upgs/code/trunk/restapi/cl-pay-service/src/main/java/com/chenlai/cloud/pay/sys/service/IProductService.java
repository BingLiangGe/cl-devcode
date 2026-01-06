/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.sys.service;

/**
 * 产品服务
 * 
 * @author swing.luo
 */
public interface IProductService {

	/**
	 * 
	 * 获取产品密钥
	 *
	 * @param productCode
	 * @return
	 */
	public String getProductKey(String productCode);
}
