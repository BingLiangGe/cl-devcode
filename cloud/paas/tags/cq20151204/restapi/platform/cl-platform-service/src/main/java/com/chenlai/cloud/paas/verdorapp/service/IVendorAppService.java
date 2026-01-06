/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.verdorapp.service;

import com.chenlai.cloud.paas.verdorapp.entity.VendorApp;

/**
 * 外部应用service接口类
 *
 * @author Bill Xu
 *
 */
public interface IVendorAppService {

	// @@check 注释不规范或缺失（类或者方法） - Tony
	// 通过主键来查询
	public VendorApp getVendorAppByCode(String appCode);
}
