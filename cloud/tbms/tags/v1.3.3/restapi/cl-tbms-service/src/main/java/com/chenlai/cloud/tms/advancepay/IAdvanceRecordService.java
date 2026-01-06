/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.advancepay;

/**
 * 预付款台账接口
 * 
 * @author Summer.Wu
 */
public interface IAdvanceRecordService {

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
	public void saveAdvanceRecord(AdvanceRecord advanceRecord);
}
