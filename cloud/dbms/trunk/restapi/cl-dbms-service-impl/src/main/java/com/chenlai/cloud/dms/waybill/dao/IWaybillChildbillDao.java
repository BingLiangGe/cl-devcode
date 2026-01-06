/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.waybill.entity.WaybillChildbill;

/**
 * 子单号Dao
 * 
 * @author swing.luo
 */
public interface IWaybillChildbillDao extends IDbmsMarker {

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
	public List<String> queryInCodes(@Param("tenantId") Integer tenantId, @Param("list") List<WaybillChildbill> childbills);
}
