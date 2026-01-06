/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.orderimport.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 订单导入Dao接口
 * 
 * @author abin.ge
 */
public interface IImportDao extends IPaasMarker {

	/**
	 *
	 * 查询导入项目模板的表头（原始Excel模版 ）
	 * 
	 * @param tenantId 租户ID
	 * @param importId 导入模版ID
	 * @return
	 */
	public List<IDynamicEntity> findImportTemplate(@Param("tenantId") Integer tenantId, @Param("importId") Integer importId);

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
	public List<String> findValidataFieldList(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode);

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
	public Integer findImportId(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode, @Param("addfield0") String addfield0,
			@Param("addfield1") String addfield1, @Param("addfield2") String addfield2);
}
