/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.accountsheet;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 对账单DAO
 *
 * @author jerry.chen
 */
public interface IAccountSheetDao extends ITbmsMarker {

	/**
	 * 保存对账单
	 *
	 * @param accountSheet - 对账单实体
	 */
	public void add(AccountSheet accountSheet);

	/**
	 * 修改对账单
	 *
	 * @param accountSheet - 对账单实体
	 */
	public void update(AccountSheet accountSheet);

	/**
	 * 确认账单
	 *
	 * @param accountSheet
	 */
	public void confirm(AccountSheet accountSheet);

	/**
	 * 删除对账单
	 *
	 * @param tenantId - 租户ID
	 * @param sheetId - 对账单唯一主键
	 */
	public void delete(@Param("tenantId") Integer tenantId, @Param("sheetId") Integer sheetId);

	/**
	 * 查找对账单
	 *
	 * @param accountSheet - 对账单实体
	 * @return List<AccountSheet>
	 */
	public List<AccountSheet> find(AccountSheet accountSheet);

	/**
	 * 依据账单编号查找账单
	 *
	 * @param tenantId - 租户ID
	 * @param sheetNo - 账单编号
	 * @return AccountSheet
	 */
	public AccountSheet findBySheetNo(@Param("tenantId") Integer tenantId, @Param("sheetNo") String sheetNo);
}