/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.bizobject.entity.BizModule;

/**
 * 模块DAO接口
 *
 * @auther Terry.Zhong
 */
public interface IBizModuleDao extends IPaasMarker {

	/**
	 * 根据产品编码查询满足条件的列表
	 *
	 * @param productCode 产品代码
	 * @return
	 */
	public List<BizModule> findBizModule(@Param(value = "productCode") String productCode);
}
