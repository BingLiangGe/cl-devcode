/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.venderapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.verdorapp.entity.VendorApp;
import com.chenlai.cloud.paas.verdorapp.service.IVendorAppService;

/**
 * 外部应用service接口实现类
 * 
 * @author Bill Xu
 *
 */
@Service
public class IVendorAppServiceImpl implements IVendorAppService {
	
	
	@Autowired
	private IVendorDao vendorDao;
	
	/**
	 * 查询vendor实体类
	 * @param appCode
	 * @return vendorApp
	 */
	public VendorApp getVendorAppByCode(String appCode) {
		return vendorDao.getVendorAppByCode(appCode);
	}

}
