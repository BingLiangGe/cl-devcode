/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.dataimport.service;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 订单导入设置ImportMapper接口
 *
 * @author Lance.Lin
 */
public interface IImportMapperService {

	/**
	 *
	 * 查询导入项目模板的表头（原始Excel模版 ）
	 *
	 * @param entity 动态实体
	 * @param tenantId 租户ID
	 * @param addfield1 附加字段（如：出库订单的客户名称ID）
	 * @return
	 */
	public List<IDynamicEntity> findImportMapper(Integer tenantId, String boCode, String addfield1, String addfield2, String addfield3);

	/**
	 *
	 * 保存模版
	 *
	 * @param importTemplates
	 * @return
	 */
	public void saveImportMapper(String addfield1, String addfield2, String addfield3, Integer tenantId, String boCode,
			List<? extends IDynamicEntity> tableData);
}
