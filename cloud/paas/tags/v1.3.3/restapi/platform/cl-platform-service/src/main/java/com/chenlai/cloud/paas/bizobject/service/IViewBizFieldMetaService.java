/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.service;

import java.util.List;

import com.chenlai.cloud.paas.bizobject.entity.ViewBizFieldMeta;

/**
 * 表bo_bizfieldmeta的Service接口
 *
 * @auther Terry.Zhong
 */
public interface IViewBizFieldMetaService {
	/**
	 * 根据租户ID、业务对象编码查询字段信息
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return
	 */
	List<ViewBizFieldMeta> find(Integer tenantId, String boCode);
}
