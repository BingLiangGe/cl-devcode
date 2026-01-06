/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.printvoucher;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;

/**
 * 打印模板DAO
 *
 * @author vincent.deng
 */
public interface IPrintVoucherDao extends IPaasMarker {

	/**
	 * 查找打印模板
	 *
	 * @param templateName 模板名称
	 * @param tenantId 租户ID
	 * @param orderType 单据类型#可选值：1-运单； 4-子单
	 * @return
	 */
	List<Templet> findTemplet(@Param("templateName") String templateName, @Param("tenantId") Integer tenantId, @Param("orderType") Integer orderType);

	/**
	 * 新增打印模板
	 *
	 * @param temparams 模板实体
	 */
	void insertTemplet(Templet temparams);

	/**
	 * 新增打印模板坐标
	 *
	 * @param templateList 模板坐标列表
	 */
	void insertTempletFields(List<TempletFields> templateList);

	/**
	 * 修改打印模板
	 *
	 * @param temparams 模板实体
	 */
	void updateTemplet(Templet temparams);

	/**
	 * 删除打印模板
	 *
	 * @param templateId 模板ID
	 * @param tenantId 租户ID
	 */
	void deleteTemplet(@Param("templateId") Integer templateId, @Param("tenantId") Integer tenantId);

	/**
	 * 删除打印模板坐标
	 *
	 * @param templateId 模板ID
	 * @param tenantId 租户ID
	 */
	void deleteTempletFields(@Param("templateId") Integer templateId, @Param("tenantId") Integer tenantId);
}
