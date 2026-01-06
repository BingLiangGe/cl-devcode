/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.biztemplate;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 基础资料查询的方法模板类
 *
 * @auther Terry.Zhong
 */
public abstract class AbstractQueryTemplate {

	@Autowired
	protected IDynamicEntityService dynamicEntityService;

	/**
	 * 进行查询操作
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param productCodes 产品编码列表
	 * @param params 查询参数
	 * @return
	 * @throws SQLException 数据库访问异常
	 */
	public List<? extends IDynamicEntity> doQuery(Integer tenantId, String boCode, List<String> productCodes, Map<String, Object> params)
			throws SQLException {
		// 查询数据
		List<IDynamicEntity> entities = dynamicEntityService.find(tenantId, boCode, params, true);
		if (entities == null || entities.size() == 0) {
			return null;
		}

		return this.after(tenantId, boCode, productCodes, entities);
	}

	/**
	 * 对查询出来的结果集进行后续的加工操作
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param productCodes 产品编码列表
	 * @param list 数据列表
	 * @return
	 * @throws SQLException 数据库访问异常
	 */
	protected abstract List<? extends IDynamicEntity> after(Integer tenantId, String boCode, List<String> productCodes,
			List<? extends IDynamicEntity> list) throws SQLException;
}
