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

	/**
	 *
	 * 查询导入项目模板id
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务编码
	 * @param addfield0 附加字段（如：出库订单的客户名称ID）
	 * @param addfield1 附加字段
	 * @param addfield2 附加字段
	 * @author infi.wang 2015-09-29
	 * @return 模板id
	 */
	public Integer findImportTemplateId(Integer tenantId, String boCode, String addfield0, String addfield1, String addfield2);

	/**
	 * 
	 * 查询模板所有列头信息 infi.wang 2015-09-29
	 *
	 * @param tenantId 租户id
	 * @param boCode 业务编码
	 * @return 返回模板列头信息
	 */
	public List<IDynamicEntity> findImportFieldCodes(Integer tenantId, String boCode);

	/**
	 * 
	 * 查询所有客户显示的模板id信息
	 *
	 * @author infi.wang 2015-09-30
	 * @param tenantId 租户id
	 * @param boCode 业务编码
	 * @return 返回模板数据
	 */
	public List<IDynamicEntity> findImportTemplateAll(Integer tenantId, String boCode);

}
