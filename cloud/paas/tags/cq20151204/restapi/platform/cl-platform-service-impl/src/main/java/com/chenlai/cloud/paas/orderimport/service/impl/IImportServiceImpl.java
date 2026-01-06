/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.orderimport.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.orderimport.IImportService;
import com.chenlai.cloud.paas.orderimport.dao.IImportDao;

/**
 * 导入功能接口实现类
 * 
 * @author infi.wang 2015-10-28
 */
@Service("ImportService")
public class IImportServiceImpl implements IImportService {

	@Autowired
	private IImportDao importDao;

	@Override
	public List<IDynamicEntity> findImportTemplate(Integer tenantId, Integer importId) {
		return importDao.findImportTemplate(tenantId, importId);
	}

	@Override
	public List<IDynamicEntity> findBizfieldMetaList(Map<String, Object> params) {
		List<IDynamicEntity> list = importDao.findBizfieldMetaList(params);
		if (list == null || list.isEmpty()) {
			params.put("tenantId", 0);
			list = importDao.findBizfieldMetaList(params);
		}

		return list;
	}

	@Override
	public List<String> findValidataFieldList(Integer tenantId, String boCode) {
		List<String> list = importDao.findValidataFieldList(tenantId, boCode);
		if ((list == null || list.isEmpty()) && tenantId > 0) {
			list = importDao.findValidataFieldList(0, boCode);
		}

		return list;
	}

	@Override
	public Map<String, String> findTableInfo(Map<String, Object> params) {
		Map<String, String> map = importDao.findTableInfo(params);
		if (map == null || map.isEmpty()) {
			params.put("tenantId", 0);
			map = importDao.findTableInfo(params);
		}

		return map;
	}

	@Override
	public Integer findImportId(Integer tenantId, String boCode, String addfield0, String addfield1, String addfield2) {
		return importDao.findImportId(tenantId, boCode, addfield0, addfield1, addfield2);
	}

}
