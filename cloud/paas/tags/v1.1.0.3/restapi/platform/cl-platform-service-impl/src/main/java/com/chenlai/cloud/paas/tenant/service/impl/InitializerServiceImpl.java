/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.service.impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.common.util.MD5Util;
import com.chenlai.cloud.paas.tenant.dao.IInitializerDao;
import com.chenlai.cloud.paas.tenant.entity.Tenant;
import com.chenlai.cloud.paas.tenant.service.IInitializerService;
import com.chenlai.cloud.paas.user.User;

/**
 * 租户数据初始化服务层实现类
 * 
 * @author Terry.Zhong
 *
 */
@Service("initializerService")
public class InitializerServiceImpl implements IInitializerService {

	/**
	 * 租户的网点编码
	 */
	private static final String BRANCH_CODE = "86";

	@Autowired
	private IInitializerDao initializerDao;

	@Override
	public void initData(Tenant tenant) {
		// 初始化网点数据
		this.initBranchData(tenant);

		// 初始化用户数据
		int userId = this.initUserData(tenant);

		// 初始化业务对象数据
		this.initObjectMetaData(tenant.getTenantId());

		// 初始化业务对象字段数据
		this.initFieldMetaData(tenant.getTenantId());

		// 初始化业务动作数据
		this.initBizActionData(tenant.getTenantId());

		// 初始化缓存配置数据
		this.initCacheConfigData(tenant.getTenantId());

		// 初始化租户的缓存配置变更记录数据
		this.initChangeVersionData(tenant.getTenantId());

		// 初始化租户的权限数据
		this.initAuthPermissionData(tenant.getTenantId(), String.valueOf(userId));

		// 初始化租户的角色数据
		Integer roleId = this.initAuthRoleData(tenant.getTenantId(), BRANCH_CODE, userId);

		// 初始化租户的用户角色数据
		this.initAuthUserRoleData(roleId, userId);

		// 初始化租户的业务场景配置数据
		this.initBizConfigData(tenant.getTenantId());

		// 初始化租户的报表模板主表数据
		this.initReportTemplateData(tenant.getTenantId());

		// 初始化租户的打印模板相关表的数据
		this.initReportTemplateTableData(tenant.getTenantId());

		// 初始化租户的报表子表的数据
		this.initReportUserDefinedFieldData(tenant.getTenantId());

		// 初始化租户的公司区域表数据
		this.initCompanyAreaData(tenant.getTenantId());

		// 初始化租户的问题件类型表数据
		this.initTroubleTypeData(tenant.getTenantId());
	}

	@Override
	public void initBranchData(Tenant tenant) {
		// 网点信息
		Branch branch = new Branch();
		branch.setTenantId(tenant.getTenantId());
		branch.setBranchCode(BRANCH_CODE);
		branch.setParentBranch(null);
		branch.setBranchName(tenant.getShortName());
		branch.setInnerCode(BRANCH_CODE);

		branch.setBranchType(1);
		branch.setIsSettlementCenter(1);
		branch.setSettlementCenter(BRANCH_CODE);
		branch.setLargeArea(null);
		branch.setProvince(null);

		branch.setArea(null);
		branch.setCity(null);
		branch.setDistrict(null);
		branch.setManageMode(1);
		branch.setStowageRights(2);

		branch.setCurrencyId(1);
		branch.setAddress(tenant.getAddress());
		branch.setChief(tenant.getLegalPerson());
		branch.setChiefTel(tenant.getOfficePhone());
		branch.setServiceTel(tenant.getOfficePhone());

		branch.setTransferPwd(null);
		branch.setIsFreightCollect(0);
		branch.setIsPaymentCollect(0);
		branch.setPaymentCollectLimit(0.0f);
		branch.setDispatchRange(null);

		branch.setRemark(null);
		branch.setIsEnabled(1);

		initializerDao.initBranchData(branch);
	}

