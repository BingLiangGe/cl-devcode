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
import com.chenlai.cloud.paas.position.IPositionService;

/**
 * 职位业务对象基础资料保存前需要调用的业务方法
 *
 * @auther Terry.Zhong
 */
@Service("positionBizTemplate")
public class PositionBizTemplate extends AbstractBizTemplate {

	@Autowired
	private IPositionService positionService;

	@Override
	protected List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list) throws CLException,
			SQLException {
		// 某一租户某一网点下名称及编码唯一
		for (IDynamicEntity dynamicEntity : list) {
			if (dynamicEntity.inserted()) {
				// 检测编码、名称是否重复
				Integer deptId = dynamicEntity.getValue("deptId");
				if (deptId == null) {
					deptId = -1;
				}
				String branchCode = dynamicEntity.getValue("branchCode");
				String positionCode = dynamicEntity.getValue("positionCode");
				String positionName = dynamicEntity.getValue("positionName");

				int result = positionService.exists(tenantId, branchCode, -1, positionCode, positionName, deptId);
				if (result > 0) {
					throw new CLException("p1031", MessageHelper.getMessage("p1031"));
				}
			} else if (dynamicEntity.updated()) {
				// 检测编码、名称是否重复
				Integer positionId = dynamicEntity.getValue("positionId");
				Integer deptId = dynamicEntity.getValue("deptId");
				if (deptId == null) {
					deptId = -1;
				}
				String branchCode = dynamicEntity.getValue("branchCode");
				String positionCode = dynamicEntity.getValue("positionCode");
				String positionName = dynamicEntity.getValue("positionName");

				int result = positionService.exists(tenantId, branchCode, positionId, positionCode, positionName, deptId);
				if (result > 0) {
					throw new CLException("p1031", MessageHelper.getMessage("p1031"));
				}
			}
		}

		return list;
	}
}
