/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.accountsheet;

import java.util.List;

/**
 * 中心对账接口
 * 
 * @author jerry.chen
 */
public interface IAccountSheetService {

	/**
	 * 依据账单编号查找账单
	 *
	 * @param tenantId - 租户ID
	 * @param sheetNo - 账单编号
	 * @return AccountSheet
	 */
	public AccountSheet findBySheetNo(Integer tenantId, String sheetNo);

	/**
	 * 新增对账单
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
	 * 修改对账单费用信息，供运单修改时调用
	 *
	 * @param accountSheet - 对账单实体
	 */
	public void updateFees(AccountSheet accountSheet);

	/**
	 * 确认账单
	 *
	 * @param accountSheet
	 */
	public void confirm(List<AccountSheet> accountSheets);

	/**
	 * 删除对账单
	 *
	 * @param tenantId - 租户ID
	 * @param sheetId - 对账单唯一主键
	 */
	public void delete(Integer tenantId, Integer sheetId);

	/**
	 * 查找对账单
	 *
	 * @param accountSheet - 对账单实体
	 * @return List<AccountSheet>
	 */
	public List<AccountSheet> find(AccountSheet accountSheet);

	/**
	 * 查找一条对账单
	 *
	 * @param tenantId - 租户ID
	 * @param waybillNo - 运单号
	 * @return
	 */
	public AccountSheet find(Integer tenantId, String waybillNo);

	/**
	 * 保存对账单，供对账单修改时调用
	 *
	 * @param accountSheet - 对账单实体
	 */
	public void save(List<AccountSheet> main);

	/**
	 * 保存对账单，供对账单修改时调用
	 *
	 * @param deleteList - 删除的对账单实体
	 * @param updateList - 修改的对账单实体
	 */
	public void save(List<AccountSheet> deleteList, List<AccountSheet> updateList);

	/**
	 * 判断对账单是否存在
	 *
	 * @param tenantId - 租户ID
	 * @param branchCode - 所属网点
	 * @param waybillNo - 运单号
	 * @return true or false
	 */
	public boolean exist(Integer tenantId, String branchCode, String waybillNo);
}
