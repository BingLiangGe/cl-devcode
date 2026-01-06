/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.venderapp;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.verdorapp.entity.VendorApp;

/**
 * 外部应用实体DAO
 *
 * @author Bill Xu
 *
 */
public interface IVendorDao extends IPaasMarker {

	public VendorApp getVendorAppByCode(String appCode);
}
