/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.export;

import java.util.List;

/**
 * 表格数据导出接口
 *
 * @author arvin.yang
 */
public interface IExportTemplateService {

	/**
	 *
	 * 查询模板名称
	 *
	 * @param boCode 业务对象名称
	 * @return 模板名称
	 */
	public List<ExportTemplate> findTemplatetName(String boCode, Integer tenantId, String owner);

	/**
	 *
	 * 添加数据导出模板
	 *
	 * @param insertRows 导出模板的字段集合
	 * @param tenantId 租户
	 * @param ownerType 所属对象:1=user、2=网点编号
	 * @param owner 用户ID或网点编号
	 * @param boCode 业务对象编码
	 */
	public void addExportTemplate(List<ExportTemplate> insertRows, Integer tenantId, Integer ownerType, String owner, String boCode,
			String templateName);

	/**
	 *
	 * 更新模板
	 *
	 * @param tenantId
	 * @param ownerType
	 * @param owner
	 * @param templateName
	 */
	public void updateExportTemplate(List<ExportTemplate> insertRows, String boCode, Integer tenantId, Integer ownerType, String owner,
			String templateName);

}
