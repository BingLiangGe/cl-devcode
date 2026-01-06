/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.tenant.dao.ITenantDao;
import com.chenlai.cloud.paas.tenant.entity.Tenant;
import com.chenlai.cloud.paas.tenant.service.IInitializerService;
import com.chenlai.cloud.paas.tenant.service.ITenantService;

/**
 * 公司 SERVICE实现类
 * 
 * @author Lance.Lin
 *
 */
@Service("TenantService")
public class TenantServiceImpl implements ITenantService {

	@Autowired
	private ITenantDao tenantDao;

	@Autowired
	private IInitializerService initializerService;

	@Override
	public boolean save(List<Tenant> tenantList, String productCode) throws CLException {
		// 入库的数据
		if (tenantList == null || tenantList.size() == 0) {
			return false;
		}

		// 拆分需要新增、更新及删除的数据
		List<Tenant> insertList = new ArrayList<Tenant>();
		List<Tenant> updateList = new ArrayList<Tenant>();
		List<Tenant> deleteList = new ArrayList<Tenant>();
		for (Tenant tenant : tenantList) {
			if (tenant.inserted()) {
				insertList.add(tenant);
			} else if (tenant.updated()) {
				updateList.add(tenant);
			} else if (tenant.deleted()) {
				deleteList.add(tenant);
			}
		}

		// 调用新增方法
		for (Tenant info : insertList) {
			insert(info, productCode);
		}

		// 调用更新方法
		for (Tenant info : updateList) {
			update(info);
		}

		// 调用删除方法
		for (Tenant info : deleteList) {
			delete(info.getTenantId());
		}

		return true;
	}

	@Override
	public boolean insert(Tenant tenant, String productCode) throws CLException {
		// 判断信息是否重复
		int count = tenantDao.findTenantCount(-1, tenant.getTenantCode(), tenant.getTenantShortCode(), tenant.getTenantName(), tenant.getShortName());
		if (count > 0) {
			throw new CLException("p1023", MessageHelper.getMessage("p1023"));
		}

		// 保存租户信息
		boolean result = tenantDao.insert(tenant);
		if (result) {
			// 初始化租户数据
			initializerService.initData(tenant, productCode);
		}

		return result;
	}

	@Override
	public boolean update(Tenant tenant) throws CLException {
		// 判断信息是否重复
		int count = tenantDao.findTenantCount(tenant.getTenantId(), tenant.getTenantCode(), tenant.getTenantShortCode(), tenant.getTenantName(),
				tenant.getShortName());
		if (count > 0) {
			throw new CLException("p1023", MessageHelper.getMessage("p1023"));
		}

		return tenantDao.update(tenant);
	}

	@Override
	public List<Tenant> findByTenant(Tenant tenant) {
		return tenantDao.findByTenant(tenant);
	}

	@Override
	public boolean delete(Integer tenantId) {
		return tenantDao.delete(tenantId);
	}

	@Override
	public boolean updateTenantLogoById(Tenant tenant) {
		return tenantDao.updateTenantLogoById(tenant);
	}

	@Override
	public boolean exists(Integer tenantId, String tenantCode, String tenantShortCode, String tenantName, String tenantShortName) {
		int count = tenantDao.findTenantCount(tenantId, tenantCode, tenantShortCode, tenantName, tenantShortName);
		return count == 0 ? false : true;
	}

	@Override
	public Tenant findByCode(String tenantCode) {
		return tenantDao.findByCode(tenantCode);
	}

	@Override
	public Tenant findByTenantShortCode(String tenantShortCode) {
		return tenantDao.findByTenantShortCode(tenantShortCode);
	}

	@Override
	public Tenant findById(Integer tenantId) {
		return tenantDao.findById(tenantId);
	}
}
