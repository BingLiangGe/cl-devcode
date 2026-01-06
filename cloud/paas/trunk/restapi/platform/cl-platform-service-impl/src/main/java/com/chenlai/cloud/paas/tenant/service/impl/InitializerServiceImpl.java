/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.service.impl;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.util.MD5Util;
import com.chenlai.cloud.paas.department.Department;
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

	/**
	 * 参考的租户ID值
	 */
	private static final int TENANT_ZERO = 0;

	/**
	 * 车辆供应商
	 */
	private static final String PUB_VEHICLESUPPLIER = "pub_vehiclesupplier";

	/**
	 * 费用类型
	 */
	private static final String PUB_FEE = "pub_fee";

	/**
	 * 货物类型
	 */
	private static final String PUB_GOODSTYPE = "pub_goodstype";

	/**
	 * 车辆类型
	 */
	private static final String PUB_VEHICLETYPE = "pub_vehicletype";

	/**
	 * 包装类型
	 */
	private static final String PUB_PACKAGETYPE = "pub_packagetype";

	/**
	 * 收货方式
	 */
	private static final String PUB_PICKUPMETHOD = "pub_pickupmethod";

	/**
	 * 租户参数配置表
	 */
	private static final String PUB_TENANTSETTING = "pub_tenantsetting";

	@Autowired
	private IInitializerDao initializerDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public int initData(Tenant tenant) {
		// 初始化网点数据
		this.initBranchData(tenant);

		// 初始化用户数据
		Integer userId = this.initUserData(tenant);

		// 初始化租户的角色数据
		Integer roleId = this.initAuthRoleData(tenant.getTenantId(), BRANCH_CODE, userId);

		// 初始化租户的用户角色数据
		this.initAuthUserRoleData(roleId, userId);
		
		// 默认初始化租户的PAAS产品数据
		this.initData(tenant, "PAAS", userId);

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

		// 初始化租户的币种表数据
		this.initCurrencyData(tenant.getTenantId());

		// 初始化租户的部门表数据
		Integer deptId = this.initDepartmentData(tenant.getTenantId());

		// 初始化租户的职位表数据
		this.initPositionData(tenant.getTenantId(), deptId);

		// 初始化租户的员工类型表数据
		this.initStaffTypeData(tenant.getTenantId());

		// 初始化租户的客户类型表数据
		this.initCustomerTypeData(tenant.getTenantId());

		// 初始化租户的送货方式表数据
		this.initShippingMethodData(tenant.getTenantId());

		// 初始化租户的运输类型表数据
		this.initTransportTypeData(tenant.getTenantId());

		// 初始化租户的参数配置表数据
		this.initTenantSettingData(tenant.getTenantId());

		return userId;

	}

	@Override
	public void initData(Tenant tenant, String productCode, Integer userId) {

		// 初始化业务对象数据
		this.initObjectMetaData(tenant.getTenantId(), productCode);

		// 初始化业务对象字段数据
		this.initFieldMetaData(tenant.getTenantId(), productCode);

		// 初始化租户的缓存配置变更记录数据
		this.initChangeVersionData(tenant.getTenantId(), productCode);

		// 初始化租户的权限数据
		this.initAuthPermissionData(tenant.getTenantId(), String.valueOf(userId), productCode);

		// 初始化租户的业务场景配置数据
		this.initBizConfigData(tenant.getTenantId(), productCode);

		// 初始化租户的车辆供应商表数据
		this.initVehicleSupplierData(tenant.getTenantId(), productCode);

		// 初始化租户的费用表数据
		this.initFeeData(tenant.getTenantId(), productCode);

		// 初始化租户的货物类型表数据
		this.initGoodsTypeData(tenant.getTenantId(), productCode);

		// 初始化租户的车辆类型表数据
		this.initVehicleTypeData(tenant.getTenantId(), productCode);

		// 初始化租户的包装类型表数据
		this.initPackageTypeData(tenant.getTenantId(), productCode);

		// 初始化租户的收货方式表数据
		this.initPickupMethodData(tenant.getTenantId(), productCode);

		// 初始化租户的单号规则主表的数据
		this.initSequenceRuleData(tenant.getTenantId(), productCode);

		// 初始化租户的单号规则明细表的数据
		this.initSequenceRuleItemData(tenant.getTenantId(), productCode);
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
		branch.setCurrencyId(1);

		branch.setAddress(tenant.getAddress());
		branch.setChief(tenant.getLegalPerson());
		branch.setChiefTel(tenant.getOfficePhone());
		branch.setServiceTel(tenant.getOfficePhone());
		branch.setTransferPwd(null);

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
	public void initObjectMetaData(Integer tenantId, String productCode) {
		initializerDao.initObjectMetaData(tenantId, productCode);
	}

	@Override
	public void initFieldMetaData(Integer tenantId, String productCode) {
		initializerDao.initFieldMetaData(tenantId, productCode);
	}

	@Override
	public void initChangeVersionData(Integer tenantId, String productCode) {
		initializerDao.initChangeVersionData(tenantId, productCode);
	}

	@Override
	public void initAuthPermissionData(Integer tenantId, String owner, String productCode) {
		initializerDao.initAuthPermissionData(tenantId, owner, productCode);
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
	public void initBizConfigData(Integer tenantId, String productCode) {
		initializerDao.initBizConfigData(tenantId, productCode);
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
	public void initTroubleTypeData(Integer tenantId) {
		initializerDao.initTroubleTypeData(tenantId);
	}

	@Override
	public void initVehicleSupplierData(Integer tenantId, String productCode) {
		// 取得租户为0的数据
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", TENANT_ZERO);
		paramsMap.put("productCode", productCode);

		try {
			List<IDynamicEntity> entities = dynamicEntityService.find(TENANT_ZERO, PUB_VEHICLESUPPLIER, paramsMap);
			if (entities != null && entities.size() > 0) {
				for (IDynamicEntity dynamicEntity : entities) {
					dynamicEntity.put("branchCode", BRANCH_CODE);
					dynamicEntity.setRs("i0");
				}

				// 更新租户ID值并保存到数据库
				dynamicEntityService.save(tenantId, PUB_VEHICLESUPPLIER, entities);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void initCurrencyData(Integer tenantId) {
		initializerDao.initCurrencyData(tenantId);
	}

	@Override
	public void initFeeData(Integer tenantId, String productCode) {
		// 取得租户为0的数据
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", TENANT_ZERO);
		paramsMap.put("productCode", productCode);

		try {
			List<IDynamicEntity> entities = dynamicEntityService.find(TENANT_ZERO, PUB_FEE, paramsMap);
			if (entities != null && entities.size() > 0) {
				for (IDynamicEntity dynamicEntity : entities) {
					dynamicEntity.setRs("i0");
				}

				// 更新租户ID值并保存到数据库
				dynamicEntityService.save(tenantId, PUB_FEE, entities);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Integer initDepartmentData(Integer tenantId) {
		Department department = new Department();
		department.setTenantId(tenantId);
		department.setBranchCode(BRANCH_CODE);
		initializerDao.initDepartmentData(department);
		return department.getDeptId();
	}

	@Override
	public void initPositionData(Integer tenantId, Integer deptId) {
		initializerDao.initPositionData(tenantId, BRANCH_CODE, deptId);
	}

	@Override
	public void initStaffTypeData(Integer tenantId) {
		initializerDao.initStaffTypeData(tenantId, BRANCH_CODE);
	}

	@Override
	public void initCustomerTypeData(Integer tenantId) {
		initializerDao.initCustomerTypeData(tenantId);
	}

	@Override
	public void initGoodsTypeData(Integer tenantId, String productCode) {
		// 取得租户为0的数据
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", TENANT_ZERO);
		paramsMap.put("productCode", productCode);

		try {
			List<IDynamicEntity> entities = dynamicEntityService.find(TENANT_ZERO, PUB_GOODSTYPE, paramsMap);
			if (entities != null && entities.size() > 0) {
				for (IDynamicEntity dynamicEntity : entities) {
					dynamicEntity.setRs("i0");
				}

				// 更新租户ID值并保存到数据库
				dynamicEntityService.save(tenantId, PUB_GOODSTYPE, entities);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void initVehicleTypeData(Integer tenantId, String productCode) {
		// 取得租户为0的数据
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", TENANT_ZERO);
		paramsMap.put("productCode", productCode);

		try {
			List<IDynamicEntity> entities = dynamicEntityService.find(TENANT_ZERO, PUB_VEHICLETYPE, paramsMap);
			if (entities != null && entities.size() > 0) {
				for (IDynamicEntity dynamicEntity : entities) {
					dynamicEntity.setRs("i0");
				}

				// 更新租户ID值并保存到数据库
				dynamicEntityService.save(tenantId, PUB_VEHICLETYPE, entities);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void initPackageTypeData(Integer tenantId, String productCode) {
		// 取得租户为0的数据
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", TENANT_ZERO);
		paramsMap.put("productCode", productCode);

		try {
			List<IDynamicEntity> entities = dynamicEntityService.find(TENANT_ZERO, PUB_PACKAGETYPE, paramsMap);
			if (entities != null && entities.size() > 0) {
				for (IDynamicEntity dynamicEntity : entities) {
					dynamicEntity.setRs("i0");
				}

				// 更新租户ID值并保存到数据库
				dynamicEntityService.save(tenantId, PUB_PACKAGETYPE, entities);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void initPickupMethodData(Integer tenantId, String productCode) {
		// 取得租户为0的数据
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", TENANT_ZERO);
		paramsMap.put("productCode", productCode);

		try {
			List<IDynamicEntity> entities = dynamicEntityService.find(TENANT_ZERO, PUB_PICKUPMETHOD, paramsMap);
			if (entities != null && entities.size() > 0) {
				for (IDynamicEntity dynamicEntity : entities) {
					dynamicEntity.setRs("i0");
				}

				// 更新租户ID值并保存到数据库
				dynamicEntityService.save(tenantId, PUB_PICKUPMETHOD, entities);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void initShippingMethodData(Integer tenantId) {
		initializerDao.initShippingMethodData(tenantId);
	}

	@Override
	public void initTransportTypeData(Integer tenantId) {
		initializerDao.initTransportTypeData(tenantId);
	}

	@Override
	public void initTenantSettingData(Integer tenantId) {
		try {
			List<IDynamicEntity> entities = new ArrayList<IDynamicEntity>();
			IDynamicEntity entity = new DynamicEntity();
			entity.put("tenantId", tenantId);
			entity.put("asChildBill", "0");
			entity.put("scanChildBillType", "0");
			entity.put("goodsArrivalType", "0");
			entity.put("appVersion", "1");
			entity.put("appLink", "http://127.0.0.1");
			entity.setRs("i0");

			entities.add(entity);

			// 更新租户ID值并保存到数据库
			dynamicEntityService.save(tenantId, PUB_TENANTSETTING, entities);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void initSequenceRuleData(Integer tenantId, String productCode) {
		initializerDao.initSequenceRuleData(tenantId, productCode);
	}

	@Override
	public void initSequenceRuleItemData(Integer tenantId, String productCode) {
		// 取得新租户的数据列表
		List<Map<String, Object>> values = initializerDao.findSequenceRuleData(tenantId, productCode);
		if (values == null || values.size() == 0) {
			return;
		}

		// 取得新租户的数据列表
		List<Map<String, Object>> arrays = initializerDao.findSequenceRuleData(0, productCode);
		if (arrays == null || arrays.size() == 0) {
			return;
		}

		// 遍历数据
		for (Map<String, Object> map : values) {
			// 新租户的单号规则ID
			Integer ruleId = Integer.valueOf(String.valueOf(map.get("ruleId")));

			// 新租户的业务对象编码及属性编码
			String boCode = (String) map.get("boCode");
			String fieldCode = (String) map.get("fieldCode");

			for (Map<String, Object> temp : arrays) {
				// 租户为0的业务对象编码及属性编码
				String oldBoCode = (String) temp.get("boCode");
				String oldFieldCode = (String) temp.get("fieldCode");

				if (boCode.equals(oldBoCode) && fieldCode.equals(oldFieldCode)) {
					Integer oldRuleId = Integer.valueOf(String.valueOf(temp.get("ruleId")));
					initializerDao.initSequenceRuleItemData(tenantId, ruleId, oldRuleId);

					break;
				}
			}
		}
	}

}
