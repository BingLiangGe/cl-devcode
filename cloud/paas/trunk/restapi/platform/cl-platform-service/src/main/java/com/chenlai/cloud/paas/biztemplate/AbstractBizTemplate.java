/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.biztemplate;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 基础资料保存前需要调用的业务方法
 *
 * @auther Terry.Zhong
 */
public abstract class AbstractBizTemplate {

	@Autowired
	protected IDynamicEntityService dynamicEntityService;

	/**
	 * 在保存数据之前对数据进行加工处理
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param list 数据列表
	 * @param productCodes 产品编码列表
	 * @return
	 * @throws CLException 辰来自定义异常
	 * @throws SQLException 数据库访问异常
	 */
	public List<? extends IDynamicEntity> validate(Integer tenantId, String boCode, List<? extends IDynamicEntity> list, List<String> productCodes)
			throws CLException, SQLException {
		// 非空验证
		if (list == null || list.size() == 0) {
			return list;
		}

		return this.process(tenantId, boCode, list);
	}

	/**
	 * 进行具体业务的处理
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param list 数据列表
	 * @return
	 * @throws CLException 辰来自定义异常
	 * @throws SQLException 数据库访问异常
	 */
	protected abstract List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list)
			throws CLException, SQLException;
}
