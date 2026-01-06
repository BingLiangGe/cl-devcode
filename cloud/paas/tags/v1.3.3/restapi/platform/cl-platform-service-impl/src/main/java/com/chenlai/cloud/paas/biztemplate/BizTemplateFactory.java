/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.biztemplate;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;

/**
 * 基础资料具体业务的工厂类
 *
 * @auther Terry.Zhong
 */
@Service("bizTemplateFactory")
public class BizTemplateFactory {
	/**
	 * 用户定义的业务对象代码
	 */
	private final static String PUB_USER = "pub_user";

	/**
	 * 外部用户定义的业务对象代码
	 */
	private final static String PUB_USER_CUSTOMER = "pub_user_customer";

	/**
	 * 网点的业务对象代码
	 */
	private final static String PUB_BRANCH = "pub_branch";

	/**
	 * 员工的业务对象代码
	 */
	private final static String PUB_STAFF = "pub_staff";

	/**
	 * 手续费的业务对象代码
	 */
	private final static String PUB_SERVICEFEE = "pub_servicefee";

	/**
	 * 网点业务配置表的业务对象代码
	 */
	private final static String PUB_BRANCHSETTING = "pub_branchsetting";

	/**
	 * 租户业务配置表的业务对象代码
	 */
	private final static String PUB_TENANTSETTING = "pub_tenantsetting";

	/**
	 * 客户的业务对象代码
	 */
	private final static String PUB_CUSTOMER = "pub_customer";

	/**
	 * 职位的业务对象代码
	 */
	private final static String PUB_POSITION = "pub_position";

	/**
	 * 员工类型
	 */
	private final static String PUB_STAFF_TYPE = "pub_stafftype";

	@Autowired
	private UserBizTemplate userBizTemplate;

	@Autowired
	private StaffBizTemplate staffBizTemplate;

	@Autowired
	private ServiceFeeBizTemplate serviceFeeBizTemplate;

	@Autowired
	private BranchSettingBizTemplate branchSettingBizTemplate;

	@Autowired
	private TenantSettingBizTemplate tenantSettingBizTemplate;

	@Autowired
	private BranchBizTemplate branchBizTemplate;

	@Autowired
	private CustomerBizTemplate customerBizTemplate;

	@Autowired
	private PositionBizTemplate positionBizTemplate;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private StaffTypeBizTemplate staffTypeBizTemplate;

	/**
	 * 基础资料保存前进行各自业务处理的入口方法
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param list 数据列表
	 * @return
	 * @throws CLException 辰来自定义异常
	 * @throws SQLException 数据库访问异常
	 */
	public List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list) throws CLException,
			SQLException {

		// 删除的数据
		List<IDynamicEntity> deleteList = new ArrayList<IDynamicEntity>();

		// 新增的数据
		List<IDynamicEntity> insertList = new ArrayList<IDynamicEntity>();

		for (IDynamicEntity dynamicEntity : list) {
			if (dynamicEntity.deleted()) {
				deleteList.add(dynamicEntity);
			} else if (dynamicEntity.inserted()) {
				insertList.add(dynamicEntity);
			}
		}

		// 是否可删除检测
		if (deleteList.size() > 0) {
			boolean result = dynamicEntityService.check(tenantId, boCode, deleteList);
			if (result) {
				throw new CLException("p1020", MessageHelper.getMessage("p1020"));
			}
		}

		// 是否可新增检测
		if (insertList.size() > 0) {
			boolean result = dynamicEntityService.exists(tenantId, boCode, insertList);
			if (result) {
				throw new CLException("p1034", MessageHelper.getMessage("p1034"));
			}
		}

		if (PUB_USER.equals(boCode) || PUB_USER_CUSTOMER.equals(boCode)) {

			return userBizTemplate.validate(tenantId, boCode, list);
		} else if (PUB_STAFF.equals(boCode)) {

			return staffBizTemplate.validate(tenantId, boCode, list);
		} else if (PUB_BRANCH.equals(boCode)) {

			return branchBizTemplate.validate(tenantId, boCode, list);
		} else if (PUB_SERVICEFEE.equals(boCode)) {

			return serviceFeeBizTemplate.validate(tenantId, boCode, list);
		} else if (PUB_BRANCHSETTING.equals(boCode)) {

			return branchSettingBizTemplate.validate(tenantId, boCode, list);
		} else if (PUB_TENANTSETTING.equals(boCode)) {

			return tenantSettingBizTemplate.validate(tenantId, boCode, list);
		} else if (PUB_CUSTOMER.equals(boCode)) {

			return customerBizTemplate.validate(tenantId, boCode, list);
		} else if (PUB_POSITION.equals(boCode)) {

			return positionBizTemplate.validate(tenantId, boCode, list);
		} else if (PUB_STAFF_TYPE.equals(boCode)) {
			return staffTypeBizTemplate.validate(tenantId, boCode, list);
		}

		return list;
	}

	/**
	 * 处理完成之后是否继续
	 *
	 * @param boCode 业务对象编码
	 * @return
	 */
	public boolean isContinue(String boCode) {
		if (PUB_BRANCH.equals(boCode) || PUB_STAFF.equals(boCode)) {
			return false;
		}

		return true;
	}
}
