/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.biztemplate;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 网点维护保存
 *
 * @auther Terry.Zhong
 */
@Service("branchBizTemplate")
public class BranchBizTemplate extends AbstractBizTemplate {

	@Autowired
	private IBranchService branchService;

	@Override
	protected List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list) throws CLException,
			SQLException {
		// 网点信息维护时需要动态产生内部编码
		branchService.saveBranch(tenantId, list);
		super.dynamicEntityService.save(tenantId, "pub_branchsetting", list);
		return list;
	}
}