	@Override
	public Integer initUserData(Tenant tenant) {
		// 格式化器
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMdd");
		String mmdd = simpleDateFormat.format(new Date());

		// 用户信息
		User user = new User();
		user.setTenantId(tenant.getTenantId());
		user.setBranchCode(BRANCH_CODE);
		user.setStaffId(null);
		user.setUserCode("admin");
		user.setIsAdmin(1);

		user.setUserName("admin");
		user.setPassword(MD5Util.md5("admin" + mmdd));
		user.setTel(tenant.getOfficePhone());
		user.setComputerMarkup(null);
		user.setComputerMarkupEnabled(0);

		user.setRemark(tenant.getRemark());
		user.setIsEnabled(1);

		initializerDao.initUserData(user);

		return user.getUserId();
	}

	@Override
	public void initObjectMetaData(Integer tenantId) {
		initializerDao.initObjectMetaData(tenantId);
	}

	@Override
	public void initFieldMetaData(Integer tenantId) {
		initializerDao.initFieldMetaData(tenantId);
	}

	@Override
	public void initBizActionData(Integer tenantId) {
		initializerDao.initBizActionData(tenantId);
	}

	@Override
	public void initCacheConfigData(Integer tenantId) {
		initializerDao.initCacheConfigData(tenantId);
	}

	@Override
	public void initChangeVersionData(Integer tenantId) {
		initializerDao.initChangeVersionData(tenantId);
	}

	@Override
	public void initAuthPermissionData(Integer tenantId, String owner) {
		initializerDao.initAuthPermissionData(tenantId, owner);
	}

	@Override
	public Integer initAuthRoleData(Integer tenantId, String branchCode, Integer userId) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("tenantId", tenantId);
		map.put("branchCode", branchCode);
		map.put("roleName", "管理员");
		map.put("remark", "管理员");
		map.put("state", "1");
		map.put("creator", userId);
		map.put("delFlag", "0");
		map.put("roleId", "0");

		initializerDao.initAuthRoleData(map);
		Integer roleId = Integer.parseInt(String.valueOf(map.get("roleId")));
		return roleId;
	}

	@Override
	public void initAuthUserRoleData(Integer roleId, Integer userId) {
		initializerDao.initAuthUserRoleData(roleId, userId);
	}

	@Override
	public void initBizConfigData(Integer tenantId) {
		initializerDao.initBizConfigData(tenantId);
	}

	@Override
	public void initReportTemplateData(Integer tenantId) {
		initializerDao.initReportTemplateData(tenantId);
	}

	@Override
	public void initReportTemplateTableData(Integer tenantId) {
		// 取得新租户的数据列表
		List<Map<String, Object>> values = initializerDao.findReportTemplateData(tenantId);
		if (values != null && values.size() > 0) {
			for (Map<String, Object> map : values) {
				Integer reportTemplateId = Integer.valueOf(String.valueOf(map.get("reportTemplateId")));
				String tempalteName = (String) map.get("tempalteName");

				initializerDao.initReportTemplateTableData(reportTemplateId, tempalteName);
			}
		}
	}

	@Override
	public void initReportUserDefinedFieldData(Integer tenantId) {
		// 取得新租户的数据列表
		List<Map<String, Object>> values = initializerDao.findReportTemplateData(tenantId);
		if (values != null && values.size() > 0) {
			for (Map<String, Object> map : values) {
				Integer reportTemplateId = Integer.valueOf(String.valueOf(map.get("reportTemplateId")));
				String tempalteName = (String) map.get("tempalteName");

				initializerDao.initReportUserDefinedFieldData(reportTemplateId, tempalteName);
			}
		}
	}

	@Override
	public void initCompanyAreaData(Integer tenantId) {
		initializerDao.initCompanyAreaData(tenantId);
	}

	@Override
	public void initTroubleTypeData(@Param(value = "tenantId") Integer tenantId) {
		initializerDao.initTroubleTypeData(tenantId);
	}
}
