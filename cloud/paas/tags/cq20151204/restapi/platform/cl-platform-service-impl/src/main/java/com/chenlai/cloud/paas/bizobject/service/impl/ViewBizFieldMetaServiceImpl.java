/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.dao.IViewBizFieldMetaDao;
import com.chenlai.cloud.paas.bizobject.entity.ViewBizFieldMeta;
import com.chenlai.cloud.paas.bizobject.service.IViewBizFieldMetaService;

/**
 * 表bo_bizfieldmeta的Service接口实现
 * 
 * @auther Terry.Zhong
 */
@Service("ViewBizFieldMetaService")
public class ViewBizFieldMetaServiceImpl implements IViewBizFieldMetaService {
	@Autowired
	private IViewBizFieldMetaDao viewBizFieldMetaDao;

	@Override
	public List<ViewBizFieldMeta> find(Integer tenantId, String boCode) {
		List<ViewBizFieldMeta> list = viewBizFieldMetaDao.findViewBizFieldMeta(tenantId, boCode);
		if ((list == null || list.size() == 0) && tenantId > 0) {
			list = viewBizFieldMetaDao.findViewBizFieldMeta(0, boCode);
		}

		return list;
	}
}