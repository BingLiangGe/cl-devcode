/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.orderimport;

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
public interface IOrderImportDataDao extends IPaasMarker {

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
}
