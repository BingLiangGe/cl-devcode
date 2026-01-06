/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.dataimport.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 出库订单导入设置Dao
 *
 * @auther Lance.Lin
 */
public interface IImportTemplateDao extends IPaasMarker {

	/**
	 *
	 * 查询导入项目模板的表头（原始Excel模版 ）
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务编码
	 * @param addfield0 附加字段（如：出库订单的客户名称ID）
	 * @param addfield1 附加字段
	 * @param addfield2 附加字段
	 * @return
	 */
	public List<IDynamicEntity> findImportTemplate(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode,
			@Param("addfield0") String addfield0, @Param("addfield1") String addfield1, @Param("addfield2") String addfield2);

	/**
	 * 删除ImportTemplate原始的Excel模版表头
	 *
	 * @param tenantId 租户id
	 * @param addfield0 附加字段（如：出库订单的客户名称ID）
	 * @param addfield1 附加字段
	 * @param addfield2 附加字段
	 * @param boCode 业务编码
	 */
	public void deleteImportTemplate(@Param("tenantId") Integer tenantId, @Param("addfield0") String addfield0, @Param("addfield1") String addfield1,
			@Param("addfield2") String addfield2, @Param("boCode") String boCode);

	/**
	 * 删除ImportMapper原始的Excel模版表头
	 *
	 * @param tenantId 租户id
	 * @param importId 导入模版ID
	 */
	public void deleteImportMapper(@Param("tenantId") Integer tenantId, @Param("importId") Integer importId);

	/**
	 * 保存ImportTemplat
	 *
	 * @param tenantId 租户id
	 * @param addfield0 附加字段（如：出库订单的客户名称ID）
	 * @param addfield1 附加字段
	 * @param addfield2 附加字段
	 * @param boCode 业务编码
	 */
	public void insertImportTemplate(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode, @Param("addfield0") String addfield0,
			@Param("addfield1") String addfield1, @Param("addfield2") String addfield2);

	/**
	 * 保存模版ImportMapper
	 * 
	 * @param entity 动态实体
	 */
	public void insertImportMapper(IDynamicEntity entity);

	/**
	 *
	 * 查询导入项目模板的表头（原始Excel模版 ）
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务编码
	 * @param addfield0 附加字段（如：出库订单的客户名称ID）
	 * @param addfield1 附加字段
	 * @param addfield2 附加字段
	 * @return
	 */
	public Integer findImportTemplateId(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode, @Param("addfield0") String addfield0,
			@Param("addfield1") String addfield1, @Param("addfield2") String addfield2);

	/**
	 * 
	 * 查询模板所有列头信息 infi.wang 2015-09-29
	 *
	 * @param tenantId 租户id
	 * @param boCode 业务编码
	 * @return 返回模板列头信息
	 */
	public List<IDynamicEntity> findImportFieldCodes(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode);

	/**
	 * 
	 * 查询所有客户显示的模板id信息
	 *
	 * @param tenantId 租户id
	 * @param boCode 业务编码
	 * @return 返回模板数据
	 */
	public List<IDynamicEntity> findImportTemplateAll(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode);
}
