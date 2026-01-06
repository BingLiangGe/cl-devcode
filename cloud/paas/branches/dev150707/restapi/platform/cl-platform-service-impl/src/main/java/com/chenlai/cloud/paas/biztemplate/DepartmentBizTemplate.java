/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.biztemplate;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.department.IDepartmentService;

/**
 * 用户业务对象基础资料保存前需要调用的业务方法
 *
 * @auther Terry.Zhong
 */
@Service("departmentBizTemplate")
public class DepartmentBizTemplate extends AbstractBizTemplate {

	@Autowired
	private IDepartmentService departmentService;

	@Override
	protected List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list) throws CLException,
			SQLException {
		// 某一租户某一网点下名称及编码唯一
		for (IDynamicEntity dynamicEntity : list) {
			Object parentIdObj = dynamicEntity.getValue("parentId");
			if (parentIdObj != null) {
				String parentId = parentIdObj.toString();
				if (parentId.contains("branchCode_")) {
					dynamicEntity.remove("parentId");
				}
			}

			if (dynamicEntity.inserted()) {
				// 检测用户名是否重复
				String branchCode = dynamicEntity.getValue("branchCode");
				String deptCode = dynamicEntity.getValue("deptCode");
				String deptName = dynamicEntity.getValue("deptName");

				int result = departmentService.exists(tenantId, branchCode, -1, deptCode, deptName);
				if (result > 0) {
					throw new CLException("p1029", MessageHelper.getMessage("p1029"));
				}
			} else if (dynamicEntity.updated()) {
				// 检测用户名是否重复
				Integer deptId = Integer.parseInt(String.valueOf(dynamicEntity.getValue("deptId")));
				String branchCode = dynamicEntity.getValue("branchCode");
				String deptCode = dynamicEntity.getValue("deptCode");
				String deptName = dynamicEntity.getValue("deptName");

				int result = departmentService.exists(tenantId, branchCode, deptId, deptCode, deptName);
				if (result > 0) {
					throw new CLException("p1029", MessageHelper.getMessage("p1029"));
				}
			}
		}

		return list;
	}
}
