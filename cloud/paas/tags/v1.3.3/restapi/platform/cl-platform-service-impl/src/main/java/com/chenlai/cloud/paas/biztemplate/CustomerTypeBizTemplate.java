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
import com.chenlai.cloud.paas.customer.ICustomerTypeService;

/**
 * 客户类型业务对象基础资料保存前需要调用的业务方法
 *
 * @auther Terry.Zhong
 */
@Service("customerTypeBizTemplate")
public class CustomerTypeBizTemplate extends AbstractBizTemplate {

	@Autowired
	private ICustomerTypeService customerTypeService;

	@Override
	protected List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list) throws CLException,
			SQLException {
		// 某一租户某一网点下名称及编码唯一
		for (IDynamicEntity dynamicEntity : list) {
			if (dynamicEntity.inserted()) {
				// 检测用户名是否重复
				String branchCode = dynamicEntity.getValue("branchCode");
				String customerTypeCode = dynamicEntity.getValue("customerTypeCode");

				int result = customerTypeService.exists(tenantId, branchCode, -1, customerTypeCode);
				if (result > 0) {
					throw new CLException("p1035", MessageHelper.getMessage("p1035"));
				}
			} else if (dynamicEntity.updated()) {
				// 检测用户名是否重复
				Integer customerTypeId = Integer.parseInt(String.valueOf(dynamicEntity.getValue("customerTypeId")));
				String branchCode = dynamicEntity.getValue("branchCode");
				String customerTypeCode = dynamicEntity.getValue("customerTypeCode");

				int result = customerTypeService.exists(tenantId, branchCode, customerTypeId, customerTypeCode);
				if (result > 0) {
					throw new CLException("p1035", MessageHelper.getMessage("p1035"));
				}
			}
		}

		return list;
	}
}
