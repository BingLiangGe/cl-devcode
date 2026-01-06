/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.dao.IBizFieldMetaDao;
import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizFieldMetaService;

/**
 * Meta字段属性Service接口实现
 * 
 * @auther Terry.Zhong
 */
@Service("BizFieldMetaService")
public class BizFieldMetaServiceImpl implements IBizFieldMetaService {
	@Autowired
	private IBizFieldMetaDao bizFieldMetaDao;

	@Override
	public boolean insert(BizFieldMeta bizFieldMeta) {
		int count = bizFieldMetaDao.insertBizFieldMeta(bizFieldMeta);
		return count == 0 ? false : true;
	}

	@Override
	public boolean update(BizFieldMeta bizFieldMeta) {
		int count = bizFieldMetaDao.updateBizFieldMeta(bizFieldMeta);
		return count == 0 ? false : true;
	}

	@Override
	public boolean save(List<BizFieldMeta> list) {
		if (list == null || list.size() == 0) {
			return false;
		}

		List<BizFieldMeta> insertList = new ArrayList<BizFieldMeta>();
		List<BizFieldMeta> updateList = new ArrayList<BizFieldMeta>();
		List<BizFieldMeta> deleteList = new ArrayList<BizFieldMeta>();
		for (BizFieldMeta info : list) {
			if (info.inserted()) {
				insertList.add(info);
			} else if (info.updated()) {
				updateList.add(info);
			} else if (info.deleted()) {
				deleteList.add(info);
			}
		}

		// 删除
		for (BizFieldMeta info : deleteList) {
			delete(info.getTenantId(), info.getBoCode(), info.getFieldCode(), info.getFieldType());
		}

		// 更新
		for (BizFieldMeta info : updateList) {
			update(info);
		}

		// 新增
		for (BizFieldMeta info : insertList) {
			if (!exists(info.getTenantId(), info.getBoCode(), info.getFieldCode(), info.getFieldType())) {
				insert(info);
			}
		}

		return true;
	}

	@Override
	public boolean exists(Integer tenantId, String boCode, String fieldCode, Integer fieldType) {
		int count = bizFieldMetaDao.findBizFieldMetaCount(tenantId, boCode, fieldCode, fieldType);
		return count == 0 ? false : true;
	}

	@Override
	public List<BizFieldMeta> find(Integer tenantId, String boCode, Integer fieldType) {
		return bizFieldMetaDao.findBizFieldMeta(tenantId, boCode, fieldType);
	}

	@Override
	public List<BizFieldMeta> find(Integer tenantId, String boCode, Integer fieldType, String productCode) {
		return bizFieldMetaDao.findBizFieldMetaByProductCode(tenantId, boCode, fieldType, productCode);
	}

	@Override
	public List<BizFieldMeta> findByLookupSource(Integer tenantId, String boCode) {
		return bizFieldMetaDao.findByLookupSource(tenantId, boCode);
	}

	@Override
	public BizFieldMeta find(Integer tenantId, String boCode, String fieldCode, Integer fieldType) {
		return bizFieldMetaDao.findBizFieldMetaByKey(tenantId, boCode, fieldCode, fieldType);
	}

	@Override
	public boolean delete(Integer tenantId, String boCode, String fieldCode, Integer fieldType) {
		int count = bizFieldMetaDao.deleteBizFieldMeta(tenantId, boCode, fieldCode, fieldType);
		return count == 0 ? false : true;
	}
}
