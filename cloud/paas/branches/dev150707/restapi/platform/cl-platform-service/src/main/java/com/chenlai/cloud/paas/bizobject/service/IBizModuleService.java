/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.service;

import java.util.List;

import com.chenlai.cloud.paas.bizobject.entity.BizModule;

/**
 * 模块Service接口
 *
 * @auther Terry.Zhong
 */
public interface IBizModuleService {

	/**
	 * 根据产品编码查询满足条件的列表
	 *
	 * @param productCodes 产品代码列表
	 * @return
	 */
	List<BizModule> find(List<String> productCodes);
}
