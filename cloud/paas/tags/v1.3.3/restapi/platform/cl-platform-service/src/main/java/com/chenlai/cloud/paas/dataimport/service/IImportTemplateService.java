/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.dataimport.service;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 订单导入设置ImportTemplate接口
 *
 * @author Lance.Lin
 */
public interface IImportTemplateService {

	/**
	 *
	 * 查询导入项目模板的表头（原始Excel模版 ）
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param addfield0 ，addfield1，addfield2 附加字段（如：出库订单的客户名称ID）
	 * @return
	 */
	public List<IDynamicEntity> findImportTemplate(Integer tenantId, String boCode, String addfield0, String addfield1, String addfield2);

	/**
	 *
	 * 导入模版
	 *
	 * @param fileName 文件名
	 * @param in 需要解析的Excel的文件
	 * @return
	 */
	public List<Map<String, Object>> importTemplate(String fileName, InputStream in) throws Exception;

	/**
	 *
	 * 保存模版
	 * 
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param addfield0 ，addfield1，addfield2 附加字段（如：出库订单的客户名称ID）
	 * @return
	 */
	public boolean saveImportTemplate(String addfield0, String addfield1, String addfield2, Integer tenantId, String boCode);
}
