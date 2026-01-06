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
import com.chenlai.cloud.paas.product.dao.ItenantproductDao;
import com.chenlai.cloud.paas.product.entity.TenantProduct;
import com.chenlai.cloud.paas.tenant.dao.ITenantDao;
import com.chenlai.cloud.paas.tenant.entity.CustomTenantAndUser;
import com.chenlai.cloud.paas.tenant.entity.Tenant;
import com.chenlai.cloud.paas.tenant.service.IInitializerService;
import com.chenlai.cloud.paas.tenant.service.ITenantService;
import com.chenlai.cloud.paas.user.IUserService;
import com.chenlai.cloud.paas.user.User;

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
	private ItenantproductDao tenantproductDao;

	@Autowired
	private IInitializerService initializerService;

	@Autowired
	private IUserService userService;

	@Override
	public boolean save(List<Tenant> tenantList) throws CLException {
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
			insert(info);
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
	public boolean insert(Tenant tenant) throws CLException {
		// 判断信息是否重复
		int count = tenantDao.findTenantCount(-1, tenant.getTenantCode(), tenant.getTenantShortCode(), tenant.getTenantName(), tenant.getShortName());
		if (count > 0) {
			throw new CLException("p1023", MessageHelper.getMessage("p1023"));
		}

		// 保存租户信息
		boolean result = false;
		tenantDao.insert(tenant);

		// 初始化租户系统数据
		Integer userId = initializerService.initData(tenant);

		if (tenant.getTenantId() != null) {

			Integer tenantId = tenant.getTenantId();

			// 当用户购买了 产品时，插入产品数据
			List<TenantProduct> tenantProductList = tenant.getTenantProductList();
			for (TenantProduct tenantProduct : tenantProductList) {
				Integer state = tenantProduct.getState();
				if (state != null && state == 1 && userId != null) {

					tenantProduct.setTenantId(tenantId);
					String productCode = tenantProduct.getProductCode();
					tenantproductDao.saveTenantProduct(tenantProduct);

					// 初始化租户产品数据
					initializerService.initData(tenant, productCode, userId);

				}
				result = true;
			}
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
		boolean updateIsOk = tenantDao.update(tenant);

		if (updateIsOk) {
			List<TenantProduct> tenantProductList = tenant.getTenantProductList();
			if (tenantProductList != null) {

				for (TenantProduct product : tenantProductList) {

					product.setTenantId(tenant.getTenantId());
					// 先查找此产品是否购买过
					TenantProduct tenantProduct = tenantproductDao.findBuyedProduct(product.getTenantId(), product.getProductCode());
					if (tenantProduct != null && product.getRs().contains("u")) {

						// 如果产品存在 则更新
						tenantproductDao.updateTenantProduct(product);
					}
					Integer state = product.getState();
					if (tenantProduct == null && state != null && state == 1) {
						// 如果产品不存在 则 插入新记录
						tenantproductDao.saveTenantProduct(product);

						// 查找该租户下的 超级管理员 用户
						String userCode = "admin";
						User user = userService.findByUserCode(product.getTenantId(), userCode);
						if (user.getUserId() != null) {
							// 初始化租户产品数据
							initializerService.initData(tenant, product.getProductCode(), user.getUserId());
						}
					}

				}
			}
		}
		return true;
	}

	@Override
	public List<Tenant> findByTenant(Tenant tenant) {
		List<Tenant> tenantList = tenantDao.findByTenant(tenant);
		for (Tenant tenan : tenantList) {
			Integer tenantId = tenan.getTenantId();

			// 根据租户ID查找租户下购买的 产品信息
			List<TenantProduct> tenantProductList = tenantproductDao.findTenantProduct(tenantId);
			// 过滤产品,暂开放 "TBMS" 和 "DBMS"
			List<TenantProduct> productList = new ArrayList<TenantProduct>();
			for (TenantProduct product : tenantProductList) {
				if (product.getProductCode().equals("TMS") || product.getProductCode().equals("DBMS")) {
					productList.add(product);
				}
			}

			tenan.setTenantProductList(productList);
		}
		return tenantList;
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

	@Override
	public List<CustomTenantAndUser> findUserByTenant(List<Integer> receiverIds) {
		return tenantDao.findUserByTenant(receiverIds);
	}

	@Override
	public List<CustomTenantAndUser> findAdminByTenant(List<Integer> receiverIds) {
		return tenantDao.findAdminByTenant(receiverIds);
	}
}
