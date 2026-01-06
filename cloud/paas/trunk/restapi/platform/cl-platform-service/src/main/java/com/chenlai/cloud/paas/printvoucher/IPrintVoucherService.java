/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.printvoucher;

import java.util.List;
import java.util.Map;

/**
 * 打印接口
 *
 * @author vincent.deng
 */
public interface IPrintVoucherService {

	/**
	 * 保存模板信息
	 *
	 * @param templet 模板实体
	 * @return
	 */
	Map<String, Object> saveTemplet(Templet templet);

	/**
	 * 根据模板名称 查找保存打印模板模板信息
	 *
	 * @param templateName 模板名称
	 * @param tenantId 租户ID
	 * @param orderType 单据类型#可选值：1-运单； 4-子单
	 * @param isDefault 是否默认模板，1：是 0否
	 * @param templateId 模板ID
	 * @return
	 */
	List<Templet> findTemplet(String templateName, Integer tenantId, Integer orderType, Integer isDefault, Integer templateId);

	/**
	 * 删除模板
	 *
	 * @param templet 模板实体
	 * @return
	 */
	Map<String, Object> deleteTemplet(Templet templet);

}
