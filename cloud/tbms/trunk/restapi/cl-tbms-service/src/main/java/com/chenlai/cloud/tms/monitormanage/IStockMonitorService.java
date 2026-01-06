/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.sql.SQLException;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * TODO
 * 
 * @author chenlai0030
 */
public interface IStockMonitorService {
	/**
	 * 
	 * pda扫描数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 监控网点
	 * @param asChildBill 是否扫描子单
	 * @param startTime 开始时间
	 * @param endTime 结束时间
	 * @param importType 需不需要判断扫描子单
	 * @param scanType 扫描类型
	 * @return
	 */

	List<IDynamicEntity> getPdaData(Integer tenantId, String branchCode, Integer asChildBill, String startTime, String endTime, String importType,
			String scanType) throws SQLException;

	/**
	 * 
	 * TODO.获取库存数据
	 *
	 * @param tenantId
	 * @param branchCode
	 * @return
	 */
	List<IDynamicEntity> getStockData(Integer tenantId, String branchCode);

	/**
	 * 
	 * TODO.获取库存存在，库存扫描不存在的数据
	 *
	 * @param tenantId
	 * @param branchCode
	 * @return
	 */
	List<IDynamicEntity> getInStockData(Integer tenantId, String branchCode);
}
