/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.printvoucher;

import java.util.List;
import java.util.Map;

//@@check 注释不规范或缺失（类和方法）- Tony
/**
 * 打印接口
 *
 * @author vincent.deng
 */
public interface IPrintVoucherService {

	/**
	 * 保存模板信息
	 *
	 * @param
	 * @param
	 * @param
	 */
	Map<String, Object> saveTemplet(Templet templet);

	/**
	 * 根据模板名称 查找保存打印模板模板信息
	 *
	 * @param
	 * @param
	 * @param
	 */
	List<Templet> findTemplet(String templateName, Integer tenantId, Integer orderType, Integer isDefault, Integer templateId);

	/**
	 * TODO.删除模板
	 *
	 * @param templet
	 * @return
	 */
	Map<String, Object> deleteTemplet(Templet templet);

}
