/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.biztemplate;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 对外部用户的结果集进行加工处理
 *
 * @auther Terry.Zhong
 */
@Service("userCustomerQueryTemplate")
public class UserCustomerQueryTemplate extends AbstractQueryTemplate {

	@Override
	protected List<? extends IDynamicEntity> after(Integer tenantId, String boCode, List<String> productCodes, List<? extends IDynamicEntity> list)
			throws CLException, SQLException {
		for (IDynamicEntity dynamicEntity : list) {
			dynamicEntity.setValue("password", "****");
		}

		return list;
	}
}
