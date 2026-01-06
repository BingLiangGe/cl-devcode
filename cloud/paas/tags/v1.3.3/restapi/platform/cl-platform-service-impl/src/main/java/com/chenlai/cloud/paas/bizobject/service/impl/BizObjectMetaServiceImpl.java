/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.dao.IBizObjectMetaDao;
import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizObjectMetaService;

/**
 * Meta表单Service接口实现
 *
 * @auther Terry.Zhong
 */
@Service("bizObjectMetaService")
public class BizObjectMetaServiceImpl implements IBizObjectMetaService {

	@Autowired
	private IBizObjectMetaDao bizObjectMetaDao;

	@Override
	public boolean insert(BizObjectMeta bizObjectMeta) {
		int count = bizObjectMetaDao.insertBizObjectMeta(bizObjectMeta);
		return count == 0 ? false : true;
	}

	@Override
	public boolean update(BizObjectMeta bizObjectMeta) {
		int count = bizObjectMetaDao.updateBizObjectMeta(bizObjectMeta);
		return count == 0 ? false : true;
	}

	@Override
	public boolean save(List<BizObjectMeta> list) {
		if (list == null || list.size() == 0) {
			return false;
		}

		List<BizObjectMeta> insertList = new ArrayList<BizObjectMeta>();
		List<BizObjectMeta> updateList = new ArrayList<BizObjectMeta>();
		List<BizObjectMeta> deleteList = new ArrayList<BizObjectMeta>();
		for (BizObjectMeta info : list) {
			if (info.inserted()) {
				insertList.add(info);
			} else if (info.updated()) {
				updateList.add(info);
			} else if (info.deleted()) {
				deleteList.add(info);
			}
		}

		// 删除
		for (BizObjectMeta info : deleteList) {
			delete(info.getTenantId(), info.getBoCode());
		}

		// 更新
		for (BizObjectMeta info : updateList) {
			update(info);
		}

		// 新增
		for (BizObjectMeta info : insertList) {
			if (!exists(info.getTenantId(), info.getBoCode())) {
				insert(info);
			}
		}

		return true;
	}

	@Override
	public boolean exists(Integer tenantId, String boCode) {
		int count = bizObjectMetaDao.findBizObjectMetaCount(tenantId, boCode);
		return count == 0 ? false : true;
	}

	@Override
	public boolean delete(Integer tenantId, String boCode) {
		int count = bizObjectMetaDao.deleteBizObjectMeta(tenantId, boCode);
		return count == 0 ? false : true;
	}

	@Override
	public BizObjectMeta find(Integer tenantId, String boCode) {
		return bizObjectMetaDao.findBizObjectMetaByKey(tenantId, boCode);
	}

	@Override
	public List<BizObjectMeta> find(BizObjectMeta bizObjectMeta) {
		return bizObjectMetaDao.findBizObjectMeta(bizObjectMeta);
	}
}
