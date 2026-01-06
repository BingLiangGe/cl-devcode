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
 * 网点维护保存
 *
 * @auther Terry.Zhong
 */
@Service("branchBizTemplate")
public class BranchBizTemplate extends AbstractBizTemplate {

	@Override
	protected List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list) throws CLException,
			SQLException {
		return super.processBranch(tenantId, boCode, list);
	}
}
