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
			this.delete(info.getTenantId(), info.getBoCode());
		}

		// 更新
		for (BizObjectMeta info : updateList) {
			this.update(info);
		}

		// 新增
		for (BizObjectMeta info : insertList) {
			if (!this.exists(info.getTenantId(), info.getBoCode())) {
				this.insert(info);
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
		BizObjectMeta bizObjectMeta = bizObjectMetaDao.findBizObjectMetaByKey(tenantId, boCode);
		if (bizObjectMeta == null && tenantId > 0) {
			bizObjectMeta = bizObjectMetaDao.findBizObjectMetaByKey(0, boCode);
			if (bizObjectMeta != null) {
				bizObjectMeta.setTenantId(tenantId);
			}
		}

		return bizObjectMeta;
	}

	@Override
	public List<BizObjectMeta> find(BizObjectMeta bizObjectMeta) {
		List<BizObjectMeta> list = bizObjectMetaDao.findBizObjectMeta(bizObjectMeta);
		if ((list == null || list.size() == 0) && bizObjectMeta.getTenantId() > 0) {
			// 原先的租户ID
			Integer tenantId = bizObjectMeta.getTenantId();
			bizObjectMeta.setTenantId(0);
			list = bizObjectMetaDao.findBizObjectMeta(bizObjectMeta);
			if (list != null && list.size() > 0) {
				for (BizObjectMeta meta : list) {
					meta.setTenantId(tenantId);
				}
			}
		}

		return list;
	}
}
