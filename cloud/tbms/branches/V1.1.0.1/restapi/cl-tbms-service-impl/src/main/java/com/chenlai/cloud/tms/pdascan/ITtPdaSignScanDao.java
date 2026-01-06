/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pdascan;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 签收表DAO
 * 
 * @author Summer.Wu
 */
public interface ITtPdaSignScanDao extends ITbmsMarker {

	/**
	 * 新增签收纪录
	 *
	 * @param ttPdaSignScan -签收实体类
	 */
	public void insertPdaSignScan(TtPdaSignScan ttPdaSignScan);

	/**
	 *
	 * 批量保存签收件数据
	 *
	 * @param bills
	 */
	public void saveSignBills(@Param("list") List<TtPdaSignScan> bills);

}
