/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.orderimport;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 导入功能接口
 * 
 * @author infi.wang 2015-10-28
 */
public interface IImportService {
	/**
	 *
	 * 查询导入项目模板的表头（原始Excel模版 ）
	 * 
	 * @param tenantId 租户ID
	 * @param importId 导入模版ID
	 * @return
	 */
	public List<IDynamicEntity> findImportTemplate(Integer tenantId, Integer importId);

	/**
	 * 查询匹配项目模版
	 *
	 * @param params 包含查询条件的map [tenantId:租户ID,boCode:业务对象编码]
	 * @return
	 */
	public List<IDynamicEntity> findBizfieldMetaList(Map<String, Object> params);

	/**
	 * 查询出需要进行业务校验的字段
	 * 
	 * @param boCode TODO
	 * @param tenantId租户ID
	 *
	 * @return
	 */
	public List<String> findValidataFieldList(Integer tenantId, String boCode);

	/**
	 * 查询需要校验字段相关的表和字段
	 *
	 * @param params 包含查询条件 [tenantId:租户ID,boCode:业务对象编码,fieldCode:字段编码]
	 * @return
	 */
	public Map<String, String> findTableInfo(Map<String, Object> params);

	/**
	 * 
	 * 查询模板id
	 *
	 * @param tenantId 租户id
	 * @param boCode 业务编码
	 * @param addfield0 辅助条件一
	 * @param addfield1 辅助条件一
	 * @param addfield2 辅助条件一
	 * @author infi.wang 2015-10-10
	 * @return 模板id
	 */
	public Integer findImportId(Integer tenantId, String boCode, String addfield0, String addfield1, String addfield2);
}
