/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.bizobject.entity.ViewBizFieldMeta;

/**
 * 表bo_bizfieldmeta的DAO接口
 *
 * @auther Terry.Zhong
 */
public interface IViewBizFieldMetaDao extends IPaasMarker {
	/**
	 * 根据租户ID、业务对象编码查询所有的字段列表
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return
	 */
	public List<ViewBizFieldMeta> findViewBizFieldMeta(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode);
}
