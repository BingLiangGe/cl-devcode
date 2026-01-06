/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.versionmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.boss.versionmanagement.dao.IVersionManagementDao;
import com.chenlai.cloud.boss.versionmanagement.entity.VersionManagement;
import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 版本管理实现类
 * 
 * @author abin.ge
 */

@SuppressWarnings("unused")
@Service("versionManagementService")
public class VersionManagementServiceImpl implements IVersionManagementService {

	@Autowired
	private IVersionManagementDao versionManagementDao;

	@Override
	public void add(VersionManagement versionManagement) {
		versionManagementDao.save(versionManagement);
	}

	/**
	 * 
	 * 判断版本号是否重复
	 *
	 * @param versionManagement
	 */
	private void findExist(VersionManagement versionManagement) {
		List<VersionManagement> findList = versionManagementDao.findByVersionNo(versionManagement);
		if (findList != null && findList.size() > 0) {
			throw new CLException("b20003");
		}
	}

	@Override
	public void save(Integer tenantId, List<VersionManagement> entryies) {
		try {
			List<VersionManagement> insertList = ChangedEntitySplitter.getInsertedEntity(entryies);
			List<VersionManagement> deleteList = ChangedEntitySplitter.getDeletedEntity(entryies);
			List<VersionManagement> updateList = ChangedEntitySplitter.getUpdatedEntity(entryies);

			if (insertList != null && insertList.size() > 0) {
				for (VersionManagement versionManagement : insertList) {
					versionManagement.setTenantId(tenantId);
					findExist(versionManagement);
					this.add(versionManagement);
				}
			}

			if (deleteList != null && deleteList.size() > 0) {
				for (VersionManagement versionManagement : deleteList) {
					this.delete(tenantId, versionManagement.getVersionId());
				}
			}

			if (updateList != null && updateList.size() > 0) {
				for (VersionManagement versionManagement : updateList) {
					versionManagement.setTenantId(tenantId);
					findExist(versionManagement);
					this.update(versionManagement);
				}
			}

		} catch (CLException e) {
			throw new CLException(e.getCode());
		}
	}

	@Override
	public void update(VersionManagement versionManagement) {
		versionManagementDao.update(versionManagement);
	}

	@Override
	public void delete(Integer TenatId, Integer versionid) {
		versionManagementDao.delete(TenatId, versionid);
	}

	@Override
	public List<VersionManagement> find(VersionManagement versionManagement) {
		return versionManagementDao.find(versionManagement);
	}
}
