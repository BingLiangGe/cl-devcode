/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.advancepay;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 预付款台账DAO
 * 
 * @author Summer.Wu
 */
public interface IAdvanceRecordDao extends ITbmsMarker {

	/**
	 * 保存预付款台账
	 *
	 * @param advanceRecord
	 */
	public void save(AdvanceRecord advanceRecord);

	/**
	 * 根据branchCode查询中心网点
	 *
	 * @param branchCode
	 * @return center
	 */
	public Branch findCenter(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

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
	 */
	public void saveRedState(AdvanceRecord advanceRecord);
}
