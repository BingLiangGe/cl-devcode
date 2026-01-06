/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.export;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;

//@@check 注释不规范或缺失（类或者方法） - Tony
/**
 * 表格数据导出Dao
 *
 * @author arvin.yang
 */
public interface IExportTemplatetDao extends IPaasMarker {
	/**
	 *
	 * 查询模板名称
	 *
	 * @param boCode 业务对象名称
	 * @return
	 */
	public List<ExportTemplate> findTemplateName(@Param("boCode") String boCode, @Param("tenantId") Integer tenantId, @Param("owner") String owner);

	/**
	 *
	 * 保存模板的字段值
	 *
	 * @param exportTemplate 模板字段对象
	 */
	public void addExportTemplateField(ExportTemplate exportTemplate);

	/**
	 *
	 * 删除模板
	 *
	 * @param tenantId
	 * @param ownerType
	 * @param owner
	 * @param templateName
	 */
	public void deleteExportTemplate(@Param("tenantId") Integer tenantId, @Param("ownerType") Integer ownerType, @Param("owner") String owner,
			@Param("templateName") String templateName);

}
