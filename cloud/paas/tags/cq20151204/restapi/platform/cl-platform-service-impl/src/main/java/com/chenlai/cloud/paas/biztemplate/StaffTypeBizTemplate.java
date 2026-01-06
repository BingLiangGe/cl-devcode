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
import com.chenlai.cloud.paas.stafftype.IStaffTypeService;

/**
 * 员工类型业务对象基础资料保存前需要调用的业务方法
 *
 * @auther Wolf.Lang
 */
@Service("staffTypeBizTemplate")
public class StaffTypeBizTemplate extends AbstractBizTemplate {

	@Autowired
	private IStaffTypeService staffTypeService;

	@Override
	protected List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list) throws CLException,
			SQLException {
		// 某一租户下员工类型名称及编码唯一
		for (IDynamicEntity dynamicEntity : list) {
			if (dynamicEntity.inserted() || dynamicEntity.updated()) {
				// 检测编码、名称是否重复
				Integer staffTypeId = dynamicEntity.getValue("staffTypeId");
				if (staffTypeId == null) {
					staffTypeId = -1;
				}

				String staffTypeCode = dynamicEntity.getValue("staffTypeCode");
				String staffTypeName = dynamicEntity.getValue("staffTypeName");
				int result = staffTypeService.exist(tenantId, staffTypeId, staffTypeCode, staffTypeName);
				if (result > 0) {
					throw new CLException("p1033", MessageHelper.getMessage("p1033"));
				}
			}
		}

		return list;
	}
}
