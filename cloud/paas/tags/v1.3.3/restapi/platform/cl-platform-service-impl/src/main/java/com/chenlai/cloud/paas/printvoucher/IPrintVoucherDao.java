/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.printvoucher;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

//@@check 注释不规范或缺失（类或者方法） - Tony
/**
 * 回单DAO
 *
 * @author vincent.deng
 */
public interface IPrintVoucherDao extends IPaasMarker {

	/**
	 * 查找打印模板
	 *
	 * @param
	 * @param
	 * @param
	 * @return
	 */
	List<Templet> findTemplet(@Param("templateName") String templateName, @Param("tenantId") Integer tenantId, @Param("orderType") Integer orderType);

	/**
	 * 新增打印模板
	 *
	 * @param
	 * @param
	 * @param
	 * @return
	 */
	void insertTemplet(Templet temparams);

	/**
	 * 新增打印模板坐标
	 *
	 * @param
	 * @param
	 * @param
	 * @return
	 */
	void insertTempletFields(List<TempletFields> templateList);

	/**
	 * 修改打印模板
	 *
	 * @param
	 * @param
	 * @param
	 * @return
	 */
	void updateTemplet(Templet temparams);

	/**
	 * 查找模板名称
	 *
	 * @param
	 * @param
	 * @param
	 * @return
	 */
	List<IDynamicEntity> findTempletNames(@Param("branchCode") String branchCode, @Param("branchType") String branchType,
			@Param("tenantId") Integer tenantId);

	/**
	 * 删除打印模板
	 *
	 * @param templateId
	 * @return
	 */
	void deleteTemplet(@Param("templateId") Integer templateId, @Param("tenantId") Integer tenantId);

	/**
	 * 删除打印模板坐标
	 *
	 * @param templateId
	 * @return
	 */
	void deleteTempletFields(@Param("templateId") Integer templateId, @Param("tenantId") Integer tenantId);
}
