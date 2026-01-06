/*
\ * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 运单导入设置Dao
 *
 * @auther Lance.Lin
 */
public interface IOrderImportSetDao extends ITbmsMarker {
	/**
	 * 保存导入模版
	 *
	 * @param entity 包含查询条件的动态实体
	 */
	public void saveImportTemplate(IDynamicEntity entity);

	/**
	 * 查询模版列表
	 *
	 * @param params 包含查询条件的map
	 * @return
	 */
	public List<OrderImportSet> findTemplateList(Map<String, String> params);

	/**
	 * 更新模版
	 *
	 * @param entity 包含查询条件的动态实体
	 */
	public void updateImportTemplate(IDynamicEntity entity);

	/**
	 * 删除模版
	 *
	 * @param entity 包含查询条件的动态实体
	 */
	public void deleteImportTemplate(IDynamicEntity entity);

	/**
	 * 查询模版
	 *
	 * @param params 包含参数的map
	 * @return
	 */
	public List<OrderImportSet> findWaybillImportTemplate(Map<String, Object> params);

	/**
	 * 查询excel头
	 *
	 * @param tenantId 租户id
	 * @param customerId 客户id
	 * @param orderType 单据类型
	 * @return
	 */
	public List<String> findExcelHead(@Param("tenantId") Integer tenantId, @Param("customerId") Integer customerId,
			@Param("orderType") String orderType);

	/**
	 * 保存原始excel表头
	 *
	 * @param tenantId 租户id
	 * @param customerId 客户id
	 * @param orderType 单据类型
	 * @param headerList excel表头
	 */
	public void saveOriginal(@Param("tenantId") Integer tenantId, @Param("customerId") String customerId, @Param("orderType") String orderType,
			@Param("headerList") List<String> headerList);

	/**
	 * 查询出需要进行业务校验的字段
	 *
	 * @param tenantId
	 *
	 * @return 包含这些字段的List
	 */
	public List<String> findValidataFieldList(@Param("tenantId") Integer tenantId);

	/**
	 * 查询需要校验字段相关的表和字段
	 *
	 * @param fieldName 业务字段名
	 * @param tenantId
	 * @return
	 */
	public Map<String, String> findTableInfo(Map<String, Object> params);

	/**
	 * 删除excel原始表头
	 *
	 * @param tenantId 租户id
	 * @param customerId 客户id
	 * @param orderType 单据类型
	 */
	public void deleteOriginal(@Param("tenantId") Integer tenantId, @Param("customerId") String customerId, @Param("orderType") String orderType);

	/**
	 * 删除模版
	 *
	 * @param tenantId 租户id
	 * @param customerId 客户id
	 * @param orderType 单据类型
	 */
	public void deleteImportTemplate(@Param("tenantId") Integer tenantId, @Param("customerId") Integer customerId,
			@Param("orderType") Integer orderType);

	/**
	 * 查询模版字段
	 *
	 * @param tenantId 租户id
	 * @return
	 */
	public List<Map<String, Object>> findTemplateField(@Param("tenantId") Integer tenantId);

	/**
	 * 查询模版列表
	 *
	 * @param params 包含查询条件的map
	 * @return
	 */
	public List<OrderImportSet> findEmptyTemplateList(Map<String, String> params);

}
