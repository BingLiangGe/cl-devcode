/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.sys.dao;

import com.chenlai.cloud.pay.IPayMarker;

/**
 * 产品信息Dao
 * 
 * @author swing.luo
 */
public interface IProductDao extends IPayMarker {
	/**
	 * 
	 * 获取产品密钥
	 *
	 * @param productCode
	 * @return
	 */
	public String getProductKey(String productCode);
}
