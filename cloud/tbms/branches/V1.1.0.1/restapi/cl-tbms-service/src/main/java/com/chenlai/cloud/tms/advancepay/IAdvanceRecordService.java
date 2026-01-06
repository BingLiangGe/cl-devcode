/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.advancepay;

import java.util.List;

import com.chenlai.cloud.tms.accountsheet.AccountSheet;

/**
 * 预付款台账接口
 * 
 * @author Summer.Wu
 */
public interface IAdvanceRecordService {

	/**
	 * 保存到付款台账
	 *
	 * @param sheet
	 * @param isNextToCenter 是否是下一站反给下一站财务中心的
	 */
	public void saveCollectAmountAdvanceRecord(AccountSheet sheet, boolean isNextToCenter);

	/**
	 * 增加派件费
	 *
	 * @param sheet
	 * @param amount
	 */
	public void saveDeliveryFeeAdvanceRecord(AccountSheet sheet, double amount, String feeCode);

	/**
	 * 保存预付款台账
	 *
	 * @param advanceRecord
	 */
	public void save(AdvanceRecord advanceRecord);

	/**
	 * 保存台账
	 *
	 * @param advanceRecord
	 */
	public boolean saveAdvanceRecord(AdvanceRecord advanceRecord);

	/**
	 * 预付款查询
	 *
	 * @param advanceRecord
	 */
	public List<AdvanceRecord> findByEntity(AdvanceRecord advanceRecord);

	/**
	 * 保存预付款阅读状态
	 *
	 * @param advanceRecords
	 * @param userId
	 */
	public void saveRedState(List<AdvanceRecord> advanceRecords, Integer userId);

	/**
	 * 此操作可能为批量操作，通过分析账单保存预付款，迭代账单中存在的费用保存预付款
	 *
	 * @param sheet - 中心对账单
	 */
	public void saveAdvanceRecord(AccountSheet sheet, boolean ignoreFeeType);

}
