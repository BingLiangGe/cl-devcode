/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.advancepay;

import java.text.ParseException;
import java.util.List;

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
	public boolean saveAdvanceRecord(AdvanceRecord advanceRecord);

	/**
	 * 批量保存预付款台账（有一条保存不成功就抛异常）
	 *
	 * @return
	 * @throws ParseException
	 */
	public void saveAdvanceRecords(List<AdvanceRecord> advanceRecords);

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

}
