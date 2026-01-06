/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.service;

import java.util.List;

import com.chenlai.cloud.dms.waybill.entity.WaybillChildbill;

/**
 * 子单号Service
 * 
 * @author swing.luo
 */
public interface IWaybillChildbillService {

	/**
	 * 
	 * 批量保存子单号
	 *
	 * @param childbills
	 */
	public void saveList(List<WaybillChildbill> childbills);

	/**
	 * 
	 * 批量查询子单号，用于判断是否存在重复。
	 *
	 * @param tenantId
	 * @param childbills
	 */
	public List<String> queryInCodes(Integer tenantId, List<WaybillChildbill> childbills);
}
