/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.business.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ttms.ITtmsMarker;
import com.chenlai.cloud.ttms.business.entity.OperationRecords;
import com.chenlai.cloud.ttms.business.entity.Waybill;

/**
 * 业务操作dao层
 * 
 * @author infi.wang
 */
public interface IBusinessDao extends ITtmsMarker {

	/**
	 * 
	 * 保存运单数据
	 *
	 * @param waybills 运单集合
	 */
	public void addWaybills(@Param("waybills") List<Waybill> waybills);

	/**
	 * 
	 * 操作记录登记
	 *
	 * @param OperationRecords 操作记录集合
	 */
	public void addOperationRecords(@Param("operationRecordss") List<OperationRecords> operationRecordss);
}
